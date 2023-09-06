using System;
using System.Collections.Generic;
using System.Globalization;
using System.Linq;
using System.Runtime.Remoting.Messaging;
using System.Text;
using System.Threading.Tasks;

namespace AntlrTester
{
    public class SimpleExpression
    {
        public object value { get; set; }
        public BoaScriptParser.BlockContext blockContext = null;

        public object INT = null;
        public object FLOAT = null;
        public object BOOLEAN = null;
        public object CHAR = null;
        public object STRING = null;
        public object NULL = null;
        public object FUNCTION = null;
        public object CLASS = null;



        public SimpleExpression(BoaScriptParser.SimpleExpressionContext context)
        {
            if(context.BOOLEAN() != null)
            {
                this.value = Convert.ToBoolean(context.GetText());
                this.BOOLEAN = new object();
            }
            if (context.INT() != null)
            {
                this.value = Convert.ToInt32(context.GetText());
                this.INT = new object();
            }
            if (context.FLOAT() != null)
            {
                this.value = Convert.ToDouble(context.GetText().Replace('.', ','));
                this.FLOAT = new object();
            }
            if (context.CHAR() != null)
            {
                this.value = Convert.ToChar(context.GetText().Trim('\''));
                this.CHAR = new object();
            }
            if (context.STRING() != null)
            {
                this.value = context.GetText().Trim('"');
                this.STRING = new object();
            }
            if (context.NULL() != null)
            {
                this.value = null;
                this.NULL = new object();
            }

        }

        public SimpleExpression(BoaScriptParser.FunctionStatementContext context)
        {
            this.value = null;
            this.FUNCTION = new object();
            blockContext = context.block();
        }

        public SimpleExpression(BoaScriptParser.ClassStatementContext context)
        {
            this.value = null;
            this.CLASS = new object();
            blockContext = context.block();
        }

        public string GetText()
        {
            if(value != null)
            {
                return value.ToString();
            }
            else
            {
                return "block context";
            }
        }
    }
}
