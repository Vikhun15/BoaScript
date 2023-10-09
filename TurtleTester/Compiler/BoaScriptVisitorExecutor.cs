using Antlr4.Runtime.Misc;
using System;
using System.Collections.Generic;
using System.Diagnostics;
using System.IO;
using System.Linq;
using System.Runtime.CompilerServices;
using System.Text;
using System.Threading;
using System.Threading.Tasks;
using System.Xml;
using AntlrRunner;
using System.Windows.Forms;
using System.Windows.Controls;
using Nakov.TurtleGraphics;
using System.Globalization;
using System.Drawing;
using System.Windows.Media;

namespace TurtleTester
{
    public class BoaScriptVisitorExecutor : BoaScriptBaseVisitor<object>
    {
        Env env;
        readonly TypeSystem ts = new TypeSystem();
        MainWindow window;
        Form TurtleWindow = null;
        CultureInfo culture = new CultureInfo("en-US");

        public BoaScriptVisitorExecutor(Env env, MainWindow window) 
        {
            this.env = env;
            this.window = window;
        }

        public override object VisitInBlock([NotNull] BoaScriptParser.InBlockContext context)
        {
            return base.VisitInBlock(context);
        }

        private BSType GetType(BoaScriptParser.SimpleExpressionContext context)
        {
            if(context.varName() != null)
            {
                return env[context.varName().GetText()].Type;
            }
            if(context.indexing() != null)
            {
                return env[context.indexing().GetText()].ListValue[0].Type;
            }
            if (context.returnStatement() != null)
            {
                return GetType(context.returnStatement());
            }
            if(context.callingStatement() != null)
            {
                return ts["any"];
            }
            if(context.BOOLEAN() != null)
            {
                return ts["bool"];
            }
            if (context.INT() != null)
            {
                return ts["int"];
            }
            if (context.FLOAT() != null)
            {
                return ts["float"];
            }
            if (context.NULL() != null)
            {
                return ts["null"];
            }
            if (context.STRING() != null)
            {
                return ts["string"];
            }
            if (context.CHAR() != null)
            {
                return ts["char"];
            }
            return ts["any"];
        }
        private BSType GetType(BoaScriptParser.ReturnStatementContext ctx, Symbol variable)
        {

            if (ctx.floatReturn() != null && variable.Type != ts["float"])
            {
                return ts["float"];
            }
            else if (ctx.intReturn() != null && variable.Type != ts["int"])
            {
                return ts["int"];
            }
            else if (ctx.stringReturn() != null && variable.Type != ts["string"])
            {
                return ts["string"];
            }
            else if (ctx.boolReturn() != null && variable.Type != ts["bool"])
            {
                return ts["bool"];
            }
            else if (ctx.anyReturn() != null && variable.Type != ts["undefined"])
            {
                return ts["undefined"];
            }
            else if (ctx.numReturn() != null && variable.Type != ts["num"])
            {
                return ts["num"];
            }
            else
            {
                return ts["null"];
            }
        }
        private BSType GetType(BoaScriptParser.ReturnStatementContext ctx)
        {

            if (ctx.floatReturn() != null)
            {
                return ts["float"];
            }
            else if (ctx.intReturn() != null)
            {
                return ts["int"];
            }
            else if (ctx.stringReturn() != null)
            {
                return ts["string"];
            }
            else if (ctx.boolReturn() != null)
            {
                return ts["bool"];
            }
            else if (ctx.anyReturn() != null)
            {
                return ts["undefined"];
            }
            else if (ctx.numReturn() != null)
            {
                return ts["num"];
            }
            else
            {
                return ts["null"];
            }
        }

        #region Vezérlési szerkezetek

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

        public override object VisitElseStatement([NotNull] BoaScriptParser.ElseStatementContext context)
        {
            return base.VisitInBlock(context.inBlock());
        }

        #endregion

        #region General

