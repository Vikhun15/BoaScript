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

        public static IParseTree ReadAst(string fileName)
        {
            var code = File.ReadAllText("../../../../AntlrTester/bin/Debug/" + fileName);
            var inputStream = new AntlrInputStream(code);
            var lexer = new BoaScriptLexer(inputStream);
            var tokenStream = new CommonTokenStream(lexer);
            var parser = new BoaScriptParser(tokenStream);
            var context = parser.program();
            return context;
        }

        public void Run()
        {
            var ast = ReadAst("file.boa");

            var visitor = new BoaScriptVisitor();

            visitor.Visit(ast);


            errors = visitor.errors;
            //var env = visitor.env.ParentEnv();
            //Console.WriteLine(env.ToString());

            if (visitor.count == 0)
            {

                var executor = new BoaScriptVisitorExecutor(visitor.env);

                executor.Visit(ast);
            }

            //env = visitor.env.ParentEnv();
            //Console.WriteLine(env.ToString());

        }
    }
}
