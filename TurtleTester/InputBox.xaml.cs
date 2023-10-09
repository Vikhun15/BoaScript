using System;
using System.Collections.Generic;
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
using System.Windows.Shapes;

namespace TurtleTester
{
    /// <summary>
    /// Interaction logic for InputBox.xaml
    /// </summary>
    public partial class InputBox : Window
    {
        public bool result { get; set; }

        public void ShowDialog(Window owner)
        {
            this.Owner = owner;
            this.ShowDialog();
        }

        public InputBox()
        {
            InitializeComponent();
        }

        public string ResponseText
        {
            get { return filename.Text; }
            set { filename.Text = value; }
        }

        private void ok_Click(object sender, RoutedEventArgs e)
        {
            result = true;
            this.Close();
        }

        private void cancel_Click(object sender, RoutedEventArgs e)
        {
            result = false;
            this.Close();
        }
    }
}
