using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace AntlrTester
{
    internal class Condition
    {
        public BoaScriptParser.SimpleExpressionContext leftSide = null;
        public BoaScriptParser.SimpleExpressionContext rightSide = null;


        public Condition(BoaScriptParser.ConditionContext cond)
        {

            leftSide = cond.simpleExpression()[0];

            rightSide = cond.simpleExpression()[1];
        }

        public bool Evaluate(BoaScriptParser.ConditionContext cond)
        {
            DataTypes dt = new DataTypes();


            if (dt.GetDataType(leftSide) != dt.GetDataType(rightSide))
            {
                Console.WriteLine($"error at ({cond.Start.Line},{cond.Start.Column}): wrong data types");
                return false;
            }
            if(cond.logicalOp().EQUAL() != null)
            {
                return leftSide.GetText() == rightSide.GetText();
            }
            if(cond.logicalOp().NEQUAL() != null)
            {
                return leftSide.GetText() != rightSide.GetText();
            }
            if(float.TryParse(leftSide.GetText(), out _) && float.TryParse(rightSide.GetText(), out _))
            {
                if(cond.logicalOp().GREATER() != null)
                {
                    return float.Parse(leftSide.GetText()) > float.Parse(rightSide.GetText());
                }
                if (cond.logicalOp().GREATEREQ() != null)
                {
                    return float.Parse(leftSide.GetText()) >= float.Parse(rightSide.GetText());
                }
                if (cond.logicalOp().LESS() != null)
                {
                    return float.Parse(leftSide.GetText()) < float.Parse(rightSide.GetText());
                }
                if (cond.logicalOp().LESSEQ() != null)
                {
                    return float.Parse(leftSide.GetText()) <= float.Parse(rightSide.GetText());
                }
            }
            return false;
        }

    }
}
