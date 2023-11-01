using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace AntlrRunner
{
    public class Error
    {
        public string text;
        public int line;
        public int sColumn;
        public int eColumn;

        public Error(string text, int[] positions) 
        {
            this.text = text;
            this.line = positions[0];
            this.sColumn = positions[1];
            this.eColumn = positions[2];
        }
    }
}