        public override object VisitVariableDeclaration([NotNull] BoaScriptParser.VariableDeclarationContext context)
        {
            if(context.expression() != null)
            {
                if(context.expression().simpleExpression() != null)
                {
                    if(context.expression().simpleExpression().returnStatement() != null)
                    {
                        env[context.varName().GetText()].Value.value = VisitReturnStatement(context.expression().simpleExpression().returnStatement());
                        return null;
                    }
                }
            }

            return base.VisitVariableDeclaration(context);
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
                else if(context.expression().simpleExpression() != null)
                {
                    if(context.expression().simpleExpression().returnStatement() != null)
                    {
                        env[context.varName().GetText()].Type = GetType(context.expression().simpleExpression().returnStatement(), env[context.varName().GetText()]);
                        env[context.varName().GetText()].Value.value = VisitReturnStatement(context.expression().simpleExpression().returnStatement());
                    }
                    else
                    {
                        env[context.varName().GetText()].Value = new SimpleExpression(context.expression().simpleExpression());
                        env[context.varName().GetText()].Type = GetType(context.expression().simpleExpression());
                    }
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
                        env[context.varName().GetText()].Value.value = Convert.ToDouble(env[context.varName().GetText()].Value.value, culture)
                                                                     + Convert.ToDouble(cond.EvaluateMath(context.expression(), env), culture);
                    }
                    if (context.assignPostfix().MINUSE() != null)
                    {
                        env[context.varName().GetText()].Value.value = Convert.ToDouble(env[context.varName().GetText()].Value.value, culture)
                                                                     - Convert.ToDouble(cond.EvaluateMath(context.expression(), env), culture);
                    }
                    if (context.assignPostfix().MULTE() != null)
                    {
                        env[context.varName().GetText()].Value.value = Convert.ToDouble(env[context.varName().GetText()].Value.value, culture)
                                                                     * Convert.ToDouble(cond.EvaluateMath(context.expression(), env), culture);
                    }
                    if (context.assignPostfix().DIVE() != null)
                    {
                        env[context.varName().GetText()].Value.value = Convert.ToDouble(env[context.varName().GetText()].Value.value, culture)
                                                                     / Convert.ToDouble(cond.EvaluateMath(context.expression(), env), culture);
                    }
                    if (context.assignPostfix().POWE() != null)
                    {
                        env[context.varName().GetText()].Value.value = Math.Pow(Convert.ToDouble(env[context.varName().GetText()].Value.value, culture),
                                                                                Convert.ToDouble(cond.EvaluateMath(context.expression(), env), culture));
                    }
                    if (context.assignPostfix().MODE() != null)
                    {
                        env[context.varName().GetText()].Value.value = Convert.ToDouble(env[context.varName().GetText()].Value.value, culture)
                                                                     % Convert.ToDouble(cond.EvaluateMath(context.expression(), env), culture);
                    }
                }
            }

            return null;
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

        public override object VisitFunctionStatement([NotNull] BoaScriptParser.FunctionStatementContext context)
        {
            return null;
        }

        public override object VisitReturnStatement([NotNull] BoaScriptParser.ReturnStatementContext context)
        { 
            return base.VisitReturnStatement(context);
        }

        public override object VisitSimpleExpression([NotNull] BoaScriptParser.SimpleExpressionContext context)
        {

            if(context.indexing() != null)
            {
                try
                {
                    return env[context.indexing().varName().GetText()][Convert.ToInt32(VisitExpression(context.indexing().expression()))];
                }
                catch
                {
                    return "Out of bounds of the array";
                }
            }
            if(context.returnStatement() != null)
            {
                return VisitReturnStatement(context.returnStatement());
            }
            if(context.callingStatement() != null)
            {
                return VisitCallingStatement(context.callingStatement());
            }
            if(context.varName() != null)
            {
                return env[context.varName().GetText()].GetValue();
            }

            return context.GetText();
        }

        public override object VisitExpression([NotNull] BoaScriptParser.ExpressionContext context)
        {

            Condition cond = new Condition();
            if (context.arithmeticOp() != null)
            {
                return cond.EvaluateMath(context, env);
            }
            if (context.logicalOp() != null)
            {
                return cond.Evaluate(context, env).ToString();
            }
            if (context.simpleExpression() != null)
            {
                return VisitSimpleExpression(context.simpleExpression()).ToString();
            }
            if(context.negation() != null)
            {
                return !Convert.ToBoolean(context.GetText());
            }
            return base.VisitExpression(context);
        }

