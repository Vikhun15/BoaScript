using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace TurtleTester
{
    class explorerItem
    {
        public string image { get; set; }

        public string title { get; set; }


        public explorerItem(string image, string title)
        {
            if(image == "folder")
            {
                this.image = "/folder.png";
            }
            else
            {
                this.image = "/file.png";
            }
            this.title = title.Replace("\\", "");
        }
    }
}
