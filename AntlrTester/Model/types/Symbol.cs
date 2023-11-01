using Antlr4.Runtime;
using System;
using System.Collections.Generic;
using System.Linq;
using System.Runtime.CompilerServices;
using System.Text;
using System.Threading.Tasks;
using System.Xml.Linq;

namespace AntlrRunner
{
    public class Symbol
    {
        public string Name { get; set; }
        public BSType Type { get; set; }
        public SimpleExpression Value { get; set; }
        public List<Symbol> ListValue  = new List<Symbol>();

        public Symbol(string name, BSType type)
        {
            this.Name = name;
            this.Type = type;
            this.Value = null;
        }

        public Symbol(string name, BSType type, BoaScriptParser.SimpleExpressionContext value)
        {
            this.Name = name; 
            this.Type = type;
            this.Value = new SimpleExpression(value);
        }
        public Symbol(string name, BSType type, BoaScriptParser.ExpressionContext value, Env env)
        {
            this.Name = name;
            this.Type = type;
            this.Value = new SimpleExpression(value, env);
        }
        public Symbol(string name, BSType type, BoaScriptParser.ReturnStatementContext value)
        {
            this.Name = name;
            this.Type = type;
            this.Value = new SimpleExpression(value);
        }
        public Symbol(string name, BSType type, BoaScriptParser.CallingStatementContext value)
        {
            this.Name = name;
            this.Type = type;
            this.Value = new SimpleExpression(value);
        }

        public Symbol(string name, BSType type, BoaScriptParser.FunctionStatementContext value)
        {
            this.Name = name;
            this.Type = type;
            this.Value = new SimpleExpression(value);
        }
        public Symbol(string name, BSType type, BoaScriptParser.ClassStatementContext value)
        {
            this.Name = name;
            this.Type = type;
            this.Value = new SimpleExpression(value);
        }

        public Symbol(string name, BSType type, string value)
        {
            this.Name = name;
            this.Type = type;
            this.Value = new SimpleExpression(value);
        }

        public override string ToString()
        {
            if (Value != null)
            {
                return $"{Name} : {Type.Name} = {Value.GetText()}";
            }
            else if (ListValue.Count > 0)
            {
                string temp = "[";

                temp += ListValue[0].Value.GetText();

                for (int i = 1; i < ListValue.Count; i++)
                {
                    temp += ", " + ListValue[i].Value.GetText() ;
                }
                temp += "]" ;

                return $"{Name} : {Type.Name} = {temp}";
            }
            else
            {
                return $"{Name} : {Type.Name}";
            }
        }

        public void Add(Symbol value)
        {
            ListValue.Add(value);
        }

        public string GetValue()
        {
            if(Type.Name == "string")
            {
                return Value.GetText().Trim('"');
            }
            else if(Type.Name == "char")
            {
                return Value.GetText().Trim('\'');
            }
            else
            {
                return Value.GetText();
            }
        }

        public Symbol this[int index]
        {
            get
            {
                if(this.ListValue != null)
                {
                    try
                    {
                        return this.ListValue[index];
                    }
                    catch{
                        return null;
                    }
                }
                else
                {
                    return null;
                }
            }
            set
            {
                if(this.ListValue == null)
                {
                    throw new Exception("The variable is not a list");
                }
                else
                {
                    this.ListValue[index] = value;
                }
            }
        }
    }
}
