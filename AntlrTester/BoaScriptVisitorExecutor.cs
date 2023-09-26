using Antlr4.Runtime.Misc;
using System;
using System.Collections.Generic;
using System.Linq;
using System.Runtime.CompilerServices;
using System.Text;
using System.Threading.Tasks;

namespace AntlrRunner
{
    public class BoaScriptVisitorExecutor : BoaScriptBaseVisitor<object>
    {
        Env env;

        public BoaScriptVisitorExecutor(Env env) 
        {
            this.env = env;
        }

        public override object VisitInBlock([NotNull] BoaScriptParser.InBlockContext context)
        {
            return base.VisitInBlock(context);
        }

        public override object VisitIfStatement([NotNull] BoaScriptParser.IfStatementContext context)
        {
            Condition cond = new Condition();


            bool expr = false;

            if (context.expression() != null)
            {
                expr = cond.Evaluate(context.expression(), env);
            }
            if (context.varName() != null)
            {
                expr = Convert.ToBoolean(env[context.varName().GetText()].GetValue());
            }
            if (context.BOOLEAN() != null)
            {
                expr = Convert.ToBoolean(context.BOOLEAN().GetText());
            }

            if (expr)
            {
                return base.VisitInBlock(context.inBlock());
            }
            else
            {
                if(context.elseifStatement() != null)
                {
                    return VisitElseifStatement(context.elseifStatement());
                }
                else if (context.elseStatement() != null)
                {
                    return base.VisitElseStatement(context.elseStatement());
                }
            }

            return null;
        }

        public override object VisitElseifStatement([NotNull] BoaScriptParser.ElseifStatementContext context)
        {
            Condition cond = new Condition();

            bool expr = false;

            if (context.expression() != null)
            {
                expr = cond.Evaluate(context.expression(), env);
            }
            if (context.varName() != null)
            {
                expr = Convert.ToBoolean(env[context.varName().GetText()].GetValue());
            }
            if (context.BOOLEAN() != null)
            {
                expr = Convert.ToBoolean(context.BOOLEAN().GetText());
            }

            if (expr)
            {
                return base.VisitInBlock(context.inBlock());
            }
            else
            {
                if (context.elseifStatement() != null)
                {
                    return VisitElseifStatement(context.elseifStatement());
                }
                else if (context.elseStatement() != null)
                {
                    return base.VisitElseStatement(context.elseStatement());
                }
            }

            return null;
        }

        public override object VisitElseStatement([NotNull]BoaScriptParser.ElseStatementContext context)
        {
            return base.VisitInBlock(context.inBlock());
        }

