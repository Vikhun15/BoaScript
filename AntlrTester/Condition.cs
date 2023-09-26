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
            bool left = false;
            bool right = false;
            bool result = false;

            if(context.negation() != null)
            {
                result = !Evaluate(context.negation().expression(), env);
            }
            else if(context.simpleExpression() != null)
            {
                if(context.simpleExpression().varName() != null)
                {
                    result = Convert.ToBoolean(env[context.simpleExpression().varName().GetText()].GetValue());
                }
                if(context.simpleExpression().BOOLEAN() != null)
                {
                    result = Convert.ToBoolean(context.simpleExpression().BOOLEAN().GetText());
                }
            }
            else if(context.brExpression() != null)
            {
                result = Evaluate(context.brExpression().expression(), env);
            }
            else if (context.logicalOp() != null)
            {
                left = Evaluate(context.expression()[0], env);
                right = Evaluate(context.expression()[1], env);

                var lOp = context.logicalOp();

                if(lOp.OR() != null)
                {
                    result = left || right;
                }
                if(lOp.AND() != null)
                {
                    result = left && right;
                }
            }
            else if(context.compOp() != null)
            {
                double leftV = 0;
                double rightV = 0;

                if (context.expression()[0].arithmeticOp() != null)
                {
                    leftV = Convert.ToDouble(EvaluateMath(context.expression()[0], env));       
                }
                else if (context.expression()[0].simpleExpression() != null)
                {
                    if(context.expression()[0].simpleExpression().varName() != null)
                    {
                        leftV = Convert.ToDouble(env[context.expression()[0].simpleExpression().varName().GetText()].GetValue());
                    }
                    if(context.expression()[0].simpleExpression().INT() != null ||context.expression()[0].simpleExpression().FLOAT() != null)
                    {
                        leftV = Convert.ToDouble(context.expression()[0].simpleExpression().GetText());
                    }
                }

                if (context.expression()[1].arithmeticOp() != null)
                {
                    rightV = Convert.ToDouble(EvaluateMath(context.expression()[1], env));
                }
                else if (context.expression()[1].simpleExpression() != null)
                {
                    if (context.expression()[1].simpleExpression().varName() != null)
                    {
                        rightV = Convert.ToDouble(env[context.expression()[1].simpleExpression().varName().GetText()].GetValue());
                    }
                    if (context.expression()[1].simpleExpression().INT() != null || context.expression()[1].simpleExpression().FLOAT() != null)
                    {
                        rightV = Convert.ToDouble(context.expression()[1].simpleExpression().GetText());
                    }
                }

                if(context.compOp().EQUAL() != null)
                {
                    result = leftV == rightV;
                }
                if(context.compOp().NEQUAL() != null)
                {
                    result = leftV != rightV;
                }
                if (context.compOp().GREATER() != null)
                {
                    result = leftV > rightV;
                }
                if (context.compOp().GREATEREQ() != null)
                {
                    result = leftV >= rightV;
                }
                if (context.compOp().LESS() != null)
                {
                    result = leftV < rightV;
                }
                if (context.compOp().LESSEQ() != null)
                {
                    result = leftV <= rightV;
                }
            }
            

            return result;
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