        public override object VisitPotentialInt([NotNull] BoaScriptParser.PotentialIntContext context)
        {
            if(context.varName() != null)
            {
                return env[context.varName().GetText()].GetValue();
            }
            return context.GetText();
        }
        public override object VisitPotentialNum([NotNull] BoaScriptParser.PotentialNumContext context)
        {
            if(context.varName() != null)
            {
                return env[context.varName().GetText()].GetValue();
            }

            return context.GetText();
        }
        public override object VisitPotentialFloat([NotNull] BoaScriptParser.PotentialFloatContext context)
        {

            if(context.varName() != null)
            {
                return env[context.varName().GetText()].GetValue();
            }
            return context.GetText();
        }

        public override object VisitOnlyString([NotNull] BoaScriptParser.OnlyStringContext context)
        {
            if(context.varName() != null)
            {
                return env[context.varName().GetText()].Value.value;
            }
            else
            {
                return context.GetText();
            }
        }

        public List<string> EvaluateOnlyList([NotNull] BoaScriptParser.OnlyListContext context)
        {
            return env[context.varName().GetText()].ListValue.Select(x => x.Value.ToString()).ToList();
        }

        public override object VisitPotentialData([NotNull] BoaScriptParser.PotentialDataContext context)
        {
            if(context.expression() != null)
            {
                return VisitExpression(context.expression()).ToString();
            }
            else
            {
                return env[context.GetText()].GetValue();
            }
        }

        #endregion

        #region In/Out

        public override object VisitPrintStatement([NotNull] BoaScriptParser.PrintStatementContext context)
        {
            if (context.PRINTLINE() != null)
            {
                if (context.returnStatement() != null)
                {
                    window.Console.Text += (VisitReturnStatement(context.returnStatement()).ToString()) + "\n";
                }
                if (context.varName() != null)
                {
                    window.Console.Text += (env[context.varName().ID().GetText()].GetValue()) + "\n";
                }
                else if (context.allData() == null)
                {
                    window.Console.Text += ("\n");
                }
                else if (context.allData().expression() != null)
                {
                    window.Console.Text += (VisitExpression(context.allData().expression()).ToString()) + "\n";
                }
                else
                {
                    window.Console.Text += (context.allData().GetText().Trim('\'').Trim('"')) + "\n";
                }
            }
            if (context.PRINT() != null)
            {
                if (context.returnStatement() != null)
                {
                    window.Console.Text += (VisitReturnStatement(context.returnStatement()));
                }
                if (context.varName() != null)
                {
                    window.Console.Text += (env[context.varName().ID().GetText()].GetValue());
                }
                else if (context.allData() == null)
                {
                    window.Console.Text += ("");
                }
                else if (context.allData().expression() != null)
                {
                    window.Console.Text += (VisitExpression(context.allData().expression()).ToString());
                }
                else
                {
                    window.Console.Text += (context.allData().GetText().Trim('\'').Trim('"'));
                }
            }
            return base.VisitPrintStatement(context);
        }

        private object inputLine(string txt)
        {
            InputPage ipt = new InputPage(txt, window);
            ipt.ShowDialog();
            return ipt.ResponseText;
        }

        private object input(string txt)
        {
            InputPage ipt = new InputPage(txt, window);
            ipt.ShowDialog();
            return ipt.ResponseText;
        }

        public override object VisitInputStatement([NotNull] BoaScriptParser.InputStatementContext context)
        {
            object result = new object();
            string txt = "";

            if (context.onlyString() != null)
            {
                if (context.onlyString().varName() != null)
                {
                    txt = env[context.onlyString().varName().GetText()].Value.GetText();
                }
                if (context.onlyString().STRING() != null)
                {
                    txt = context.onlyString().STRING().GetText().Trim('"');
                }
            }

            if (context.INPUT() != null)
            {
                return input(txt);
            }
            else
            {
                return inputLine(txt);
            }

        }

