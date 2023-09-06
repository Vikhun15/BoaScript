using Antlr4.Runtime;
using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace AntlrRunner
{
    public class Symbol
    {
        public string Name { get; set; }
        public BSType Type { get; set; }
        public SimpleExpression Value { get; set; }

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

        public override string ToString()
        {
            if(Value != null)
            {
                return $"{Name} : {Type.Name} = {Value.GetText()}";
            }
            else
            {
                return $"{Name} : {Type.Name}";
            }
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
    }
}
