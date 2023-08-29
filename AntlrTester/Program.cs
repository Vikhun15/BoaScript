using System;
using System.Collections.Generic;
using System.IO;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using Antlr4.Runtime;
using Antlr4.Runtime.Tree;

namespace AntlrTester
{
    internal class Program
    {
        public static IParseTree ReadAst(string fileName)
        {
            var code = File.ReadAllText(Path.Combine(Environment.CurrentDirectory, fileName));
            var inputStream = new AntlrInputStream(code);
            var lexer = new BoaScriptLexer(inputStream);
            var tokenStream = new CommonTokenStream(lexer); 
            var parser = new BoaScriptParser(tokenStream);
            var context = parser.program();
            return context;
        }

        static void Main(string[] args)
        {
            var ast = ReadAst("file.boa");

            var visitor = new BoaScriptVisitor();

            //Console.ForegroundColor = ConsoleColor.Red;

            visitor.Visit(ast);

            //Console.ForegroundColor = ConsoleColor.Gray;
            //Console.WriteLine("done");
        }
    }
}
