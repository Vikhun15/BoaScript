using System;
using System.Collections.Generic;
using System.Linq;
using System.Runtime.Remoting.Contexts;
using System.Text;
using System.Threading.Tasks;

namespace AntlrTester
{
    internal class Condition
    {
        public BoaScriptParser.SimpleExpressionContext leftSide = null;
        public BoaScriptParser.SimpleExpressionContext rightSide = null;



        public bool Evaluate(BoaScriptParser.ExpressionContext context, Env env)
        {
            DataTypes dt = new DataTypes();


            if (context.simpleExpression() != null)
            {
                if (context.simpleExpression().BOOLEAN() != null)
                    return dt.ToBoolean(context.simpleExpression().BOOLEAN().GetText());
            }


            leftSide = context.expression()[1].simpleExpression();
            rightSide = context.expression()[1].simpleExpression();

            if (context.expression()[0].simpleExpression().varName() != null)
            {
                try
                {
                    leftSide = env[context.expression()[0].simpleExpression().varName().GetText()].Value;
                }
                catch
                {
                    Console.WriteLine($"error at ({context.Start.Line},{context.Start.Column}), variable doesn't exist");
                }
            }
            if (context.expression()[1].simpleExpression().varName() != null)
            {
                try
                {
                    rightSide = env[context.expression()[1].simpleExpression().varName().GetText()].Value;
                }
                catch
                {
                    Console.WriteLine($"error at ({context.Start.Line},{context.Start.Column}), variable doesn't exist");
                }
            }




            if (dt.GetDataType(leftSide) != dt.GetDataType(rightSide))
            {
                Console.WriteLine($"error at ({context.Start.Line},{context.Start.Column}): wrong data types");
                return false;
            }
            if(context.logicalOp().EQUAL() != null)
            {
                return leftSide.GetText() == rightSide.GetText();
            }
            if(context.logicalOp().NEQUAL() != null)
            {
                return leftSide.GetText() != rightSide.GetText();
            }
            if(float.TryParse(leftSide.GetText(), out _) && float.TryParse(rightSide.GetText(), out _))
            {
                if(context.logicalOp().GREATER() != null)
                {
                    return float.Parse(leftSide.GetText()) > float.Parse(rightSide.GetText());
                }
                if (context.logicalOp().GREATEREQ() != null)
                {
                    return float.Parse(leftSide.GetText()) >= float.Parse(rightSide.GetText());
                }
                if (context.logicalOp().LESS() != null)
                {
                    return float.Parse(leftSide.GetText()) < float.Parse(rightSide.GetText());
                }
                if (context.logicalOp().LESSEQ() != null)
                {
                    return float.Parse(leftSide.GetText()) <= float.Parse(rightSide.GetText());
                }
            }
            return false;
        }


    }
}
