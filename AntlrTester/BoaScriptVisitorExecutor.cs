using Antlr4.Runtime.Misc;
using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace AntlrTester
{
    public class BoaScriptVisitorExecutor : BoaScriptBaseVisitor<object>
    {
        Env env;
        TypeSystem ts;

        public BoaScriptVisitorExecutor(Env env) 
        {
            this.env = env;
        }

        public object VisitInBlock_([NotNull] BoaScriptParser.InBlockContext context)
        {
            foreach(var temp in context.statementList().statement())
            {
                if(temp.statementLine() != null)
                {
                    if(temp.statementLine().printStatement() != null)
                    {
                        VisitPrintStatement_(temp.statementLine().printStatement());
                    }
                    if (temp.statementLine().assignStatement() != null)
                    {
                        VisitAssignStatement_(temp.statementLine().assignStatement());
                    }
                }
            }

            return base.VisitInBlock(context);
        }

        public override object VisitIfStatement([NotNull] BoaScriptParser.IfStatementContext context)
        {
            Condition cond = new Condition();

            if(cond.Evaluate(context.expression(), env))
            {
                return VisitInBlock_(context.inBlock());
            }
            else
            {
                if(context.elseifStatement() != null)
                {
                    VisitElseifStatement_(context.elseifStatement());
                }
                else if (context.elseStatement() != null)
                {
                    VisitElseStatement_(context.elseStatement());
                }
            }

            return base.VisitIfStatement(context);
        }

        public object VisitElseifStatement_([NotNull] BoaScriptParser.ElseifStatementContext context)
        {
            Condition cond = new Condition();
            if (cond.Evaluate(context.expression(), env))
            {
                VisitInBlock_(context.inBlock());
            }
            else
            {
                if (context.elseifStatement() != null)
                {
                    VisitElseifStatement_(context.elseifStatement());
                }
                else if (context.elseStatement() != null)
                {
                    VisitElseStatement_(context.elseStatement());
                }
            }

            return base.VisitElseifStatement(context);
        }

        public object VisitElseStatement_([NotNull]BoaScriptParser.ElseStatementContext context)
        {
            VisitInBlock_(context.inBlock());
            return base.VisitElseStatement(context);
        }

        public void VisitAssignStatement_([NotNull] BoaScriptParser.AssignStatementContext context)
        {
            Condition cond = new Condition();

            if(context.expression().logicalOp() != null)
            {
                env[context.varName().GetText()].Value.value = cond.Evaluate(context.expression(), env);
            }
            else if(context.expression().arithmeticOp() != null)
            {
                env[context.varName().GetText()].Value.value = cond.EvaluateMath(context.expression(), env);
            }
            else
            {
                env[context.varName().GetText()].Value.value = context.GetText();
            }
        }

        public override object VisitWhileStatement([NotNull] BoaScriptParser.WhileStatementContext context)
        {
            Condition cond = new Condition();
            bool expr = cond.Evaluate(context.expression(), env);
            while (expr)
            {
                VisitInBlock_(context.inBlock());
                expr = cond.Evaluate(context.expression(), env);
            }


            return base.VisitWhileStatement(context);
        }

        public override object VisitDowhileStatement([NotNull] BoaScriptParser.DowhileStatementContext context)
        {
            Condition cond = new Condition();
            bool expr = cond.Evaluate(context.expression(), env);
            do
            {
                VisitInBlock_(context.inBlock());
                expr = cond.Evaluate(context.expression(), env);
            } while (expr);


            return base.VisitDowhileStatement(context);
        }

        public override object VisitForStatement([NotNull] BoaScriptParser.ForStatementContext context)
        {

            Condition cond = new Condition();
            for (; cond.Evaluate(context.expression()[0], env); VisitAssignStatement_(context.assignStatement()))
            {
                //TODO: all the possibilities
                VisitInBlock_(context.inBlock());
            }

            return base.VisitForStatement(context);
        }

        private void VisitPrintStatement_([NotNull] BoaScriptParser.PrintStatementContext context)
        {
            if(context.varName() != null)
            {
                Console.WriteLine(env[context.varName().ID().GetText()].GetValue());
            }
            else
            {
                Console.WriteLine(context.allData().GetText().Trim('\'').Trim('"'));
            }
        }
    }
}
