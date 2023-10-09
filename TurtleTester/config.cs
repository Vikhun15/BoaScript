using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace TurtleTester
{
    public class config
    {
        public string path { get; set; } = "";
        public List<Editor> editors { get; set; } = new List<Editor>();
        
    }

    public class Editor
    {
        public string filename { get; set; }
        public Editor(string name)
        {
            this.filename = name;
        }
    }

}
