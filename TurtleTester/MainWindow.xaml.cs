using System;
using System.Collections.Generic;
using System.IO;
using System.Xml;
using System.Linq;
using System.Reflection;
using System.Text;
using System.Threading.Tasks;
using System.Windows;
using System.Windows.Controls;
using System.Windows.Data;
using System.Windows.Documents;
using System.Windows.Forms;
using System.Windows.Input;
using System.Windows.Media;
using System.Windows.Media.Imaging;
using System.Windows.Navigation;
using System.Windows.Shapes;
using ICSharpCode.AvalonEdit;
using ICSharpCode.AvalonEdit.Highlighting.Xshd;
using ICSharpCode.AvalonEdit.Highlighting;
using Nakov.TurtleGraphics;
using System.Diagnostics;
using static System.Windows.Forms.VisualStyles.VisualStyleElement;
using System.Collections.ObjectModel;
using System.Diagnostics.CodeAnalysis;
using MessageBox = System.Windows.MessageBox;
using static System.Windows.Forms.LinkLabel;
using ICSharpCode.AvalonEdit.Document;
using AntlrRunner;
using System.Threading;
using Newtonsoft.Json;

namespace TurtleTester
{

    /// <summary>
    /// Interaction logic for MainWindow.xaml
    /// </summary>
    public partial class MainWindow : System.Windows.Window
    {
        private string path = "";
        SzemAnFuttato runner = new SzemAnFuttato();
        private ObservableCollection<editorModel> editors = new ObservableCollection<editorModel>();
        Thread codeThread;

