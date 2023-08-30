using System;
using System.Collections.Generic;
using System.IO;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using System.Windows;
using System.Windows.Controls;
using System.Windows.Data;
using System.Windows.Documents;
using System.Windows.Input;
using System.Windows.Media;
using System.Windows.Media.Imaging;
using System.Windows.Navigation;
using System.Windows.Shapes;
using AntlrTester;

namespace GUI
{
    /// <summary>
    /// Interaction logic for MainWindow.xaml
    /// </summary>
    public partial class MainWindow : Window
    {

        SzemAnFuttato szeman = new SzemAnFuttato();

        private void CodeChanged(object sender, TextChangedEventArgs e)
        {

            File.WriteAllText("../../../../AntlrTester/bin/Debug/file.boa", myCode.Text);
            myErrors.Clear();
            try
            {
                szeman.Run();
                foreach (Error er in szeman.errors)
                {
                    myErrors.AppendText(er.text + "\n");
                }
            }
            catch
            {
                //
            }

        }

        public MainWindow()
        {
            InitializeComponent();
            List<string> text = File.ReadAllLines("../../../../AntlrTester/bin/Debug/file.boa").ToList();


            szeman.Run();

            myErrors.Foreground = Brushes.Red;
            myErrors.IsReadOnly = true;
            myErrors.TextWrapping = TextWrapping.Wrap;

            myCode.VerticalScrollBarVisibility = ScrollBarVisibility.Auto;
            myCode.HorizontalScrollBarVisibility = ScrollBarVisibility.Auto;

            foreach (string line in text)
            {
                myCode.AppendText(line + "\n");
            }

            foreach (Error er in szeman.errors)
            {
                myErrors.AppendText(er.text + "\n");
            }



        }
    }
}
