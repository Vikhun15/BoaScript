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
        public Env Parent { get; set; }
        private Dictionary<string, Symbol> table;
        private Dictionary<string, Env> subenvs;

        public Env(string name, Env previous = null)
        {
            this.name = name;
            this.table = new Dictionary<string, Symbol>();
            this.Parent = previous;
            this.subenvs = new Dictionary<string, Env>();
        }


        public void AddVariable(Symbol variable)
        {
            this.table.Add(variable.Name, variable);
        }

        public void AddEnv(string name, Env nEnv)
        {
            this.subenvs.Add(name, nEnv);
        }

        public Env GetEnv(string name)
        {
            return this.subenvs[name];
        }

        public Symbol Getvariable(string name)
        {
            if (this.table.ContainsKey(name))
            {
                return this.table[name];
            }
            else
            {
                foreach(Env nEnv in this.subenvs.Values)
                {
                    if (nEnv.table.ContainsKey(name))
                    {
                        return nEnv[name];
                    }
                }
                return null;
            }
        }

        public Symbol this[string name]
        {
            get
            {
                return this.table.ContainsKey(name) ? this.table[name] : ParentEnv().Getvariable(name); ;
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

            //builder.AppendLine($"\nName of scope: {this.name}");

            builder.AppendLine("--------------------");
            foreach (var symbol in this.table.Values)
            {
                builder.AppendLine(symbol.ToString());
            }

            if(subenvs.Count > 0)
            {
                foreach(Env env in subenvs.Values)
                {
                    builder.AppendLine(env.ToString());
                }
            }


            return builder.ToString();
        }

        public Env ParentEnv()
        {
            if(Parent != null)
            {
                return Parent.ParentEnv();
            }
            else
            {
                return this;
            }
        }

        public bool ContainsVariable(string name)
        {
            return this.table.ContainsKey(name) ? true : (this.Parent == null ? false : this.Parent.table.ContainsKey(name));
        }
    }
}