        public MainWindow()
        {

            this.DataContext = this;

            ICSharpCode.AvalonEdit.Highlighting.HighlightingManager.Instance.RegisterHighlighting("Boascript", new string[1] { ".boa" }, ResourceLoader.LoadHighlightingDefinition("../../../BoascriptHighlighting.xshd"));


            InitializeComponent();

            LoadConfig();

            if (editors.Count > 0)
            {
                foreach(editorModel editorModel in editors)
                {
                    textEditors.Items.Insert(0, editorModel);
                    textEditors.SelectedIndex = 0;
                }
            }

            windowBg.MouseDown += (s, e) =>
            {
                if (e.ChangedButton == MouseButton.Left)
                    this.DragMove();
            };

            explorer.Items.Add(new explorerItem("folder", "./"));

            ReloadExplorer();

            this.Closed += (s, e) =>
            {
                if (codeThread != null)
                {
                    codeThread.Abort();
                }
                SaveConfig();
            };

            this.Closing += (s, e) =>
            {
                if(codeThread != null)
                {
                    codeThread.Abort();
                }
                SaveConfig();
            };
            exit.Click += (s, e) =>
            {
                if (codeThread != null)
                {
                    codeThread.Abort();
                }
                SaveConfig();
                Environment.Exit(0);
            };
            exit.MouseEnter += (s, e) =>
            {
                exit.Foreground = Brushes.White;
            };
            exit.MouseLeave += (s, e) =>
            {
                exit.Foreground = Brushes.OrangeRed;
            };

            resize.Click += (s, e) =>
            {
                if (resize.Content.ToString() != "🗗")
                {
                    resize.Content = "🗗";
                    this.WindowState = WindowState.Maximized;
                }
                else
                {
                    resize.Content = "🗖";
                    this.WindowState = WindowState.Normal;
                }
            };

            onTray.Click += (s, e) =>
            {
                this.WindowState = WindowState.Minimized;
            };


            openFolder.Click += (s, e) =>
            {
                FolderBrowserDialog dialog = new FolderBrowserDialog();

                dialog.InitialDirectory = System.IO.Path.Combine(Environment.CurrentDirectory);

                DialogResult result = dialog.ShowDialog();

                if(result == System.Windows.Forms.DialogResult.OK)
                {
                    path = dialog.SelectedPath;
                    ReloadExplorer();
                }
            };

            newFile.Click += (s, e) =>
            {
                CreateNewFile();
            };

            addFile.Click += (s, e) =>
            {
                string filename = CreateNewFile();
                if(filename != "")
                {
                    SwitchTab(filename);
                }
            };

            save.Click += (s,e) =>
            {
                Save();
            };

            textEditors.KeyDown += (s, e) =>
            {
                if (e.Key == Key.S && Keyboard.IsKeyDown(Key.LeftCtrl))
                {
                    Save();
                }
            };

            saveAll.Click += (s,e) =>
            {
                if (textEditors.Items.Count > 1)
                {
                    foreach(var item in textEditors.Items)
                    {
                        if(item.GetType() == typeof(editorModel))
                        {
                            editorModel selected = (editorModel)item;
                            using (StreamWriter sw = new StreamWriter(System.IO.Path.Combine(path, selected.filename)))
                            {
                                string text = selected.editor.Text;
                                sw.Write(text);
                            }
                        }
                    }
                }
            };


            //newProject

            library.Click += (s, e) =>
            {
                Library lib = new Library();

                lib.ShowDialog();

            };

            comment.Click += (s, e) =>
            {
                if (textEditors.Items.Count > 1)
                {
                    editorModel selected = (editorModel)textEditors.SelectedItem;

                    int offset = selected.editor.CaretOffset;
                    DocumentLine line = selected.editor.Document.GetLineByOffset(offset);

                    if(selected.editor.Document.GetText(line.Offset, line.Length).Substring(0, 2) != "//")
                    {
                        if (line.Offset + line.Length < selected.editor.Document.TextLength)
                        {

                            selected.editor.Document.Text =
                                selected.editor.Document.GetText(0, line.Offset) +
                                "//" + selected.editor.Document.GetText(line.Offset, line.Length)
                                + selected.editor.Document.GetText(line.Offset + line.Length + 1,
                                selected.editor.Document.TextLength - (line.Offset + line.Length + 1));
                        }
                        else
                        {

                            selected.editor.Document.Text =
                                selected.editor.Document.GetText(0, line.Offset) +
                                "//" + selected.editor.Document.GetText(line.Offset, line.Length);
                        }
                    }
                }
            };

            rComment.Click += (s, e) =>
            {
                if(textEditors.Items.Count > 1)
                {
                    editorModel selected = (editorModel)textEditors.SelectedItem;

                    int offset = selected.editor.CaretOffset;
                    DocumentLine line = selected.editor.Document.GetLineByOffset(offset);

                    if (selected.editor.Document.GetText(line.Offset, line.Length).Substring(0, 2) == "//")
                    {
                        if (line.Offset + line.Length < selected.editor.Document.TextLength)
                        {

                            selected.editor.Document.Text =
                                selected.editor.Document.GetText(0, line.Offset)
                                + selected.editor.Document.GetText(line.Offset, line.Length).Replace("//", "") + "\n"
                                + selected.editor.Document.GetText(line.Offset + line.Length + 1,
                                selected.editor.Document.TextLength - (line.Offset + line.Length + 1));
                        }
                        else
                        {

                            selected.editor.Document.Text =
                                selected.editor.Document.GetText(0, line.Offset) +
                                selected.editor.Document.GetText(line.Offset, line.Length).Replace("//", "");
                        }
                    }
                }
            };

            check.Click += (s, e) =>
            {
                if (!CheckCode())
                {
                    Console.Text += "No errors found!\n";
                }
            };


            run.Click += (s, e) =>
            {
                if(textEditors.Items.Count > 1)
                {
                    Save();
                    if (!CheckCode())
                    {
                        editorModel selected = (editorModel)textEditors.SelectedItem;
                        codeThread = new Thread(new ThreadStart(() => RunCode(selected)));
                        codeThread.Start();
                    }
                }
            };

            stop.Click += (s, e) =>
            {
                if(codeThread != null)
                {
                    codeThread.Abort();
                }
            };

            reverse.Click += (s, e) =>
            {
                if (textEditors.Items.Count > 1)
                {
                    editorModel selected = (editorModel)textEditors.SelectedItem;
                    selected.editor.Undo();
                }
            };

            copy.Click += (s, e) =>
            {
                if (textEditors.Items.Count > 1)
                {
                    editorModel selected = (editorModel)textEditors.SelectedItem;
                    selected.editor.Copy();
                }
            };

            paste.Click += (s, e) =>
            {
                if (textEditors.Items.Count > 1)
                {
                    editorModel selected = (editorModel)textEditors.SelectedItem;
                    selected.editor.Paste();
                }
            };

            cut.Click += (s, e) =>
            {
                if (textEditors.Items.Count > 1)
                {
                    editorModel selected = (editorModel)textEditors.SelectedItem;
                    selected.editor.Cut();
                }
            };
            //TODO: comments/functions
        }
        
        private bool CheckCode()
        {
            Console.Text = "";
            if (textEditors.Items.Count > 1)
            {
                editorModel selected = (editorModel)textEditors.SelectedItem;
                List<Error> errors = runner.Check(selected.editor.Text, path);
                Console.Foreground = Brushes.Red;
                foreach (Error error in errors)
                {
                    Console.Text += error.text + "\n";
                }
                Console.Foreground = new SolidColorBrush((Color)ColorConverter.ConvertFromString("#3BA838")); //#3BA838
                return errors.Count > 0;
            }
            return false;
        }

