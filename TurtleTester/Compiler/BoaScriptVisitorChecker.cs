using Antlr4.Runtime;
using Antlr4.Runtime.Misc;
using System;
using System.Collections.Generic;
using System.Linq;
using System.IO;
using Antlr4.Runtime.Tree;
using AntlrRunner;

namespace TurtleTester
{
    public class BoaScriptVisitor : BoaScriptBaseVisitor<object>
    {
        public Env env;
        TypeSystem ts;
        public int count = 0;
        public List<Error> errors = new List<Error>();
        string path = "";


        public BoaScriptVisitor(string path)
        {
            this.path = path;
        }

        public static IParseTree ReadAst(string fileName)
        {
            var code = File.ReadAllText(Path.Combine(Environment.CurrentDirectory, fileName));
            var inputStream = new AntlrInputStream(code);
            var lexer = new BoaScriptLexer(inputStream);
            var tokenStream = new Antlr4.Runtime.CommonTokenStream(lexer);
            var parser = new BoaScriptParser(tokenStream);
            var context = parser.program();
            return context;
        }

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

        private void AddVariableToScope(ParserRuleContext context, Symbol symbol) 
        {
            try
            {
                env[symbol.Name] = symbol;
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

        private BSType GetType(BoaScriptParser.SimpleExpressionContext context)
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
        private BSType GetType(string ipt)
        {
            if (ipt == "int")
            {
                return ts.INT;
            }
            if (ipt == "bool")
            {
                return ts.BOOLEAN;
            }
            if (ipt == "string")
            {
                return ts.STRING;
            }
            if (ipt == "char")
            {
                return ts.CHAR;
            }
            if (ipt == "float")
            {
                return ts.FLOAT;
            }
            if (ipt == "null")
            {
                return ts.NULL;
            }
            return null;
        }

        public override object VisitProgram([NotNull] BoaScriptParser.ProgramContext context)
        {
            env = new Env("main");
            ts = new TypeSystem();
            var result = base.VisitProgram(context);

            return result;
        }

        public override object VisitAssignStatement([NotNull] BoaScriptParser.AssignStatementContext context)
        {
            if(context.expression() != null)
            {
                CheckExpression(context.expression());

                BSType expressionType;

                if (env.ContainsVariable(context.varName().GetText()))
                {
                    expressionType = env[context.varName().GetText()].Type;
                }
                else if (context.expression().simpleExpression() != null)
                {
                    if(context.expression().simpleExpression().returnStatement() != null)
                    {
                        expressionType = ts["undefined"];
                    }
                    else
                    {
                        expressionType = GetType(context.expression().simpleExpression());
                    }
                }
                else
                {
                    expressionType = ts["int"];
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
            }
            if(context.assignPrefix() != null)
            {
                try
                {
                    var var = env[context.varName().GetText()];
                    if(var.Value.INT == null)
                    {
                        WriteError("Wrong variable type, expected 'int'", context.varName());
                    }
                }
                catch
                {
                    WriteError($"Variable {context.varName().GetText()} doesn't exist in the current context", context.varName());
                }
            }
            if (context.assignPostfix() != null)
            {
                try
                {
                    var var = env[context.varName().GetText()];
                    if (var.Value.INT == null)
                    {
                        WriteError("Wrong variable type, expected 'int'", context.varName());
                    }
                    if(context.expression() != null)
                    {
                        CheckExpression(context.expression());
                    }
                    else
                    {
                        WriteError("Missing expression after assignment operator", context.assignPostfix());
                    }
                }
                catch
                {
                    WriteError($"Variable {context.varName().GetText()} doesn't exist in the current context", context.varName());
                }
            }

            return base.VisitAssignStatement(context);
        }

        public override object VisitVariableDeclaration([NotNull] BoaScriptParser.VariableDeclarationContext context)
        {
            var varName = context.varName().GetText();
            if (context.listType() == null)
            {
                if (context.expression() != null)
                {
                    CheckExpression(context.expression());
                    var expression = context.expression();
                    Symbol symbol;
                    if (context.expression().simpleExpression() != null)
                    {
                        if(context.expression().simpleExpression().returnStatement() != null)
                        {
                            var ctx = context.expression().simpleExpression().returnStatement();
                            if(ctx.floatReturn() != null)
                            {
                                symbol = new Symbol(varName, ts["float"], ctx);
                                AddVariableToScope(ctx, symbol);
                            }
                            else if (ctx.intReturn() != null)
                            {
                                symbol = new Symbol(varName, ts["int"], ctx);
                                AddVariableToScope(ctx, symbol);
                            }
                            else if (ctx.boolReturn() != null)
                            {
                                symbol = new Symbol(varName, ts["bool"], ctx);
                                AddVariableToScope(ctx, symbol);
                            }
                            else if (ctx.numReturn() != null)
                            {
                                symbol = new Symbol(varName, ts["num"], ctx);
                                AddVariableToScope(ctx, symbol);
                            }
                            else
                            {
                                symbol = new Symbol(varName, ts["undefined"], ctx);
                                AddVariableToScope(ctx, symbol);
                            }
                        }
                        else if(context.expression().simpleExpression().callingStatement() != null)
                        {
                            symbol = new Symbol(varName, ts["undefined"], context.expression().simpleExpression().callingStatement());
                            AddVariableToScope(context.expression().simpleExpression().callingStatement(), symbol);
                        }
                        else
                        {
                            CheckVarDecErrors(context);
                            DataTypes dt = new DataTypes();
                            if (dt.GetDataType(new SimpleExpression(context.expression().simpleExpression())) == null && context.expression().simpleExpression().NULL() == null)
                            {
                                return base.VisitVariableDeclaration(context);
                            }
                            var typeName = GetType(expression.simpleExpression());
                            symbol = new Symbol(varName, typeName, expression.simpleExpression());
                        }
                    }

                    else if(context.typeName() != null)
                    {
                        var typeName = GetType(context.typeName().GetText());
                        symbol = new Symbol(varName, typeName, expression, env);
                    }
                    else if(context.expression().arithmeticOp() != null)
                    {
                        var typeName = ts["float"];
                        symbol = new Symbol(varName, typeName, expression, env);
                    }
                    else
                    {
                        var typeName = ts["bool"];
                        symbol = new Symbol(varName, typeName, expression, env);
                    }

                    AddVariableToScope(context.varName(), symbol);
                }
            }
            else
            {
                if(context.listExpression() != null)
                {
                    if (context.listExpression().expression() != null)
                    {
                        var typeName = (context.listExpression().expression().simpleExpression() != null
                                                ? GetType(context.listExpression().expression().simpleExpression())
                                                : GetType(context.listType().typeName().GetText()));

                        if (typeName.Name != context.listType().typeName().GetText())
                        {
                            WriteError("Wrong variable type", context.listExpression().expression());
                        }
                        else
                        {
                            var symbol = new Symbol(varName, typeName);
                            symbol.Add(new Symbol("", typeName, context.listExpression().expression(), env));

                            if (context.listExpression().fExpression() != null)
                            {
                                foreach (BoaScriptParser.FExpressionContext fExpr in context.listExpression().fExpression())
                                {
                                    var tempTypeName = (fExpr.expression().simpleExpression() != null
                                                    ? GetType(fExpr.expression().simpleExpression())
                                                    : GetType(context.listType().typeName().GetText()));
                                    if (typeName.Name != tempTypeName.Name || tempTypeName.Name != context.listType().typeName().GetText())
                                    {
                                        WriteError("Wrong variable type", fExpr);
                                    }
                                    else
                                    {
                                        symbol.Add(new Symbol("", typeName, fExpr.expression(), env));
                                    }
                                }
                            }
                            AddVariableToScope(context.varName(), symbol);
                        }


                    }
                }
                else
                {
                    AddVariableToScope(context, new Symbol(varName, GetType(context.listType().typeName().GetText())));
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
                    if(context.typeName() != null)
                    {
                        MatchDataType(context);
                    }
                    if (context.expression().simpleExpression() != null)
                    {
                        DataTypes dt = new DataTypes();
                        if (dt.GetDataType(new SimpleExpression(context.expression().simpleExpression())) == null && context.expression().simpleExpression().NULL() == null)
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

            SimpleExpression leftSide = null;
            SimpleExpression rightSide = null;

            var result = cond.Evaluate(context, env);

            //if (context.simpleExpression() == null)
            //{
            //    leftSide = new SimpleExpression(context.expression()[0].simpleExpression());
            //    rightSide = new SimpleExpression(context.expression()[1].simpleExpression());


            //    if (context.expression()[0].simpleExpression().varName() != null)
            //    {
            //        try
            //        {
            //            leftSide = env[context.expression()[0].simpleExpression().varName().GetText()].Value;
            //        }
            //        catch
            //        {
            //            WriteError($"variable doesn't exist", context.expression()[0].simpleExpression().varName());
            //        }
            //    }
            //    if (context.expression()[1].simpleExpression().varName() != null)
            //    {
            //        try
            //        {
            //            rightSide = env[context.expression()[1].simpleExpression().varName().GetText()].Value;
            //        }
            //        catch
            //        {
            //            WriteError($"variable doesn't exist", context.expression()[1].simpleExpression().varName());
            //        }
            //    }
            //    if (dt.GetDataType(leftSide) != dt.GetDataType(rightSide))
            //    {
            //        WriteError($"wrong data types", context);
            //    }
            //}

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
                        value = Convert.ToInt32(val.GetValue());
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
                if(dt.GetDataType(new SimpleExpression(context.simpleExpression())) == null 
                    && context.simpleExpression().NULL() == null 
                    && context.simpleExpression().returnStatement() == null
                    && context.simpleExpression().callingStatement() == null)
                {
                    WriteError("Wrong data type", context.simpleExpression());
                }
            }
            else if(context.compOp() != null)
            {
                if(context.expression().Count() < 2)
                {
                    WriteError("Wrong amount of expressions", context);
                }
                if (!dt.ValidLogicalOp(context.compOp()))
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
                        if (context.expression()[0].simpleExpression().varName() != null)
                        {
                            if (dt.GetDataType(env[context.expression()[0].simpleExpression().varName().ID().GetText()].Value) != typeof(int))
                            {
                                WriteError("Wrong data type, expected 'int'", context.expression()[0]);
                            }
                        }
                        else
                        {
                            if (context.expression()[0].simpleExpression().INT() == null)
                            {
                                WriteError("Wrong data type, expected 'int'", context.expression()[0]);
                            }
                        }
                    }
                    if (context.expression()[1].simpleExpression() != null)
                    {
                        if (context.expression()[1].simpleExpression().varName() != null)
                        {
                            if (dt.GetDataType(env[context.expression()[1].simpleExpression().varName().ID().GetText()].Value) != typeof(int))
                            {
                                WriteError("Wrong data type, expected 'int'", context.expression()[1]);
                            }
                        }
                        else
                        {
                            if (context.expression()[1].simpleExpression().INT() == null)
                            {
                                WriteError("Wrong data type, expected 'int'", context.expression()[1]);
                            }
                        }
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

            var result = base.VisitBlock(context);

            var temp = env;

            env = env.Parent;

            env.AddEnv(temp.name, temp);


            return result;
        }

        public override object VisitIndexing([NotNull] BoaScriptParser.IndexingContext context)
        {
            try
            {
                var variable = env[context.varName().GetText()];

                if(variable.ListValue == null)
                {
                    WriteError($"Variable with name {context.varName().GetText()} is not a 'List'", context.varName());
                }
                else
                {
                    try
                    {
                        Condition cond = new Condition();
                        _ = variable[Convert.ToInt32(cond.EvaluateMath(context.expression(), env))];
                    }
                    catch
                    {
                        WriteError("Wrong expression used in indexing", context.expression());
                    }
                }

            }
            catch
            {
                WriteError($"Variable with name '{context.varName().GetText()}' doesn't exist", context.varName());
            }
            return base.VisitIndexing(context);
        }

        public override object VisitIfStatement([NotNull] BoaScriptParser.IfStatementContext context)
        {
            if(context.expression() != null)
            {
                CheckExpression(context.expression());
            }
            if(context.varName() != null)
            {
                var variable = GetVariableFromScope(context.varName(), context.varName().GetText());
                if(variable.Value.BOOLEAN == null)
                {
                    WriteError($"Wrong variable type, expected 'boolean'", context.varName());
                }
            }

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
            if (context.expression() != null)
            {
                CheckExpression(context.expression());
            }
            if (context.varName() != null)
            {
                var variable = GetVariableFromScope(context.varName(), context.varName().GetText());
                if (variable.Value.BOOLEAN == null)
                {
                    WriteError($"Wrong variable type, expected 'boolean'", context.varName());
                }
            }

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

        public override object VisitWhileStatement([NotNull] BoaScriptParser.WhileStatementContext context)
        {

            if (context.expression() != null)
            {
                CheckExpression(context.expression());
            }
            if (context.varName() != null)
            {
                var variable = GetVariableFromScope(context.varName(), context.varName().GetText());
                if (variable.Value.BOOLEAN == null)
                {
                    WriteError($"Wrong variable type, expected 'boolean'", context.varName());
                }
            }
            return base.VisitWhileStatement(context);
        }

        public override object VisitDowhileStatement([NotNull] BoaScriptParser.DowhileStatementContext context)
        {
            if (context.expression() != null)
            {
                CheckExpression(context.expression());
            }
            if (context.varName() != null)
            {
                var variable = GetVariableFromScope(context.varName(), context.varName().GetText());
                if (variable.Value.BOOLEAN == null)
                {
                    WriteError($"Wrong variable type, expected 'boolean'", context.varName());
                }
            }
            return base.VisitDowhileStatement(context);
        }

        public override object VisitForStatement([NotNull] BoaScriptParser.ForStatementContext context)
        {
            return base.VisitForStatement(context);
        }

        public override object VisitForeachStatement([NotNull] BoaScriptParser.ForeachStatementContext context)
        {
            if (!env.ContainsVariable(context.varName().GetText()))
            {
                WriteError($"list variable with name '{context.varName().GetText()}' doesn't exist", context.varName());
            }
            if (env.ContainsVariable(context.ID().GetText()))
            {
                WriteError($"variable with name '{context.ID().GetText()}' is already in scope", context.varName());
            }
            BSType varType = env[context.varName().GetText()].ListValue[0].Type;
            Symbol var = new Symbol(context.ID().GetText(), varType);
            var.Value = env[context.varName().GetText()].ListValue[0].Value;

            AddVariableToScope(context.varName(), var);

            return base.VisitForeachStatement(context);
        }

        public override object VisitLoopStatement([NotNull] BoaScriptParser.LoopStatementContext context)
        {
            if (Convert.ToInt32(context.INT().GetText()) < 1)
            {
                WriteError("Number cannot be less than 1", context);
            }
            return base.VisitLoopStatement(context);
        }

        public override object VisitFunctionStatement([NotNull] BoaScriptParser.FunctionStatementContext context)
        {
            if (!env.ContainsVariable(context.ID().GetText()))
            {

                var symbol = new Symbol(context.ID().GetText(), new TypeSystem().CreateType("function"), context);

                AddVariableToScope(context, symbol);

                env = new Env(context.ID().GetText(), env);

            }
            else
            {
                if (!(env[context.ID().GetText()].Type.Name == "function"))
                {

                    var symbol = new Symbol(context.ID().GetText(), new TypeSystem().CreateType("function"), context);

                    AddVariableToScope(context, symbol);

                    env = new Env(context.ID().GetText(), this.env);


                }
                else
                {
                    WriteError($"function with name '{context.ID().GetText()}' already exists", context);
                }
            }

            if(context.parameter() != null)
            {
                foreach(BoaScriptParser.ParameterContext ctx in context.parameter())
                {
                    var symbol = new Symbol(ctx.ID().GetText(), ts["null"]);
                    AddVariableToScope(ctx, symbol);
                }
            }
            if(context.parameterDefined() != null)
            {
                foreach(BoaScriptParser.ParameterDefinedContext ctx in context.parameterDefined())
                {
                    if(ctx.simpleExpression() != null)
                    {
                        var symbol = new Symbol(ctx.ID().GetText(), GetType(ctx.simpleExpression()));
                        AddVariableToScope(ctx, symbol);
                    }
                    else
                    {
                        WriteError("Invalid order of parameters, pre-defined parameters have to be last", ctx);
                    }
                }
            }


            return base.VisitFunctionStatement(context);
        }

        public override object VisitClassStatement([NotNull] BoaScriptParser.ClassStatementContext context)
        {
            if (!env.ContainsVariable(context.ID().GetText()))
            {

                var symbol = new Symbol(context.ID().GetText(), new TypeSystem().CreateType("class"), context);

                AddVariableToScope(context, symbol);

                env = new Env(context.ID().GetText(), this.env);

            }
            else
            {
                if (!(env[context.ID().GetText()].Type.Name == "class"))
                {
                    var symbol = new Symbol(context.ID().GetText(), new TypeSystem().CreateType("class"), context);

                    AddVariableToScope(context, symbol);

                    env = new Env(context.ID().GetText(), this.env);

                }
                else
                {
                    WriteError($"Class with name '{context.ID().GetText()}' already exists", context);
                }
            }

            return base.VisitClassStatement(context);
        }

        public override object VisitCallingStatement([NotNull] BoaScriptParser.CallingStatementContext context)
        {
            try
            {
                var variable = env[context.ID().GetText()];
                //env = env.GetEnv(context.ID().GetText());
                //foreach (BoaScriptParser.ParameterDefinedContext param in context.parameterDefined())
                //{
                //    AddVariableToScope(context, new Symbol(param.ID().GetText(), GetType(param.simpleExpression()), param.simpleExpression()));
                //}
                //env = env.Parent;
            }
            catch
            {
                WriteError($"Function/Class with name {context.ID().GetText()} doesn't exist", context);
            }
            return base.VisitCallingStatement(context);
        }

        public override object VisitClassInsideCall([NotNull] BoaScriptParser.ClassInsideCallContext context)
        {
            object result = null;
            try
            {
                _ = env[context.ID().GetText()];
                if (context.varName() != null)
                {
                    if (env.GetEnv(context.ID().GetText())[context.varName().GetText()] == null)
                    {
                        WriteError($"Class parameter exist with name {context.varName().GetText()}", context);
                    }
                }
                if (context.callingStatement() != null)
                {
                    if (env.GetEnv(context.ID().GetText())[context.callingStatement().ID().GetText()] == null)
                    {
                        WriteError($"Class method exist with name {context.callingStatement().ID().GetText()}", context);
                    }
                }
                env = env.GetEnv(context.ID().GetText());
                result = base.VisitClassInsideCall(context);
                env = env.Parent;


            }
            catch
            {
                WriteError($"Class doesn't exist with name {context.ID().GetText()}", context);
            }
            return result;
        }

        public override object VisitImportStatement([NotNull] BoaScriptParser.ImportStatementContext context)
        {
            string className = "";
            string filename = "";
            if(context.STRING() != null)
            {
                if (!context.STRING().GetText().EndsWith(".boa"))
                {
                    WriteError("Calling of classname/library by filename must end with '.boa' extension", context);
                }
                else
                {
                    filename = context.STRING().GetText();
                    className = context.STRING().GetText().Replace(".boa", "");
                }
            }
            if (context.ID() != null)
            {
                if (context.ID().GetText().EndsWith(".boa"))
                {
                    WriteError("Calling of classname/library by ID cannot end with '.boa' extension", context);
                }
                else
                {
                    filename = context.ID().GetText() + ".boa";
                    className = context.ID().GetText();
                }
            }

            string localPath = Path.Combine(path, filename);

            if (!File.Exists(localPath))
            {
                WriteError($"Library/File with name {context.STRING().GetText()} doesn't exist", context);
            }
            else
            {
                try
                {
                    var visitor = new BoaScriptVisitor(path);
                    visitor.Visit(ReadAst(localPath));

                    env.AddEnv(className, visitor.env);

                }
                catch
                {
                    WriteError($"Unable to read library/file {className} at '{localPath}'",context);
                }
            }

            return base.VisitImportStatement(context);
        }

        public override object VisitVarName([NotNull] BoaScriptParser.VarNameContext context)
        {
            if(!env.ContainsVariable(context.GetText()))
            {
                WriteError($"Variable with name '{context.GetText()}' doesn't exist", context);
            }

            return base.VisitVarName(context);
        }

        #region metodusok

        #region In/Out

        public override object VisitPrintStatement([NotNull] BoaScriptParser.PrintStatementContext context)
        {
            if (context.allData() != null)
            {
                if(context.allData().expression() != null)
                {
                    if(context.allData().expression().simpleExpression() != null)
                    {
                        if (context.allData().expression().simpleExpression().indexing() != null)
                        {
                            if (!env.ContainsVariable(context.allData().expression().simpleExpression().indexing().varName().GetText()))
                            {
                                WriteError($"list variable with name '{context.allData().expression().simpleExpression().indexing().varName().GetText()}' doesn't exist", context.allData().expression().simpleExpression().indexing().varName());
                            }
                        }
                    }
                }
            }
            return base.VisitPrintStatement(context);
        }

        public override object VisitReadStatement([NotNull] BoaScriptParser.ReadStatementContext context)
        {
            string filename = "";

            if(context.onlyString().varName() != null)
            {
                if (env.ContainsVariable(context.onlyString().varName().GetText()))
                {
                    filename = env[context.onlyString().varName().GetText()].GetValue();
                }
            }
            if(context.onlyString().STRING() != null)
            {
                filename = context.onlyString().STRING().GetText();
            }
            if (!File.Exists(filename))
            {
                WriteError($"File with name '{filename}' doesn't exist", context);
            }

            return base.VisitReadStatement(context);
        }

        #endregion

        #region Adatok

        public override object VisitParse([NotNull] BoaScriptParser.ParseContext context)
        {
            if(context.FLOAT_TYPE() != null)
            {
                if(context.allData() != null)
                {
                    try
                    {
                        _ = Convert.ToDouble(context.allData().GetText());
                    }
                    catch
                    {
                        WriteError("Data cannot be converted", context.allData());
                    }
                }
                if (context.varName() != null)
                {
                    try
                    {
                        if (env.ContainsVariable(context.varName().GetText()))
                        {
                            _ = Convert.ToDouble(env[context.varName().GetText()].GetValue());
                        }
                    }
                    catch
                    {
                        WriteError("Data cannot be converted", context.varName());
                    }
                }
            }
            if (context.INT_TYPE() != null)
            {
                if (context.allData() != null)
                {
                    try
                    {
                        _ = Convert.ToInt32(context.allData().GetText());
                    }
                    catch
                    {
                        WriteError("Data cannot be converted", context.allData());
                    }
                }
                if (context.varName() != null)
                {
                    try
                    {
                        if (env.ContainsVariable(context.varName().GetText()))
                        {
                            _ = Convert.ToInt32(env[context.varName().GetText()].GetValue());
                        }
                    }
                    catch
                    {
                        WriteError("Data cannot be converted", context.varName());
                    }
                }
            }
            if (context.BOOLEAN_TYPE() != null)
            {
                if (context.allData() != null)
                {
                    try
                    {
                        _ = Convert.ToBoolean(context.allData().GetText());
                    }
                    catch
                    {
                        WriteError("Data cannot be converted", context.allData());
                    }
                }
                if (context.varName() != null)
                {
                    try
                    {
                        if (env.ContainsVariable(context.varName().GetText()))
                        {
                            _ = Convert.ToBoolean(env[context.varName().GetText()].GetValue());
                        }
                    }
                    catch
                    {
                        WriteError("Data cannot be converted", context.varName());
                    }
                }
            }
            if (context.STRING_TYPE() != null)
            {
                if (context.allData() != null)
                {
                    try
                    {
                        _ = Convert.ToString(context.allData().GetText());
                    }
                    catch
                    {
                        WriteError("Data cannot be converted", context.allData());
                    }
                }
                if (context.varName() != null)
                {
                    try
                    {
                        if (env.ContainsVariable(context.varName().GetText()))
                        {
                            _ = Convert.ToString(env[context.varName().GetText()].GetValue());
                        }
                    }
                    catch
                    {
                        WriteError("Data cannot be converted", context.varName());
                    }
                }
            }

            return base.VisitParse(context);
        }

        #endregion

        #region String

        public override object VisitOnlyString([NotNull] BoaScriptParser.OnlyStringContext context)
        {
            if(context.varName() != null)
            {
                if (env.ContainsVariable(context.varName().GetText()))
                {
                    if (env[context.varName().GetText()].Type.Name != "string")
                    {
                        WriteError($"Variable with name '{context.varName().GetText()}' is not a string",context.varName());
                    }
                }
            }

            return base.VisitOnlyString(context);
        }

        #endregion

        #region Number

        public override object VisitPotentialNum([NotNull] BoaScriptParser.PotentialNumContext context)
        {
            if (context.varName() != null)
            {
                if (env.ContainsVariable(context.varName().GetText()))
                {
                    if (env[context.varName().GetText()].Type.Name != "int" && env[context.varName().GetText()].Type.Name != "float")
                    {
                        WriteError($"Variable with name '{context.varName().GetText()}' is not a 'number'", context.varName());
                    }
                }
            }
            return base.VisitPotentialNum(context);
        }

        public override object VisitPotentialInt([NotNull] BoaScriptParser.PotentialIntContext context)
        {
            if (context.varName() != null)
            {
                if (env.ContainsVariable(context.varName().GetText()))
                {
                    if (env[context.varName().GetText()].Type.Name != "int")
                    {
                        WriteError($"Variable with name '{context.varName().GetText()}' is not an 'int'", context.varName());
                    }
                }
            }
            return base.VisitPotentialInt(context);
        }

        public override object VisitPotentialFloat([NotNull] BoaScriptParser.PotentialFloatContext context)
        {
            if(context.varName() != null)
            {
                if (env.ContainsVariable(context.GetText()))
                {
                    if (env[context.GetText()].Type.Name != "float")
                    {
                        WriteError($"Variable with name '{context.GetText()}' is not a 'float'", context);
                    }
                }
            }
            return base.VisitPotentialFloat(context);
        }

        #endregion

        #region Listák

        public override object VisitOnlyList([NotNull] BoaScriptParser.OnlyListContext context)
        {
            if (env.ContainsVariable(context.GetText()))
            {
                if (env[context.GetText()].ListValue == null)
                {
                    WriteError($"Variable with name '{context.GetText()}' is not of type 'list'", context);
                }
            }
            return base.VisitOnlyList(context);
        }

        #endregion

        #endregion
    }
}
