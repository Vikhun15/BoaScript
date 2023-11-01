using System;
using System.Collections.Generic;
using System.Linq;
using System.Reflection.Metadata.Ecma335;
using System.Text;
using System.Threading.Tasks;
using System.Windows;
using System.Windows.Controls;
using System.Windows.Data;
using System.Windows.Documents;
using System.Windows.Input;
using System.Windows.Media;
using System.Windows.Media.Imaging;
using System.Windows.Shapes;

namespace TurtleTester
{
    /// <summary>
    /// Interaction logic for Library.xaml
    /// </summary>
    public partial class Library : Window
    {
        public Library()
        {
            ICSharpCode.AvalonEdit.Highlighting.HighlightingManager.Instance.RegisterHighlighting("Boascript", new string[1] { ".boa" }, ResourceLoader.LoadHighlightingDefinition("../../../BoascriptHighlighting.xshd"));

            InitializeComponent();

            windowBg.MouseDown += (s, e) =>
            {
                if(e.ChangedButton == MouseButton.Left)
                    this.DragMove();
            };

            exit.Click += (s, e) =>
            {
                this.Close();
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

            explorer.SelectedItemChanged += (s, e) =>
            {
                //MessageBox.Show(((TreeViewItem)explorer.SelectedItem).Header.ToString());
            };
        }
    }
}