        public override object VisitAssignStatement([NotNull] BoaScriptParser.AssignStatementContext context)
        {
            Condition cond = new Condition();


            if(context.expression() != null && context.assignPostfix() == null)
            {
                if (context.expression().logicalOp() != null)
                {
                    env[context.varName().GetText()].Value.value = cond.Evaluate(context.expression(), env);
                }
                else if (context.expression().arithmeticOp() != null)
                {
                    env[context.varName().GetText()].Value.value = cond.EvaluateMath(context.expression(), env);
                }
                else
                {
                    env[context.varName().GetText()].Value.value = context.GetText();
                }
            }
            if(context.assignPrefix() != null)
            {
                if(context.assignPrefix().INC() != null)
                {
                    env[context.varName().GetText()].Value.value = Convert.ToInt32(env[context.varName().GetText()].Value.value) + 1;
                }
                if (context.assignPrefix().DEC() != null)
                {
                    env[context.varName().GetText()].Value.value = Convert.ToInt32(env[context.varName().GetText()].Value.value) - 1;
                }
            }
            if (context.assignPostfix() != null)
            {
                if (env[context.varName().GetText()].Value.INT != null)
                {
                    if (context.assignPostfix().PLUSE() != null)
                    {
                        env[context.varName().GetText()].Value.value = Convert.ToInt32(env[context.varName().GetText()].Value.value)
                                                                     + Convert.ToInt32(cond.EvaluateMath(context.expression(), env));
                    }
                    if (context.assignPostfix().MINUSE() != null)
                    {
                        env[context.varName().GetText()].Value.value = Convert.ToInt32(env[context.varName().GetText()].Value.value)
                                                                     - Convert.ToInt32(cond.EvaluateMath(context.expression(), env));
                    }
                    if (context.assignPostfix().MULTE() != null)
                    {
                        env[context.varName().GetText()].Value.value = Convert.ToInt32(env[context.varName().GetText()].Value.value)
                                                                     * Convert.ToInt32(cond.EvaluateMath(context.expression(), env));
                    }
                    if (context.assignPostfix().DIVE() != null)
                    {
                        env[context.varName().GetText()].Value.value = Convert.ToInt32(env[context.varName().GetText()].Value.value)
                                                                     / Convert.ToInt32(cond.EvaluateMath(context.expression(), env));
                    }
                    if (context.assignPostfix().POWE() != null)
                    {
                        env[context.varName().GetText()].Value.value = Convert.ToInt32(env[context.varName().GetText()].Value.value)
                                                                     ^ Convert.ToInt32(cond.EvaluateMath(context.expression(), env));
                    }
                    if (context.assignPostfix().MODE() != null)
                    {
                        env[context.varName().GetText()].Value.value = Convert.ToInt32(env[context.varName().GetText()].Value.value)
                                                                     % Convert.ToInt32(cond.EvaluateMath(context.expression(), env));
                    }
                }
                if (env[context.varName().GetText()].Value.FLOAT != null)
                {
                    if (context.assignPostfix().PLUSE() != null)
                    {
                        env[context.varName().GetText()].Value.value = Convert.ToDouble(env[context.varName().GetText()].Value.value)
                                                                     + Convert.ToDouble(cond.EvaluateMath(context.expression(), env));
                    }
                    if (context.assignPostfix().MINUSE() != null)
                    {
                        env[context.varName().GetText()].Value.value = Convert.ToDouble(env[context.varName().GetText()].Value.value)
                                                                     - Convert.ToDouble(cond.EvaluateMath(context.expression(), env));
                    }
                    if (context.assignPostfix().MULTE() != null)
                    {
                        env[context.varName().GetText()].Value.value = Convert.ToDouble(env[context.varName().GetText()].Value.value)
                                                                     * Convert.ToDouble(cond.EvaluateMath(context.expression(), env));
                    }
                    if (context.assignPostfix().DIVE() != null)
                    {
                        env[context.varName().GetText()].Value.value = Convert.ToDouble(env[context.varName().GetText()].Value.value)
                                                                     / Convert.ToDouble(cond.EvaluateMath(context.expression(), env));
                    }
                    if (context.assignPostfix().POWE() != null)
                    {
                        env[context.varName().GetText()].Value.value = Math.Pow(Convert.ToDouble(env[context.varName().GetText()].Value.value),
                                                                                Convert.ToDouble(cond.EvaluateMath(context.expression(), env)));
                    }
                    if (context.assignPostfix().MODE() != null)
                    {
                        env[context.varName().GetText()].Value.value = Convert.ToDouble(env[context.varName().GetText()].Value.value)
                                                                     % Convert.ToDouble(cond.EvaluateMath(context.expression(), env));
                    }
                }
            }

            return base.VisitAssignStatement(context);
        }

        public override object VisitWhileStatement([NotNull] BoaScriptParser.WhileStatementContext context)
        {
            Condition cond = new Condition();

            bool expr = false;

            if (context.expression() != null)
            {
                expr = cond.Evaluate(context.expression(), env);
            }
            if (context.varName() != null)
            {
                expr = Convert.ToBoolean(env[context.varName().GetText()].GetValue());
            }
            if(context.BOOLEAN() != null)
            {
                expr = Convert.ToBoolean(context.BOOLEAN().GetText());
            }

            
            while (expr)
            {
                base.VisitInBlock(context.inBlock());
                expr = cond.Evaluate(context.expression(), env);
            }


            return null;
        }

        public override object VisitDowhileStatement([NotNull] BoaScriptParser.DowhileStatementContext context)
        {
            Condition cond = new Condition();
            bool expr = false;

            if (context.expression() != null)
            {
                expr = cond.Evaluate(context.expression(), env);
            }
            if (context.varName() != null)
            {
                expr = Convert.ToBoolean(env[context.varName().GetText()].GetValue());
            }
            if (context.BOOLEAN() != null)
            {
                expr = Convert.ToBoolean(context.BOOLEAN().GetText());
            }
            do
            {
                base.VisitInBlock(context.inBlock());
                expr = cond.Evaluate(context.expression(), env);
            } while (expr);


            return null;
        }

