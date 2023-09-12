using System;
using System.Collections.Generic;
using System.Linq;
using System.Runtime.Remoting.Contexts;
using System.Text;
using System.Data;
using System.Threading.Tasks;
using NCalc;
using System.Threading;
using static BoaScriptParser;

namespace AntlrRunner
{
    internal class Condition
    {
        public SimpleExpression leftSide = null;
        public SimpleExpression rightSide = null;

        public bool Evaluate(BoaScriptParser.ExpressionContext context, Env env)
        {

            DataTypes dt = new DataTypes();

            if (context.simpleExpression() != null)
            {
                if (context.simpleExpression().BOOLEAN() != null)
                    return dt.ToBoolean(context.simpleExpression().BOOLEAN().GetText());
            }


            leftSide = new SimpleExpression(context.expression()[0].simpleExpression());
            rightSide = new SimpleExpression(context.expression()[1].simpleExpression());
            if (context.expression()[0].simpleExpression().varName() != null)
            {
                leftSide = env[context.expression()[0].simpleExpression().varName().GetText()].Value;
            }
            if (context.expression()[1].simpleExpression().varName() != null)
            {
                rightSide = env[context.expression()[1].simpleExpression().varName().GetText()].Value;
            }


            if (context.logicalOp().EQUAL() != null)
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

        private string ReplaceArithmeticOp(string text)
        {

            if (text.Contains("multiplied by"))
            {
                text = text.Replace("multiplied by", "*");
            }
            if (text.Contains("divided by"))
            {
                text = text.Replace("divided by", "/");
            }
            if (text.Contains("to the power of"))
            {
                text = text.Replace("to the power of", "**");
            }
            if (text.Contains("plus"))
            {
                text = text.Replace("plus", "+");
            }
            if (text.Contains("minus"))
            {
                text = text.Replace("minus", "-");
            }
            if (text.Contains("modulus"))
            {
                text = text.Replace("modulus", "%");
            }
            return text;
        }

        private Dictionary<string,object> ReplaceVar(BoaScriptParser.ExpressionContext context, Env env, Dictionary<string, object> parameters)
        {
            DataTypes dt = new DataTypes();
            string text = context.GetText();
            if(context.expression().Count() > 1)
            {
                foreach(var ctx in context.expression())
                {
                    if(ctx.simpleExpression() != null)
                    {
                        if(ctx.simpleExpression().varName() != null)
                        {
                            if (!parameters.ContainsKey(ctx.simpleExpression().varName().GetText()))
                            {
                                if(dt.GetDataType(env[ctx.simpleExpression().varName().GetText()].Value) == typeof(int))
                                {
                                    parameters[ctx.simpleExpression().varName().GetText()] = Convert.ToInt32(env[ctx.simpleExpression().varName().GetText()].GetValue());
                                }
                                else if (dt.GetDataType(env[ctx.simpleExpression().varName().GetText()].Value) == typeof(float))
                                {
                                    parameters[ctx.simpleExpression().varName().GetText()] = Convert.ToDouble(env[ctx.simpleExpression().varName().GetText()].GetValue());
                                }
                                else
                                {
                                    parameters[ctx.simpleExpression().varName().GetText()] = env[ctx.simpleExpression().varName().GetText()].GetValue();
                                }
                            }
                        }
                    }
                    if(ctx.expression() != null)
                    {
                        parameters = ReplaceVar(ctx, env, parameters);
                    }
                }
            }
            if(context.simpleExpression() != null)
            {
                if (context.simpleExpression().varName() != null)
                {
                    if (!parameters.ContainsKey(context.simpleExpression().varName().GetText()))
                    {
                        parameters[context.simpleExpression().varName().GetText()] = env[context.simpleExpression().varName().GetText()].GetValue();
                    }
                }
            }
            return parameters;
        }

        public string EvaluateMath(BoaScriptParser.ExpressionContext context, Env env)
        {

            string text = ReplaceArithmeticOp(context.GetText());

            Expression expr = new Expression(text);

            Dictionary<string, object> parameters = ReplaceVar(context, env, new Dictionary<string, object>());

            expr.Parameters = parameters;

            return expr.Evaluate().ToString();
        }
    }
}
