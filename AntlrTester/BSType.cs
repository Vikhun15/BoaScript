using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace AntlrTester
{
    public class BSType
    {
        public string Name { get; private set; }
        public HashSet<BSType> Parents { get; private set; }

        public BSType(string name)
        {
            this.Name = name;
            this.Parents = new HashSet<BSType>();
        }

        public bool InheritsFrom(BSType t)
        {
            return this == t || this.Parents.Any(p => p.InheritsFrom(t));
        }
    }
}