        public override object VisitExistsStatement([NotNull] BoaScriptParser.ExistsStatementContext context)
        {
            return File.Exists(Path.Combine(Directory.GetCurrentDirectory(), VisitOnlyString(context.onlyString()).ToString()));
        }

        public override object VisitWriteStatement([NotNull] BoaScriptParser.WriteStatementContext context)
        {

            string encoding = "0";
            if(context.optionalString() != null)
            {
                encoding = VisitOptionalString(context.optionalString()).ToString();
            }

            using (StreamWriter sw = new StreamWriter(File.Open(Path.Combine(Directory.GetCurrentDirectory(), VisitOnlyString(context.onlyString()).ToString()), FileMode.CreateNew), Encoding.GetEncoding( encoding)))
            {
                List<string> nList = env[context.varName().GetText()].ListValue.Select(x => x.GetValue()).ToList();

                foreach(string  n in nList)
                {
                    sw.WriteLine(n);
                }
            }


            return null;
        }

        public override object VisitReadStatement([NotNull] BoaScriptParser.ReadStatementContext context)
        {
            string encoding = "0";

            if(context.optionalString() != null)
            {
                encoding = context.optionalString().GetText();
            }

            return File.ReadAllText(Path.Combine(Directory.GetCurrentDirectory(), VisitOnlyString(context.onlyString()).ToString()), Encoding.GetEncoding(encoding))
                        .Select(x => new Symbol("", ts["string"], x.ToString()));

        }

        #endregion

        #region Random

        public override object VisitRandomFloatMethod([NotNull] BoaScriptParser.RandomFloatMethodContext context)
        {
            Random rnd = new Random(Guid.NewGuid().GetHashCode());
            double num = rnd.NextDouble();

            return Math.Floor(num * 
                (Convert.ToDouble(context.potentialNum()[1].GetText(), culture) 
                - Convert.ToDouble(context.potentialNum()[0].GetText(), culture)) 
                + Convert.ToDouble(context.potentialNum()[0].GetText(), culture)
                );
        }

        public override object VisitRandomIntMethod([NotNull] BoaScriptParser.RandomIntMethodContext context)
        {
            Random rnd = new Random(Guid.NewGuid().GetHashCode());

            return rnd.Next(Convert.ToInt32(context.potentialInt()[0].GetText()), Convert.ToInt32(context.potentialInt()[1].GetText()));
        }

        public override object VisitRandomChoiceMethod([NotNull] BoaScriptParser.RandomChoiceMethodContext context)
        {
            Random rnd = new Random();

            List<string> nList = env[context.varName().GetText()].ListValue.Select(x => x.GetValue()).ToList();

            if(nList.Count == 0)
            {
                return "";
            }
            return nList[rnd.Next(0, nList.Count())];
        }

        public override object VisitRandomShuffleMethod([NotNull] BoaScriptParser.RandomShuffleMethodContext context)
        {
            Random rnd = new Random();

            List<Symbol> nList = env[context.varName().GetText()].ListValue;

            env[context.varName().GetText()].ListValue = nList.OrderBy(_ => rnd.Next()).ToList();

            return null;
        }

        #endregion

        #region String

        public override object VisitStringMethod([NotNull] BoaScriptParser.StringMethodContext context)
        {
            if(context.LENGTH() != null)
            {
                if(context.onlyString().varName() != null)
                {
                    return env[context.onlyString().varName().GetText()].Value.value.ToString().Length;
                }
                else
                {
                    return context.onlyString().STRING().GetText().Length;
                }
            }
            if (context.UPPER() != null)
            {
                if (context.onlyString().varName() != null)
                {
                    return env[context.onlyString().varName().GetText()].Value.value.ToString().ToUpper();
                }
                else
                {
                    return context.onlyString().STRING().GetText().ToUpper();
                }
            }
            else
            {
                if (context.onlyString().varName() != null)
                {
                    return env[context.onlyString().varName().GetText()].Value.value.ToString().ToLower();
                }
                else
                {
                    return context.onlyString().STRING().GetText().ToLower();
                }
            }
        }

