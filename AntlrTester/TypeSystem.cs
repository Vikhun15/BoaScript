using System;
using System.Collections.Generic;
using System.Diagnostics;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace AntlrRunner
{
    public class TypeSystem
    {
        Dictionary<string, BSType> types;

        public TypeSystem()
        {
            this.types = new Dictionary<string, BSType>();
            InitializeConstants();
        }

        public BSType BOOLEAN { get;  private set; }
        public BSType NULL { get; private set; }
        public BSType CHAR { get; private set; }
        public BSType STRING { get; private set; }
        public BSType FLOAT { get; private set; }
        public BSType INT { get; private set; }
        //public BSType LISTBOOLEAN { get; private set; }
        //public BSType LISTNULL { get; private set; }
        //public BSType LISTCHAR { get; private set; }
        //public BSType LISTSTRING { get; private set; }
        //public BSType LISTFLOAT { get; private set; }
        //public BSType LISTINT { get; private set; }
        public BSType ERROR { get; private set; }
        public BSType FUNCTION { get; private set; }
        public BSType CLASS { get; private set; }

        private void InitializeConstants()
        {
            this.BOOLEAN = new BSType("bool");
            this.NULL = new BSType("null");
            this.CHAR = new BSType("char");
            this.STRING = new BSType("string");
            this.FLOAT = new BSType("float");
            this.INT = new BSType("int");
            //this.LISTBOOLEAN = new BSType("list<bool>");
            //this.LISTNULL = new BSType("list<null>");
            //this.LISTCHAR = new BSType("list<char>");
            //this.LISTSTRING = new BSType("list<string>");
            //this.LISTFLOAT = new BSType("list<float>");
            //this.LISTINT = new BSType("list<int>");
            this.ERROR = new BSType("ErrorType");
            this.FUNCTION = new BSType("Function");
            this.CLASS = new BSType("Class");

            this.NULL.Parents.Add(this.STRING);
            this.ERROR.Parents.Add(this.INT);
            this.ERROR.Parents.Add(this.BOOLEAN);
            this.ERROR.Parents.Add(this.NULL);
            this.STRING.Parents.Add(this.CHAR);
            this.FLOAT.Parents.Add(this.INT);

            types[this.BOOLEAN.Name] = this.BOOLEAN;
            types[this.NULL.Name] = this.NULL;
            types[this.CHAR.Name] = this.CHAR;
            types[this.STRING.Name] = this.STRING;
            types[this.FLOAT.Name] = this.FLOAT;
            types[this.INT.Name] = this.INT;
            types[this.ERROR.Name] = this.ERROR;
            types[this.FUNCTION.Name] = this.FUNCTION;
            types[this.CLASS.Name] = this.CLASS;
        }

        public BSType this[string name]
        {
            get
            {
                if (this.types.ContainsKey(name))
                {
                    return types[name];
                }
                return null;
            }
        }

        public BSType CreateType(string name)
        {
            if (this.types.ContainsKey(name))
            {
                return null;
            }
            var type = new BSType(name);
            this.types[name] = type;
            this.NULL.Parents.Add(type);
            return type;
        }
    }
}
