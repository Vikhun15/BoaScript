using Antlr4.Runtime.Tree;
using Antlr4.Runtime;
using System;
using System.Collections.Generic;
using System.IO;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using AntlrTester.Model;

namespace AntlrRunner
{
    public class SzemAnFuttato
    {

        public List<Error> errors = new List<Error>();

        public List<Error> Check(string code)
        {
            var ast = Model.ReadAst(code);

            var visitor = new BoaScriptVisitor();

            visitor.Visit(ast);

            return visitor.errors;
        }

        public void Run(string code)
        {
            var ast = Model.ReadAst(code);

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