        public override object VisitSplitStatement([NotNull] BoaScriptParser.SplitStatementContext context)
        {
            string txt = VisitOnlyString(context.onlyString()).ToString();

            return txt.Split(Convert.ToChar(context.CHAR().GetText()));
        }

        public override object VisitReplaceStatement([NotNull] BoaScriptParser.ReplaceStatementContext context)
        {
            string txt = VisitOnlyString(context.onlyString()).ToString();

            return txt.Replace(context.STRING()[0].GetText(), context.STRING()[1].GetText());
        }

        public override object VisitContainsStatement([NotNull] BoaScriptParser.ContainsStatementContext context)
        {
            string txt = VisitOnlyString(context.onlyString()).ToString();

            return txt.Contains(context.STRING().GetText());
        }

        public override object VisitIndexOfStatement([NotNull] BoaScriptParser.IndexOfStatementContext context)
        {
            string txt = VisitOnlyString(context.onlyString()).ToString();

            return txt.IndexOf(context.CHAR().GetText());
        }

        public override object VisitConcatStatement([NotNull] BoaScriptParser.ConcatStatementContext context)
        {
            string txt = "";

            foreach(var t in context.onlyString())
            {
                txt += t.ToString();
            }


            return txt;
        }

        #endregion

        #region List


        public override object VisitLengthMethod([NotNull] BoaScriptParser.LengthMethodContext context)
        {

            if (env[context.onlyList().GetText()].ListValue.Count > 0)
            {
                return env[context.onlyList().GetText()].ListValue.Count;
            }
            else
            {
                return env[context.onlyList().GetText()].GetValue().Length;
            }
        }

        public override object VisitListMethod([NotNull] BoaScriptParser.ListMethodContext context)
        {

            if(context.CLEAR() != null)
            {
                env[context.onlyList().GetText()].ListValue.Clear();
            }
            else
            {
                if (env[context.onlyList().GetText()].ListValue[0].Type == ts["int"])
                {
                    env[context.onlyList().GetText()].ListValue.Sort(
                        (x1, x2) => Convert.ToInt32(x1.GetValue()).CompareTo(Convert.ToInt32(x2.GetValue()))
                    );
                }
                else if (env[context.onlyList().GetText()].ListValue[0].Type == ts["float"])
                {
                    env[context.onlyList().GetText()].ListValue.Sort(
                        (x1, x2) => Convert.ToDouble(x1.GetValue()).CompareTo(Convert.ToDouble(x2.GetValue(), culture))
                    );
                }
                else if (env[context.onlyList().GetText()].ListValue[0].Type == ts["bool"])
                {
                    env[context.onlyList().GetText()].ListValue.Sort(
                        (x1, x2) => Convert.ToBoolean(x1.GetValue()).CompareTo(Convert.ToBoolean(x2.GetValue()))
                    );
                }
                else if (env[context.onlyList().GetText()].ListValue[0].Type == ts["bool"])
                {
                    env[context.onlyList().GetText()].ListValue.Sort(
                        (x1, x2) => Convert.ToBoolean(x1.GetValue()).CompareTo(Convert.ToBoolean(x2.GetValue()))
                    );
                }
                else
                {
                    env[context.onlyList().GetText()].ListValue.Sort(
                        (x1, x2) => Convert.ToString(x1.GetValue()).CompareTo(Convert.ToString(x2.GetValue()))
                    );
                }
            }

            return null;
        }

        public override object VisitNumListMethod([NotNull] BoaScriptParser.NumListMethodContext context)
        {

            if(context.MAX() != null)
            {
                return env[context.onlyList().GetText()].ListValue.Max(x => Convert.ToDouble(x.GetValue(), culture));
            }
            else
            {
                return env[context.onlyList().GetText()].ListValue.Min(x => Convert.ToDouble(x.GetValue(), culture));
            }
        }

        public override object VisitAddMethod([NotNull] BoaScriptParser.AddMethodContext context)
        {
            env[context.onlyList().GetText()].ListValue.Add(
                new Symbol("", env[context.onlyList().GetText()].ListValue[0].Type, context.potentialData().expression(), env)
                );

            return null;
        }

