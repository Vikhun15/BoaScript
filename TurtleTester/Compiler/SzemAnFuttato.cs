using Antlr4.Runtime.Tree;
using Antlr4.Runtime;
using System;
using System.Collections.Generic;
using System.IO;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using AntlrRunner;
using System.Windows.Controls;

namespace TurtleTester
{
    public class SzemAnFuttato
    {

        public List<Error> errors = new List<Error>();

        public static IParseTree ReadAst(string code)
        {;
            var inputStream = new AntlrInputStream(code);
            var lexer = new BoaScriptLexer(inputStream);
            var tokenStream = new CommonTokenStream(lexer);
            var parser = new BoaScriptParser(tokenStream);
            var context = parser.program();
            return context;
        }

        public List<Error> Check(string code, string path)
        {
            var ast = ReadAst(code);

            var visitor = new BoaScriptVisitor(path);

            visitor.Visit(ast);

            return visitor.errors;
        }

        public void Run(string code, MainWindow window, string path)
        {
            var ast = ReadAst(code);

            var visitor = new BoaScriptVisitor(path);

            visitor.Visit(ast);

            errors = visitor.errors;

            if (errors.Count == 0)
            {
                var executor = new BoaScriptVisitorExecutor(visitor.env.ParentEnv(), window);

                executor.Visit(ast);
            }
        }
    }
}
