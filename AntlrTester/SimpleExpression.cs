using System;
using System.Collections.Generic;
using System.Globalization;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace AntlrTester
{
    public class SimpleExpression
    {
        public object value { get; set; }

        public object INT = null;
        public object FLOAT = null;
        public object BOOLEAN = null;
        public object CHAR = null;
        public object STRING = null;
        public object NULL = null;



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

        public string GetText()
        {
            return value.ToString();
        }
    }
}
