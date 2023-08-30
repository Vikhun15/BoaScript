using Antlr4.Runtime;
using Antlr4.Runtime.Misc;
using System;
using System.Collections.Generic;
using System.Linq;
using System.Security.Cryptography.X509Certificates;
using System.Text;
using System.Threading.Tasks;
using System.Data;
using System.Runtime.Remoting.Messaging;
using System.Diagnostics;

namespace AntlrTester
{
    public class BoaScriptVisitor : BoaScriptBaseVisitor<object>
    {
        Env env;
        TypeSystem ts;
        public int count = 0;
        public List<Error> errors = new List<Error>();


        private static string GetPosition(ParserRuleContext ctx)
        {
            return $"in line {ctx.Start.Line} from column {ctx.Start.Column} to column {ctx.Start.Column + ctx.GetText().Count()}";
        }

        private static int[] GetErrorPosition(ParserRuleContext ctx)
        {
            return new int[3] {ctx.Start.Line, ctx.Start.Column, (ctx.Start.Column + ctx.GetText().Count())};
        }

        private void WriteError(string errorText, ParserRuleContext context)
        {
            Console.ForegroundColor = ConsoleColor.Red;
            Console.WriteLine($"Error {GetPosition(context)}, " + errorText);
            errors.Add(new Error($"Error {GetPosition(context)}, " + errorText, GetErrorPosition(context)));
            Console.ForegroundColor = ConsoleColor.Gray;
            count++;
        }

        private void AddVariableToScope(ParserRuleContext context, Symbol symbol, Env nEnv) 
        {
            try
            {
                nEnv[symbol.Name] = symbol;
            }
            catch
            {
                WriteError($"variable '{symbol.Name}' is already in scope", context);
            }
        }

        private Symbol GetVariableFromScope(ParserRuleContext context, string varName) 
        {
            var symbol = env[varName];
            if(symbol != null) { return symbol; }
            WriteError($"variable '{symbol.Name}' does not exist", context);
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
            env = new Env("main");
            ts = new TypeSystem();
            return base.VisitProgram(context);
        }

        public override object VisitAssignStatement([NotNull] BoaScriptParser.AssignStatementContext context)
        {
            CheckExpression(context.expression());

            BSType expressionType;

            if (env.ContainsVariable(context.varName().GetText()))
            {
                expressionType = env[context.varName().GetText()].Type;
            }
            else if (context.expression().simpleExpression() != null)
            {
                expressionType = GetType(context.expression().simpleExpression());
            }
            else
            {
                expressionType = ts.CreateType("int");
            }
            var varName = context.varName().GetText();
            var symbol = GetVariableFromScope(context.varName(), varName);

            if(symbol != null)
            {
                var varType = symbol.Type;
                if (!expressionType.InheritsFrom(varType))
                {
                    WriteError($"type '{expressionType.Name}' is not assignable to variable '{varName}' of type '{varType.Name}'", context);
                }
            }

            return base.VisitAssignStatement(context);
        }


        public override object VisitVariableDeclaration([NotNull] BoaScriptParser.VariableDeclarationContext context)
        {
            var varName = context.varName().GetText();
            CheckVarDecErrors(context);
            if(context.GetChild(0).GetText() == "var")
            {
                if(context.expression() != null)
                {
                    CheckExpression(context.expression());
                    if (context.expression().simpleExpression() != null)
                    {
                        DataTypes dt = new DataTypes();
                        if(dt.GetDataType(context.expression().simpleExpression()) == null && context.expression().simpleExpression().NULL() ==  null)
                        {
                            return base.VisitVariableDeclaration(context);
                        }
                    }

                    var expression = context.expression();
                    var typeName = GetType(expression.simpleExpression());
                    var symbol = new Symbol(varName, typeName, expression.simpleExpression());
                    AddVariableToScope(context.varName(), symbol, env);
                }
            }
            else
            {
                var type = ts[context.typeName().GetText()];
                if(context.expression() != null)
                {
                    var symbol = new Symbol(varName, type);
                    AddVariableToScope(context.varName(), symbol, env);
                }
                else
                {
                    var expressionType = GetType(context.expression().simpleExpression());
                    if (expressionType.InheritsFrom(type))
                    {
                        var symbol = new Symbol(context.varName().GetText(), type);
                        AddVariableToScope(context.varName(), symbol, env);
                    }
                }
            }

            return base.VisitVariableDeclaration(context);
        }

        private void CheckVarDecErrors(BoaScriptParser.VariableDeclarationContext context)
        {
            var varName = context.varName().GetText();
            if (context.GetChild(0).GetText() == "var")
            {
                if (context.expression() == null)
                {
                    WriteError($"invalid variable declaration", context);
                }
                else
                {
                    CheckExpression(context.expression());
                    MatchDataType(context);
                    if (context.expression().simpleExpression() != null)
                    {
                        DataTypes dt = new DataTypes();
                        if (dt.GetDataType(context.expression().simpleExpression()) == null && context.expression().simpleExpression().NULL() == null)
                        {
                            WriteError("Invalid value for variable declaration", context.expression().simpleExpression());
                        }
                    }
                }
            }
            else
            {
                var type = ts[context.typeName().GetText()];
                if (context.expression() == null)
                {
                    var expressionType = GetType(context.expression().simpleExpression());
                    if (!expressionType.InheritsFrom(type))
                    {
                        WriteError($"type '{expressionType.Name}' of expression is not compatible with the type '{type.Name}' of the variable", context);
                    }
                }
            }
        }

