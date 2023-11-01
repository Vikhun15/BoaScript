using System;
using System.Collections.Generic;
using System.Diagnostics;
using System.IO;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using Antlr4.Runtime;
using Antlr4.Runtime.Tree;
using AntlrTester.Model;
using Nakov.TurtleGraphics;

namespace AntlrRunner
{
    internal class Program
    {
        static void Main(string[] args)
        {

            var ast = Model.ReadAst("file.boa");

            var visitor = new BoaScriptVisitor();

            visitor.Visit(ast);

            if (visitor.count == 0)
            {

                var executor = new BoaScriptVisitorExecutor(visitor.env);

                executor.Visit(ast);
            }

        }
    }
}
