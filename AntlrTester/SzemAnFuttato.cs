using Antlr4.Runtime.Tree;
using Antlr4.Runtime;
using System;
using System.Collections.Generic;
using System.IO;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace AntlrRunner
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

        public List<Error> Check(string code)
        {
            var ast = ReadAst(code);

            var visitor = new BoaScriptVisitor();

            visitor.Visit(ast);

            return visitor.errors;
        }

        public void Run(string code)
        {
            var ast = ReadAst(code);

            var visitor = new BoaScriptVisitor();

            visitor.Visit(ast);

            errors = visitor.errors;

            if (errors.Count == 0)
            {
                var executor = new BoaScriptVisitorExecutor(visitor.env);

                executor.Visit(ast);
            }
        }
    }
}