        private void MatchDataType(BoaScriptParser.VariableDeclarationContext context)
        {
            if(context.typeName().INT_TYPE() != null && context.expression().simpleExpression().INT() == null)
            {
                WriteError("Wrong type, expected 'int'", context.typeName());
            }
            if (context.typeName().STRING_TYPE() != null && context.expression().simpleExpression().STRING() == null)
            {
                WriteError("Wrong type, expected 'string'", context.typeName());
            }
            if (context.typeName().CHAR_TYPE() != null && context.expression().simpleExpression().CHAR() == null)
            {
                WriteError("Wrong type, expected 'char'", context.typeName());
            }
            if (context.typeName().FLOAT_TYPE() != null && context.expression().simpleExpression().FLOAT() == null)
            {
                WriteError("Wrong type, expected 'float'", context.typeName());
            }
            if (context.typeName().BOOLEAN_TYPE() != null && context.expression().simpleExpression().BOOLEAN() == null)
            {
                WriteError("Wrong type, expected 'boolean'", context.typeName());
            }
        }

        private void CheckCondition(BoaScriptParser.ExpressionContext context)
        {


            Condition cond = new Condition();

            DataTypes dt = new DataTypes();

            BoaScriptParser.SimpleExpressionContext leftSide = null;
            BoaScriptParser.SimpleExpressionContext rightSide = null;


            if (context.simpleExpression() == null)
            {
                leftSide = context.expression()[0].simpleExpression();
                rightSide = context.expression()[1].simpleExpression();


                if (context.expression()[0].simpleExpression().varName() != null)
                {
                    try
                    {
                        leftSide = env[context.expression()[0].simpleExpression().varName().GetText()].Value;
                    }
                    catch
                    {
                        WriteError($"variable doesn't exist", context.expression()[0].simpleExpression().varName());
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
                        WriteError($"variable doesn't exist", context.expression()[1].simpleExpression().varName());
                    }
                }
                if (dt.GetDataType(leftSide) != dt.GetDataType(rightSide))
                {
                    WriteError($"wrong data types", context);
                }
            }

        }

        private int? CheckMath(BoaScriptParser.ExpressionContext context)
        {
            int? value = null;

            if(context.simpleExpression() != null)
            {
                if(context.simpleExpression().varName() != null)
                {
                    var val = env[context.simpleExpression().varName().GetText()];
                    if(val.Type.Name != "int")
                    {
                        WriteError("Wrong variable type, expected 'int'", context.simpleExpression().varName());
                    }
                    else if(val.Value == null)
                    {
                        WriteError("Wrong variable value, expected 'int'", context.simpleExpression().varName());
                    }
                    else
                    {
                        value = Convert.ToInt32(val);
                    }
                }
                else
                {
                    value = Convert.ToInt32(context.simpleExpression().GetText());
                }
            }
            else
            {
                foreach(BoaScriptParser.ExpressionContext ctx in context.expression())
                {

                    CheckMath(ctx);
                }
            }
            return value;
        }

        private void CheckExpression(BoaScriptParser.ExpressionContext context)
        {
            DataTypes dt = new DataTypes();
            if(context.simpleExpression() != null)
            {
                if(dt.GetDataType(context.simpleExpression()) == null && context.simpleExpression().NULL() == null)
                {
                    WriteError("Wrong data type", context.simpleExpression());
                }
            }
            else if(context.logicalOp() != null)
            {
                if(context.expression().Count() < 2)
                {
                    WriteError("Wrong amount of expressions", context);
                }
                if (!dt.ValidLogicalOp(context.logicalOp()))
                {
                    WriteError("Wrong type of logical operator", context.logicalOp());
                }
                CheckCondition(context);
            }
            else if(context.arithmeticOp() != null)
            {
                if (context.expression().Count() < 2)
                {
                    WriteError("Wrong amount of expressions", context);
                }
                else
                {
                    if (context.expression()[0].simpleExpression() != null)
                    {

                        if(context.expression()[0].simpleExpression().INT() == null)
                        {
                            WriteError("Wrong data type, expected 'int'", context.expression()[0]);
                        }
                    }
                    if (context.expression()[1].simpleExpression().INT() == null)
                    {
                        WriteError("Wrong data type, expected 'int'", context.expression()[1]);
                    }
                    int? leftSide = CheckMath(context.expression()[0]);
                    int? rightSide = CheckMath(context.expression()[1]);
                    if (context.arithmeticOp().DIV() != null && (rightSide == 0 || rightSide == null))
                    {
                        WriteError("Cannot divide by 0", context.expression()[1]);
                    }
                }
                if (!dt.ValidArithmeticOp(context.arithmeticOp()))
                {
                    WriteError("Wrong type of arithmetic operator", context.arithmeticOp());
                }
            }
        }

