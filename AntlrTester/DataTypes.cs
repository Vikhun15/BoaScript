using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace AntlrRunner
{
    public class DataTypes
    {
        public Type GetDataType(SimpleExpression data)
        {

            if(data.BOOLEAN != null)
            {
                return typeof(bool);
            }
            if (data.NULL != null)
            {
                return null;
            }
            if (data.CHAR != null)
            {
                return typeof(char);
            }
            if (data.STRING != null)
            {
                return typeof(string);
            }
            if (data.FLOAT != null)
            {
                return typeof(float);
            }
            if (data.INT != null)
            {
                return typeof(int);
            }
            else
            {
                return null;
            }
        }
        public Type GetDataType(BoaScriptParser.AllDataContext data)
        {

            if (data.BOOLEAN() != null)
            {
                return typeof(bool);
            }
            if (data.NULL() != null)
            {
                return null;
            }
            if (data.CHAR() != null)
            {
                return typeof(char);
            }
            if (data.STRING() != null)
            {
                return typeof(string);
            }
            if (data.FLOAT() != null)
            {
                return typeof(float);
            }
            if (data.INT() != null)
            {
                return typeof(int);
            }
            else
            {
                return null;
            }
        }

        public bool ValidLogicalOp(BoaScriptParser.LogicalOpContext context)
        {
            return !(context.GREATER() == null &&
                context.GREATEREQ() == null &&
                context.LESS() == null &&
                context.LESSEQ() == null &&
                context.EQUAL() == null &&
                context.NEQUAL() == null);
        }

        public bool ValidArithmeticOp(BoaScriptParser.ArithmeticOpContext context)
        {
            return !(context.DIV() == null &&
                     context.MINUS() == null &&
                     context.MOD() == null &&
                     context.MULT() == null &&
                     context.PLUS() == null &&
                     context.POW() == null);
        }

        public string ArithmeticOp(BoaScriptParser.ArithmeticOpContext context)
        {
            if(context.DIV() != null)
            {
                return "/";
            }
            if (context.MULT() != null)
            {
                return "*";
            }
            if (context.PLUS() != null)
            {
                return "+";
            }
            if (context.MINUS() != null)
            {
                return "-";
            }
            if (context.MOD() != null)
            {
                return "%";
            }
            if (context.POW() != null)
            {
                return "^";
            }
            else
            {
                return "";
            }
        }

        public bool ToBoolean(string text)
        {
            if(text == "true")
            {
                return true;
            }
            else if(text == "false")
            {
                return false;
            }
            else
            {
                Console.WriteLine("Error, wrong data type!");
                return false;
            }
        }
    }
}