        public override object VisitContainsMethod([NotNull] BoaScriptParser.ContainsMethodContext context)
        {
            return env[context.onlyList().GetText()].ListValue.Select(x => x.GetValue()).Contains(VisitPotentialData(context.potentialData()).ToString());
        }

        public override object VisitFindMethod([NotNull] BoaScriptParser.FindMethodContext context)
        {
            if(env[context.onlyList().GetText()].ListValue.Select(x => x.GetValue()).Contains(VisitPotentialData(context.potentialData()).ToString()))
            {
                return env[context.onlyList().GetText()].ListValue.Select(x => x.GetValue()).ToList().IndexOf(VisitPotentialData(context.potentialData()).ToString());
            }
            else
            {
                return $"The list does not contain '{VisitPotentialData(context.potentialData())}'";
            }
        }

        public override object VisitRemoveMethod([NotNull] BoaScriptParser.RemoveMethodContext context)
        {
            List<Symbol> nList = new List<Symbol>();

            if (env[context.onlyList().GetText()].ListValue.Select(x => x.GetValue()).Contains(VisitPotentialData(context.potentialData()).ToString()))
            {
                nList = env[context.onlyList().GetText()].ListValue.Where(x => x.GetValue() != VisitPotentialData(context.potentialData()).ToString()).ToList();
                env[context.onlyList().GetText()].ListValue = nList;
            }

            return null;
        }

        public override object VisitRemoveAtMethod([NotNull] BoaScriptParser.RemoveAtMethodContext context)
        {

            if (env[context.onlyList().GetText()].ListValue.Count > 0)
            {
                env[context.onlyList().GetText()].ListValue.RemoveAt(Convert.ToInt32(VisitPotentialInt(context.potentialInt())));
            }
            return null;
        }

        #endregion

        #region Nums

        public override object VisitNumberMethod([NotNull] BoaScriptParser.NumberMethodContext context)
        {
            double num = Convert.ToDouble(VisitPotentialNum(context.potentialNum()), culture);

            if (context.ABS() != null)
            {
                return Math.Abs(num);
            }
            else if (context.POWM() != null)
            {
                if(context.potentialInt() != null)
                {
                    return Math.Pow(num, Convert.ToInt32(VisitPotentialInt(context.potentialInt())));
                }
                return Math.Pow(num, 2);
            }
            else if (context.SQRT() != null)
            {
                return Math.Sqrt(num);
            }
            else
            {
                if (context.potentialInt() != null)
                {
                    return Math.Round(num, Convert.ToInt32(VisitPotentialInt(context.potentialInt())));
                }
                return Math.Round(num);
            }
        }

        public override object VisitMinmaxMethod([NotNull] BoaScriptParser.MinmaxMethodContext context)
        {
            double left = Convert.ToDouble(context.potentialNum()[0].GetText(), culture);
            double right = Convert.ToDouble(context.potentialNum()[0].GetText(), culture);

            if (context.MIN() != null)
            {
                if(left < right)
                {
                    return left;
                }
                if (left > right)
                {
                    return right;
                }
                else
                {
                    return left;
                }
            }
            else
            {
                if (left < right)
                {
                    return right;
                }
                if (left > right)
                {
                    return left;
                }
                else
                {
                    return left;
                }
            }
        }

        public override object VisitPiMethod([NotNull] BoaScriptParser.PiMethodContext context)
        {
            return Math.PI;
        }

        #endregion

        #region Time

        public override object VisitNowTimeMethod([NotNull] BoaScriptParser.NowTimeMethodContext context)
        {
            DateTime time = DateTime.Now;

            return time.ToString();
        }

        public override object VisitSleepMethod([NotNull] BoaScriptParser.SleepMethodContext context)
        {
            Thread.Sleep(Convert.ToInt32(VisitPotentialInt(context.potentialInt())));

            return null;
        }

        #endregion

        #region Turtle