        public override object VisitBlock([NotNull] BoaScriptParser.BlockContext context)
        {
            Console.WriteLine(env.ToString());
            return base.VisitBlock(context);
        }

        public override object VisitIfStatement([NotNull] BoaScriptParser.IfStatementContext context)
        {
            CheckExpression(context.expression());

            if(context.elseifStatement() != null)
            {
                VisitElseifStatement(context.elseifStatement());
            }
            if(context.elseStatement() != null)
            {
                VisitElseStatement(context.elseStatement());
            }

            return base.VisitIfStatement(context);
        }

        public override object VisitElseifStatement([NotNull] BoaScriptParser.ElseifStatementContext context)
        {
            CheckExpression(context.expression());

            if (context.elseifStatement() != null)
            {
                base.VisitElseifStatement(context.elseifStatement());
            }
            if (context.elseStatement() != null)
            {
                base.VisitElseStatement(context.elseStatement());
            }

            return base.VisitElseifStatement(context);
        }

        public override object VisitPrintStatement([NotNull] BoaScriptParser.PrintStatementContext context)
        {

            if(context.varName() != null)
            {
                if (!env.ContainsVariable(context.varName().GetText()))
                {
                    WriteError($"variable with name '{context.varName().GetText()}' doesn't exist", context.varName());
                }
            }
            if(context.allData() != null)
            {
                DataTypes dt = new DataTypes();
                if (dt.GetDataType(context.allData()) == null && context.allData().NULL() == null && context.allData().expression() == null)
                {
                    WriteError("incorrect data type", context.allData());
                    count++;
                }
            }
            return base.VisitPrintStatement(context);
        }

        public override object VisitWhileStatement([NotNull] BoaScriptParser.WhileStatementContext context)
        {
            return base.VisitWhileStatement(context);
        }

        public override object VisitFunctionStatement([NotNull] BoaScriptParser.FunctionStatementContext context)
        {
            if (!env.ContainsVariable(context.ID().GetText()))
            {

                var symbol = new Symbol(context.ID().GetText(), new TypeSystem().CreateType("function"));

                Env nEnv = new Env(context.ID().GetText());

                foreach (BoaScriptParser.ParameterContext ctx in context.parameter())
                {
                    if(ctx.variableDeclaration() != null)
                    {
                        base.VisitVariableDeclaration(ctx.variableDeclaration());
                        AddVariableToScope(ctx, new Symbol(
                                                ctx.variableDeclaration().varName().GetText(),
                                                GetType(ctx.variableDeclaration().expression().simpleExpression())),
                                                nEnv);
                    }
                    if (ctx.assignStatement() != null)
                    {
                        try
                        {
                            Symbol variable = env[ctx.assignStatement().varName().GetText()];
                            nEnv[variable.Name] = variable;
                        }
                        catch
                        {
                            WriteError($"Variable with name '{ctx.assignStatement().varName().GetText()}' doesn't exist in the current context", ctx.assignStatement().varName());
                        }
                    }
                }
                env.AddEnv(nEnv);
            }
            else
            {
                if (!(env[context.ID().GetText()].Type.Name == "function"))
                {

                    var symbol = new Symbol(context.ID().GetText(), new TypeSystem().CreateType("function"));

                    Env nEnv = new Env(context.ID().GetText());

                    foreach (BoaScriptParser.ParameterContext ctx in context.parameter())
                    {
                        if (ctx.variableDeclaration() != null)
                        {
                            base.VisitVariableDeclaration(ctx.variableDeclaration());
                            //Azt kell megoldani, hogy a megfelelő scope-ba lehessen pakolászni a változókat
                            AddVariableToScope(ctx, new Symbol(
                                                    ctx.variableDeclaration().varName().GetText(),
                                                    GetType(ctx.variableDeclaration().expression().simpleExpression())),
                                                    nEnv);
                        }
                        if (ctx.assignStatement() != null)
                        {
                            try
                            {
                                Symbol variable = env[ctx.assignStatement().varName().GetText()];
                                nEnv[variable.Name] = variable;
                            }
                            catch
                            {
                                WriteError($"Variable with name '{ctx.assignStatement().varName().GetText()}' doesn't exist in the current context", ctx.assignStatement().varName());
                            }
                        }
                    }
                    env.AddEnv(nEnv);
                }
                else
                {
                    WriteError($"function with name '{context.ID().GetText()}' already exists", context);
                }
            }


            return base.VisitFunctionStatement(context);
        }

        public override object VisitClassStatement([NotNull] BoaScriptParser.ClassStatementContext context)
        {
            if (!env.ContainsVariable(context.ID().GetText()))
            {
                Env nEnv = new Env(context.ID().GetText());
                env.AddEnv(nEnv);
            }
            else
            {
                if (!(env[context.ID().GetText()].Type.Name == "class"))
                {
                    Env nEnv = new Env(context.ID().GetText());
                    env.AddEnv(nEnv);
                }
                else
                {
                    WriteError($"Class with name '{context.ID().GetText()}' already exists", context);
                }
            }

            return base.VisitClassStatement(context);
        }
    }
}
