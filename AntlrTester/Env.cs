using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace AntlrTester
{
    public class Env
    {
        public Env Previous { get; set; }
        private Dictionary<string, Symbol> table;

        public Env(Env previous = null)
        {
            this.table = new Dictionary<string, Symbol>();
            this.Previous = previous;
        }

        public Symbol this[string name]
        {
            get
            {
                return this.table.ContainsKey(name) ? this.table[name] : this.Previous[name];
            }
            set
            {
                if (this.table.ContainsKey(name))
                {
                    throw new Exception($"Name {name} is already in scope");
                }
                this.table[name] = value;
            }
        }

        public override string ToString()
        {
            StringBuilder builder = new StringBuilder();

            if (Previous != null)
            {
                builder.Append(this.Previous.ToString());
            }

            builder.AppendLine("--------------------");

            foreach (var symbol in this.table.Values)
            {
                builder.AppendLine(symbol.ToString());
            }

            return builder.ToString();
        }

        public bool ContainsVariable(string name)
        {
            return table.ContainsKey(name);
        }
    }
}