        public override object VisitForStatement([NotNull] BoaScriptParser.ForStatementContext context)
        {
            Condition cond = new Condition();
            if(context.expression() != null)
            {
                for (; cond.Evaluate(context.expression(), env);)
                {
                    base.VisitInBlock(context.inBlock());
                    VisitAssignStatement(context.assignStatement());
                }
            }
            else
            {
                for (; Convert.ToBoolean(context.BOOLEAN().GetText());)
                {
                    base.VisitInBlock(context.inBlock());
                    VisitAssignStatement(context.assignStatement());
                }
            }

            return null;
        }

        public override object VisitForeachStatement([NotNull] BoaScriptParser.ForeachStatementContext context)
        {
            foreach(var x in env[context.varName().GetText()].ListValue)
            {
                env[context.ID().GetText()].Value = x.Value;
                VisitInBlock(context.inBlock());
            }

            return null;
        }

        public override object VisitLoopStatement([NotNull] BoaScriptParser.LoopStatementContext context)
        {
            for (int i = 0; i < Convert.ToInt32(context.INT().GetText()); ++i)
            {
                base.VisitInBlock(context.inBlock());
            }
            return null;
        }

        public override object VisitPrintStatement([NotNull] BoaScriptParser.PrintStatementContext context)
        {
            if(context.PRINTLINE() != null)
            {
                if (context.varName() != null)
                {
                    Console.WriteLine(env[context.varName().ID().GetText()].GetValue());
                }
                else if(context.allData() == null)
                {
                    Console.WriteLine();
                }
                else if (context.allData().expression() != null)
                {
                    Condition cond = new Condition();
                    Console.WriteLine(cond.EvaluateMath(context.allData().expression(), env));
                }
                else if(context.allData().indexing() != null)
                {
                    Condition cond = new Condition();
                    int index = Convert.ToInt32(cond.EvaluateMath(context.allData().indexing().expression(), env));
                    if(env[context.allData().indexing().varName().GetText()][index] != null)
                    {
                        Console.WriteLine(Convert.ToString(env[context.allData().indexing().varName().GetText()][index].GetValue()));
                    }
                    else
                    {
                        Console.WriteLine("null");
                    }
                }
                else
                {
                    Console.WriteLine(context.allData().GetText().Trim('\'').Trim('"'));
                }
            }
            if (context.PRINT() != null)
            {
                if (context.varName() != null)
                {
                    Console.Write(env[context.varName().ID().GetText()].GetValue());
                }
                else if (context.allData() == null)
                {
                    Console.Write("");
                }
                else if (context.allData().expression() != null)
                {
                    Condition cond = new Condition();
                    Console.Write(cond.EvaluateMath(context.allData().expression(), env));
                }
                else if (context.allData().indexing() != null)
                {
                    Condition cond = new Condition();
                    Console.WriteLine(env[context.allData().indexing().varName().GetText()][Convert.ToInt32(cond.EvaluateMath(context.allData().indexing().expression(), env))].GetValue());
                }
                else
                {
                    Console.Write(context.allData().GetText().Trim('\'').Trim('"'));
                }
            }
            return base.VisitPrintStatement(context);
        }

        public override object VisitFunctionStatement([NotNull] BoaScriptParser.FunctionStatementContext context)
        {
            return null;
        }

        public override object VisitClassInsideCall([NotNull] BoaScriptParser.ClassInsideCallContext context)
        {
            env = env.GetEnv(context.ID().GetText());
            if(context.callingStatement() != null)
            {
                base.VisitCallingStatement(context.callingStatement());
            }
            var result = base.VisitClassInsideCall(context);
            env = env.Parent;
            return result;
        }

        public override object VisitCallingStatement([NotNull] BoaScriptParser.CallingStatementContext context)
        {
            env = env.GetEnv(context.ID().GetText());
            var block = env[context.ID().GetText()].Value.blockContext;
            base.VisitBlock(block);
            var result = base.VisitCallingStatement(context);
            env = env.Parent;
            return result;
        }
    }
}
