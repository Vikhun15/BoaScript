using Antlr4.Runtime;
using AntlrRunner;
using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using static System.Windows.Forms.VisualStyles.VisualStyleElement.ProgressBar;

namespace AntlrTester.View
{
    public class View
    {

        public static string GetPosition(ParserRuleContext ctx)
        {
            return $"in line {ctx.Start.Line} from column {ctx.Start.Column} to column {ctx.Start.Column + ctx.GetText().Count()}";
        }

        public static int[] GetErrorPosition(ParserRuleContext ctx)
        {
            return new int[3] { ctx.Start.Line, ctx.Start.Column, (ctx.Start.Column + ctx.GetText().Count()) };
        }

        public static void WriteError(string errorText, ParserRuleContext context)
        {
            Console.ForegroundColor = ConsoleColor.Red;
            Console.WriteLine($"Error {GetPosition(context)}, " + errorText);
            Console.ForegroundColor = ConsoleColor.Gray;
        }
    }
}
