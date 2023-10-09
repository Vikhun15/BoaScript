using System;
using System.Collections.Generic;
using System.Diagnostics;
using System.Globalization;
using System.Linq;
using System.Runtime.Remoting.Messaging;
using System.Text;
using System.Threading.Tasks;

namespace AntlrRunner
{
    public class SimpleExpression
    {
        public object value { get; set; }
        public BoaScriptParser.BlockContext blockContext = null;

        public object NUM = null;
        public object INT = null;
        public object FLOAT = null;
        public object BOOLEAN = null;
        public object CHAR = null;
        public object STRING = null;
        public object NULL = null;
        public object UNDEFINED = null;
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

        public SimpleExpression(BoaScriptParser.ReturnStatementContext context)
        {
            this.value = context.GetText();
            if(context.floatReturn() != null)
            {
                this.FLOAT = new object();
            }
            else if (context.intReturn() != null)
            {
                this.INT = new object();
            }
            else if (context.boolReturn() != null)
            {
                this.BOOLEAN = new object();
            }
            else if (context.stringReturn() != null)
            {
                this.STRING = new object();
            }
            else if (context.numReturn() != null)
            {
                this.NUM = new object();
            }
            else
            {
                this.UNDEFINED = new object();
            }
        }

        public SimpleExpression(BoaScriptParser.CallingStatementContext context)
        {
            this.value = context.GetText();
            this.UNDEFINED = new object();
        }

        public SimpleExpression(string context)
        {
            this.STRING = new object();
            this.value = context;
        }

        public SimpleExpression(BoaScriptParser.ExpressionContext context, Env env)
        {
            Condition cond = new Condition();

            if(context.logicalOp() != null)
            {
                this.value = Convert.ToBoolean(cond.Evaluate(context, env));
                this.BOOLEAN = new object();
            }

            if(context.arithmeticOp() != null)
            {
                this.value = Convert.ToInt32(cond.EvaluateMath(context, env));
                this.INT = new object();
            }

            if(context.brExpression() != null)
            {
                var temp = new SimpleExpression(context.brExpression().expression(), env);
                this.value = temp.value;
                this.blockContext = temp.blockContext;
                this.INT = temp.INT;
                this.FLOAT = temp.FLOAT;
                this.BOOLEAN = temp.BOOLEAN;
                this.CHAR = temp.CHAR;
                this.STRING = temp.STRING;
                this.NULL = temp.NULL;
                this.FUNCTION = temp.FUNCTION;
                this.CLASS = temp.CLASS;

            }

            if(context.simpleExpression() != null)
            {

                var temp = new SimpleExpression(context.simpleExpression());
                this.value = temp.value;
                this.blockContext = temp.blockContext;
                this.INT = temp.INT;
                this.FLOAT = temp.FLOAT;
                this.BOOLEAN = temp.BOOLEAN;
                this.CHAR = temp.CHAR;
                this.STRING = temp.STRING;
                this.NULL = temp.NULL;
                this.FUNCTION = temp.FUNCTION;
                this.CLASS = temp.CLASS;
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
