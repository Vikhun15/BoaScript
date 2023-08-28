using Antlr4.Runtime;
using Antlr4.Runtime.Misc;
using System;
using System.Collections.Generic;
using System.Linq;
using System.Security.Cryptography.X509Certificates;
using System.Text;
using System.Threading.Tasks;
using System.Data;

namespace AntlrTester
{
    public class BoaScriptVisitor : BoaScriptBaseVisitor<object>
    {
        Env env;
        TypeSystem ts;


        private static string GetPosition(ParserRuleContext ctx)
        {
            return $"({ctx.Start.Line},{ctx.Start.Column})";
        }

        private void AddVariableToScope(ParserRuleContext ctx, Symbol symbol) 
        {
            try
            {
                env[symbol.Name] = symbol;
            }
            catch
            {
                Console.WriteLine($"error at {GetPosition(ctx)}: variable {symbol.Name} is already in scope");
            }
        }

        private Symbol GetVariableFromScope(ParserRuleContext ctx, string varName) 
        {
            var symbol = env[varName];
            if(symbol != null) { return symbol; }
            Console.WriteLine($"error at {GetPosition(ctx)}: variable {symbol.Name} does not exist");
            return null;
        }

        BSType GetType(BoaScriptParser.SimpleExpressionContext context)
        {
            if(context.varName() != null)
            {
                Symbol symbol = null;
                var varName = context.varName();
                symbol = GetVariableFromScope(varName, varName.GetText());
                return symbol?.Type ?? ts.ERROR;
            }
            if(context.INT() != null)
            {
                return ts.INT;
            }
            if (context.BOOLEAN() != null)
            {
                return ts.BOOLEAN;
            }
            if (context.STRING() != null)
            {
                return ts.STRING;
            }
            if (context.CHAR() != null)
            {
                return ts.CHAR;
            }
            if (context.FLOAT() != null)
            {
                return ts.FLOAT;
            }
            if (context.NULL() != null)
            {
                return ts.NULL;
            }
            return null;
        }

        public override object VisitProgram([NotNull] BoaScriptParser.ProgramContext context)
        {

            //Véletlen felfeldezés => lehetséges error jelölés
            //Console.ForegroundColor = ConsoleColor.Red;

            //Console.WriteLine("idk");

            //Console.ForegroundColor = ConsoleColor.Gray;

            env = new Env();
            ts = new TypeSystem();
            return base.VisitProgram(context);
        }

        public override object VisitAssignStatement([NotNull] BoaScriptParser.AssignStatementContext context)
        {
            var expressionType = GetType(context.expression().simpleExpression());
            var varName = context.varName().GetText();
            var symbol = GetVariableFromScope(context.varName(), varName);

            if(symbol != null)
            {
                var varType = symbol.Type;
                if (!expressionType.InheritsFrom(varType))
                {
                    Console.WriteLine($"error at {GetPosition(context)}: type '{expressionType.Name}' is not assignable to variable '{varName}' of type '{varType.Name}'");
                }
            }

            return base.VisitAssignStatement(context);
        }

        public override object VisitBlock([NotNull] BoaScriptParser.BlockContext context)
        {

            this.env = new Env(this.env);
            //Console.WriteLine("Block visited, current environment: ");
            //Console.WriteLine(env.ToString());

            var result = base.VisitBlock(context);
            this.env = this.env.Previous;


            return result;
        }

        public override object VisitVariableDeclaration([NotNull] BoaScriptParser.VariableDeclarationContext context)
        {
            var varName = context.varName().GetText();
            if(context.GetChild(0).GetText() == "var")
            {
                if(context.expression() == null)
                {
                    Console.WriteLine($"error with variable declaration {GetPosition(context)}");
                }
                else
                {
                    var expression = context.expression();
                    var typeName = GetType(expression.simpleExpression());
                    var symbol = new Symbol(varName, typeName, expression.simpleExpression());
                    AddVariableToScope(context.varName(), symbol);
                }
            }
            else
            {
                var type = ts[context.typeName().GetText()];
                if(context.expression() != null)
                {
                    var symbol = new Symbol(varName, type);
                    AddVariableToScope(context.varName(), symbol);
                }
                else
                {
                    var expressionType = GetType(context.expression().simpleExpression());
                    if (!expressionType.InheritsFrom(type))
                    {
                        Console.WriteLine($"error at {GetPosition(context)}, type '{expressionType.Name}' of expression is not compatible with the type '{type.Name}' of the variable");
                    }
                    else
                    {
                        var symbol = new Symbol(context.varName().GetText(), type);
                        AddVariableToScope(context.varName(), symbol);
                    }
                }
            }
            //Console.WriteLine("Var declaration visited, current environment: ");
            //Console.WriteLine(this.env.ToString());
            return base.VisitVariableDeclaration(context);
        }

        public override object VisitIfStatement([NotNull] BoaScriptParser.IfStatementContext context)
        {

            Condition cond = new Condition();

            if (cond.Evaluate(context.expression(), env))
            {
                return base.VisitBlock(context.block());
            }
            else
            {
                if (context.elseifStatement() != null)
                {
                    return base.VisitElseifStatement(context.elseifStatement());
                }
                else if (context.elseStatement() != null)
                {
                    return base.VisitElseStatement(context.elseStatement());
                }
            }

            return base.VisitElseifStatement(context.elseifStatement());
        }

        public override object VisitElseifStatement([NotNull] BoaScriptParser.ElseifStatementContext context)
        {
            Condition cond = new Condition();

            if (cond.Evaluate(context.expression(), env))
            {
                return base.VisitBlock(context.block());
            }
            else
            {

                if (context.elseifStatement() != null)
                {
                    return base.VisitElseifStatement(context.elseifStatement());
                }
                else if (context.elseStatement() != null)
                {
                    return base.VisitElseStatement(context.elseStatement());
                }
            }

            return base.VisitElseifStatement(context);
        }

        public override object VisitElseStatement([NotNull] BoaScriptParser.ElseStatementContext context)
        {
            //Ezt miért látogatja meg?
            return base.VisitElseStatement(context);
        }

        public override object VisitPrintStatement([NotNull] BoaScriptParser.PrintStatementContext context)
        {
            if (context.allData() != null)
            {
                string txt = context.allData().GetText().Trim('"').Trim('\'');

                Console.WriteLine(txt);
            }
            if (context.varName() != null)
            {
                if (env.ContainsVariable(context.varName().GetText()))
                {
                    Console.WriteLine(env[context.varName().GetText()].GetValue());
                }
                else
                {
                    Console.WriteLine($"error at position {GetPosition(context)}: variable with name doesn't exist");
                }
            }
            return base.VisitPrintStatement(context);
        }
    }
}