        public override object VisitXMovement([NotNull] BoaScriptParser.XMovementContext context)
        {
            if(TurtleWindow == null)
            {
                TurtleWindow = new Form();
                TurtleWindow.Size = new System.Drawing.Size(800, 800);

                TurtleWindow.Show();

                Turtle.Init(TurtleWindow);
            }
            if (context.FORWARD() != null)
            {
                Turtle.Forward(Convert.ToInt32(VisitPotentialInt(context.potentialInt())));
            }
            if (context.BACKWARD() != null)
            {
                Turtle.Backward(Convert.ToInt32(VisitPotentialInt(context.potentialInt())));
            }

            return null;
        }

        public override object VisitYMovement([NotNull] BoaScriptParser.YMovementContext context)
        {
            if (TurtleWindow == null)
            {
                TurtleWindow = new Form();
                TurtleWindow.Size = new System.Drawing.Size(800, 800);

                TurtleWindow.Show();

                Turtle.Init(TurtleWindow);
            }

            if (context.LEFT() != null)
            {
                Turtle.Rotate((float)-Convert.ToDouble(VisitPotentialFloat(context.potentialFloat()), culture));
            }
            if (context.RIGHT() != null)
            {
                Turtle.Rotate((float)Convert.ToDouble(VisitPotentialFloat(context.potentialFloat()), culture));
            }

            return null;
        }

        public override object VisitPenMethods([NotNull] BoaScriptParser.PenMethodsContext context)
        {
            if (TurtleWindow == null)
            {
                TurtleWindow = new Form();
                TurtleWindow.Size = new System.Drawing.Size(800, 800);

                TurtleWindow.Show();

                Turtle.Init(TurtleWindow);
            }

            if (context.PENUP() != null)
            {
                Turtle.PenUp();
            }
            if (context.PENDOWN() != null)
            {
                Turtle.PenDown();
            }

            return null;
        }

        public override object VisitPenSizeMethod([NotNull] BoaScriptParser.PenSizeMethodContext context)
        {
            if (TurtleWindow == null)
            {
                TurtleWindow = new Form();
                TurtleWindow.Size = new System.Drawing.Size(800, 800);

                TurtleWindow.Show();

                Turtle.Init(TurtleWindow);
            }

            Turtle.PenSize = Convert.ToInt32(VisitPotentialInt(context.potentialInt()));

            return null;
        }

        public override object VisitPenColorMethod([NotNull] BoaScriptParser.PenColorMethodContext context)
        {
            if (TurtleWindow == null)
            {
                TurtleWindow = new Form();
                TurtleWindow.Size = new System.Drawing.Size(800, 800);

                TurtleWindow.Show();

                Turtle.Init(TurtleWindow);
            }

            string color = VisitOnlyString(context.onlyString()).ToString();

            if (color[0] == '#')
            {

                Turtle.PenColor = System.Drawing.ColorTranslator.FromHtml(color);
            }
            else if (color.Contains("rgb"))
            {
                string[] colors = color.Replace("rgb(", "").Replace(")", "").Split(", ");
                Turtle.PenColor = System.Drawing.Color.FromArgb(Convert.ToInt32(colors[0]), Convert.ToInt32(colors[1]), Convert.ToInt32(colors[2]));
            }
            else
            {
                try
                {
                    Turtle.PenColor = System.Drawing.Color.FromName(color);
                }
                catch
                {
                    //
                }
            }
            return null;
        }

        public override object VisitVisibilityMethod([NotNull] BoaScriptParser.VisibilityMethodContext context)
        {
            if (TurtleWindow == null)
            {
                TurtleWindow = new Form();
                TurtleWindow.Size = new System.Drawing.Size(800, 800);

                TurtleWindow.Show();

                Turtle.Init(TurtleWindow);
            }

            if(context.HIDE() != null)
            {
                Turtle.ShowTurtle = false;
            }
            if (context.SHOW() != null)
            {
                Turtle.ShowTurtle = true;
            }

            return null;
        }

        #endregion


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
            //foreach (BoaScriptParser.ParameterDefinedContext param in context.parameterDefined())
            //{
            //    env[param.ID().GetText()] = new Symbol(param.ID().GetText(), )
            //}
            base.VisitBlock(block);
            var result = base.VisitCallingStatement(context);
            env = env.Parent;
            return result;
        }

        //Warningok
    }
}
