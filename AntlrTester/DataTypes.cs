using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace AntlrTester
{
    public class DataTypes
    {
        public Type GetDataType(BoaScriptParser.SimpleExpressionContext data)
        {

            if(data.BOOLEAN() != null)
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