        private void RunCode(editorModel selected)
        {
            this.Dispatcher.Invoke(() =>
            {
                MainWindow window = this;
                runner.Run(selected.editor.Text, window, path);
            });
            this.Dispatcher.Invoke(() =>
            {
                Console.Text += "\n\n" + "The Console exited with code '0', Successfull run!" + "\n";
            });
        }

        private void Label_MouseDoubleClick(object sender, MouseButtonEventArgs e)
        {
            int index = explorer.SelectedIndex;
            if(index > -1)
            {
                explorerItem item = (explorerItem)explorer.Items[explorer.SelectedIndex];
                if (item.image == "/file.png")
                {
                    SwitchTab(item.title);
                }
                else
                {
                    if(item.title == "./")
                    {
                        path = Directory.GetParent(path).FullName;
                        ReloadExplorer();
                    }
                    else
                    {
                        path = path + "\\" + item.title;
                        ReloadExplorer();
                    }
                }
            }
        }

        private void Save()
        {
            if (textEditors.Items.Count > 1)
            {
                editorModel selected = (editorModel)textEditors.SelectedItem;
                using (StreamWriter sw = new StreamWriter(System.IO.Path.Combine(path, selected.filename)))
                {
                    string text = selected.editor.Text;
                    sw.Write(text);
                }
            }
        }

        private void SwitchTab(string filename)
        {
            if (!editors.Select(x => x.filename).Contains(filename))
            {
                editorModel editor = new editorModel(filename, path);
                editors.Insert(0, editor);
                textEditors.Items.Insert(0, editor);
                textEditors.SelectedIndex = 0;
            }
        }

        private string CreateNewFile()
        {
            InputBox ipt = new InputBox();

            ipt.ShowDialog(this);

            if (ipt.result)
            {
                if (!File.Exists(System.IO.Path.Combine(path, ipt.ResponseText)))
                {
                    FileStream file = File.Create(System.IO.Path.Combine(path, ipt.ResponseText));
                    file.Close();
                    ReloadExplorer();
                    return ipt.ResponseText;
                }
            }
            return "";
        }

        private void ReloadExplorer()
        {
            explorer.Items.Clear();

            explorer.Items.Add(new explorerItem("folder", "./"));
            List<string> files = Directory.GetFiles(path).ToList();
            List<string> directories = Directory.GetDirectories(path).ToList();

            foreach (string directory in directories)
            {
                explorer.Items.Add(new explorerItem("folder", directory.Replace(path, "")));
            }
            foreach (string file in files)
            {
                explorer.Items.Add(new explorerItem("file", file.Replace(path, "")));
            }
        }

        private void CloseFile(object sender, RoutedEventArgs e)
        {
            string? filename = ((System.Windows.Controls.Label)((StackPanel)((System.Windows.Controls.Button)sender).Parent).Children[0]).Content.ToString();
            if(filename != null)
            {
                textEditors.Items.RemoveAt(editors.Select(x => x.filename).ToList().IndexOf(filename));
                editors.RemoveAt(editors.Select(x => x.filename).ToList().IndexOf(filename));
            }
        }

        private void DeleteFile(object sender, RoutedEventArgs e)
        {
            File.Delete(System.IO.Path.Combine(path, ((explorerItem)explorer.SelectedItem).title));
            ReloadExplorer();
        }


        private void SaveConfig()
        {
            config conf = new config();

            conf.path = path;

            foreach(editorModel mod in editors)
            {
                conf.editors.Add(new Editor(mod.filename));
            }

            string text = JsonConvert.SerializeObject(conf);
            if (!File.Exists("config.json"))
            {
                File.Create("config.json");
            }

            File.WriteAllText("config.json", text);

        }

        private void LoadConfig()
        {
            if (File.Exists("config.json"))
            {
                var data = JsonConvert.DeserializeObject<config>(File.ReadAllText("config.json"));
                if(data != null)
                {
                    path = data.path;
                    foreach (Editor editor in data.editors)
                    {
                        editors.Insert(0, new editorModel(editor.filename, path));
                    }
                    textEditors.SelectedIndex = 0;
                }
            }
            else
            {
                path = Environment.CurrentDirectory;
            }
        }

        private void Window_Closed(object sender, EventArgs e)
        {
            SaveConfig();
        }
    }
}
