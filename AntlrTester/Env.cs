using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace AntlrTester
{
    public class Env
    {
        public string name { get; set; }
        private Dictionary<string, Symbol> table;
        private List<Env> subenvs;

        public Env(string name)
        {
            this.table = new Dictionary<string, Symbol>();
            this.name = name;
            this.subenvs = new List<Env>();
        }

        public void AddEnv(Env nEnv)
        {
            subenvs.Add(nEnv);
        }

        public void AddVariable(Symbol variable)
        {
            this.table.Add(variable.Name, variable);
        }

        public Symbol this[string name]
        {
            get
            {
                if (this.table.ContainsKey(name))
                {
                    return table[name];
                }
                else
                {
                    return null;
                }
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

            if (subenvs.Count > 0)
            {
                foreach(Env envs in subenvs)
                {
                    builder.Append(envs.ToString());
                }
            }

            builder.AppendLine("--------------------");
            builder.AppendLine($"env with name {this.name}");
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
