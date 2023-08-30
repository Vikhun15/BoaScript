using Antlr4.Runtime.Misc;
using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace AntlrTester
{
    public class BoaScriptVisitorExecutor
    {
        //public Env env = new Env();

        //public BoaScriptVisitorExecutor(Env env)
        //{
        //    this.env = env;
        //}

        //public void PrintStatement(BoaScriptParser.PrintStatementContext context)
        //{

        //    if (context.allData() != null)
        //    {
        //        string txt = context.allData().GetText().Trim('"').Trim('\'');

        //        Console.WriteLine(txt);
        //    }
        //    if (context.varName() != null)
        //    {
        //        if (env.ContainsVariable(context.varName().GetText()))
        //        {
        //            Console.WriteLine(env[context.varName().GetText()].GetValue());
        //        }
        //    }
        //}
    }
}
