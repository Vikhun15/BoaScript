// Generated from c:/Users/okvik/Documents/Programozás projektek/C#/TDK/2023/BoaScript/AntlrTester/BoaScript.g4 by ANTLR 4.13.1
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link BoaScriptParser}.
 */
public interface BoaScriptListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(BoaScriptParser.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(BoaScriptParser.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#statementList}.
	 * @param ctx the parse tree
	 */
	void enterStatementList(BoaScriptParser.StatementListContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#statementList}.
	 * @param ctx the parse tree
	 */
	void exitStatementList(BoaScriptParser.StatementListContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterStatement(BoaScriptParser.StatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitStatement(BoaScriptParser.StatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#statementLine}.
	 * @param ctx the parse tree
	 */
	void enterStatementLine(BoaScriptParser.StatementLineContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#statementLine}.
	 * @param ctx the parse tree
	 */
	void exitStatementLine(BoaScriptParser.StatementLineContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#everyStatement}.
	 * @param ctx the parse tree
	 */
	void enterEveryStatement(BoaScriptParser.EveryStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#everyStatement}.
	 * @param ctx the parse tree
	 */
	void exitEveryStatement(BoaScriptParser.EveryStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#emptyStatement}.
	 * @param ctx the parse tree
	 */
	void enterEmptyStatement(BoaScriptParser.EmptyStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#emptyStatement}.
	 * @param ctx the parse tree
	 */
	void exitEmptyStatement(BoaScriptParser.EmptyStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#methodStatement}.
	 * @param ctx the parse tree
	 */
	void enterMethodStatement(BoaScriptParser.MethodStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#methodStatement}.
	 * @param ctx the parse tree
	 */
	void exitMethodStatement(BoaScriptParser.MethodStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#arithmeticOp}.
	 * @param ctx the parse tree
	 */
	void enterArithmeticOp(BoaScriptParser.ArithmeticOpContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#arithmeticOp}.
	 * @param ctx the parse tree
	 */
	void exitArithmeticOp(BoaScriptParser.ArithmeticOpContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#assignPrefix}.
	 * @param ctx the parse tree
	 */
	void enterAssignPrefix(BoaScriptParser.AssignPrefixContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#assignPrefix}.
	 * @param ctx the parse tree
	 */
	void exitAssignPrefix(BoaScriptParser.AssignPrefixContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#assignPostfix}.
	 * @param ctx the parse tree
	 */
	void enterAssignPostfix(BoaScriptParser.AssignPostfixContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#assignPostfix}.
	 * @param ctx the parse tree
	 */
	void exitAssignPostfix(BoaScriptParser.AssignPostfixContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#operator}.
	 * @param ctx the parse tree
	 */
	void enterOperator(BoaScriptParser.OperatorContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#operator}.
	 * @param ctx the parse tree
	 */
	void exitOperator(BoaScriptParser.OperatorContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#compOp}.
	 * @param ctx the parse tree
	 */
	void enterCompOp(BoaScriptParser.CompOpContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#compOp}.
	 * @param ctx the parse tree
	 */
	void exitCompOp(BoaScriptParser.CompOpContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#logicalOp}.
	 * @param ctx the parse tree
	 */
	void enterLogicalOp(BoaScriptParser.LogicalOpContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#logicalOp}.
	 * @param ctx the parse tree
	 */
	void exitLogicalOp(BoaScriptParser.LogicalOpContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#negation}.
	 * @param ctx the parse tree
	 */
	void enterNegation(BoaScriptParser.NegationContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#negation}.
	 * @param ctx the parse tree
	 */
	void exitNegation(BoaScriptParser.NegationContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExpression(BoaScriptParser.ExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExpression(BoaScriptParser.ExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#brExpression}.
	 * @param ctx the parse tree
	 */
	void enterBrExpression(BoaScriptParser.BrExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#brExpression}.
	 * @param ctx the parse tree
	 */
	void exitBrExpression(BoaScriptParser.BrExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#simpleExpression}.
	 * @param ctx the parse tree
	 */
	void enterSimpleExpression(BoaScriptParser.SimpleExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#simpleExpression}.
	 * @param ctx the parse tree
	 */
	void exitSimpleExpression(BoaScriptParser.SimpleExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#typeName}.
	 * @param ctx the parse tree
	 */
	void enterTypeName(BoaScriptParser.TypeNameContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#typeName}.
	 * @param ctx the parse tree
	 */
	void exitTypeName(BoaScriptParser.TypeNameContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#varName}.
	 * @param ctx the parse tree
	 */
	void enterVarName(BoaScriptParser.VarNameContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#varName}.
	 * @param ctx the parse tree
	 */
	void exitVarName(BoaScriptParser.VarNameContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#allData}.
	 * @param ctx the parse tree
	 */
	void enterAllData(BoaScriptParser.AllDataContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#allData}.
	 * @param ctx the parse tree
	 */
	void exitAllData(BoaScriptParser.AllDataContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#variableDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterVariableDeclaration(BoaScriptParser.VariableDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#variableDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitVariableDeclaration(BoaScriptParser.VariableDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#assignStatement}.
	 * @param ctx the parse tree
	 */
	void enterAssignStatement(BoaScriptParser.AssignStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#assignStatement}.
	 * @param ctx the parse tree
	 */
	void exitAssignStatement(BoaScriptParser.AssignStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#listType}.
	 * @param ctx the parse tree
	 */
	void enterListType(BoaScriptParser.ListTypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#listType}.
	 * @param ctx the parse tree
	 */
	void exitListType(BoaScriptParser.ListTypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#listExpression}.
	 * @param ctx the parse tree
	 */
	void enterListExpression(BoaScriptParser.ListExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#listExpression}.
	 * @param ctx the parse tree
	 */
	void exitListExpression(BoaScriptParser.ListExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#fExpression}.
	 * @param ctx the parse tree
	 */
	void enterFExpression(BoaScriptParser.FExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#fExpression}.
	 * @param ctx the parse tree
	 */
	void exitFExpression(BoaScriptParser.FExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#indexing}.
	 * @param ctx the parse tree
	 */
	void enterIndexing(BoaScriptParser.IndexingContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#indexing}.
	 * @param ctx the parse tree
	 */
	void exitIndexing(BoaScriptParser.IndexingContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#blockReturn}.
	 * @param ctx the parse tree
	 */
	void enterBlockReturn(BoaScriptParser.BlockReturnContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#blockReturn}.
	 * @param ctx the parse tree
	 */
	void exitBlockReturn(BoaScriptParser.BlockReturnContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#block}.
	 * @param ctx the parse tree
	 */
	void enterBlock(BoaScriptParser.BlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#block}.
	 * @param ctx the parse tree
	 */
	void exitBlock(BoaScriptParser.BlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#inBlock}.
	 * @param ctx the parse tree
	 */
	void enterInBlock(BoaScriptParser.InBlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#inBlock}.
	 * @param ctx the parse tree
	 */
	void exitInBlock(BoaScriptParser.InBlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#forStatement}.
	 * @param ctx the parse tree
	 */
	void enterForStatement(BoaScriptParser.ForStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#forStatement}.
	 * @param ctx the parse tree
	 */
	void exitForStatement(BoaScriptParser.ForStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#loopStatement}.
	 * @param ctx the parse tree
	 */
	void enterLoopStatement(BoaScriptParser.LoopStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#loopStatement}.
	 * @param ctx the parse tree
	 */
	void exitLoopStatement(BoaScriptParser.LoopStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#foreachStatement}.
	 * @param ctx the parse tree
	 */
	void enterForeachStatement(BoaScriptParser.ForeachStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#foreachStatement}.
	 * @param ctx the parse tree
	 */
	void exitForeachStatement(BoaScriptParser.ForeachStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#whileStatement}.
	 * @param ctx the parse tree
	 */
	void enterWhileStatement(BoaScriptParser.WhileStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#whileStatement}.
	 * @param ctx the parse tree
	 */
	void exitWhileStatement(BoaScriptParser.WhileStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#dowhileStatement}.
	 * @param ctx the parse tree
	 */
	void enterDowhileStatement(BoaScriptParser.DowhileStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#dowhileStatement}.
	 * @param ctx the parse tree
	 */
	void exitDowhileStatement(BoaScriptParser.DowhileStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#ifStatement}.
	 * @param ctx the parse tree
	 */
	void enterIfStatement(BoaScriptParser.IfStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#ifStatement}.
	 * @param ctx the parse tree
	 */
	void exitIfStatement(BoaScriptParser.IfStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#elseifStatement}.
	 * @param ctx the parse tree
	 */
	void enterElseifStatement(BoaScriptParser.ElseifStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#elseifStatement}.
	 * @param ctx the parse tree
	 */
	void exitElseifStatement(BoaScriptParser.ElseifStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#elseStatement}.
	 * @param ctx the parse tree
	 */
	void enterElseStatement(BoaScriptParser.ElseStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#elseStatement}.
	 * @param ctx the parse tree
	 */
	void exitElseStatement(BoaScriptParser.ElseStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#importStatement}.
	 * @param ctx the parse tree
	 */
	void enterImportStatement(BoaScriptParser.ImportStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#importStatement}.
	 * @param ctx the parse tree
	 */
	void exitImportStatement(BoaScriptParser.ImportStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#parameterDefined}.
	 * @param ctx the parse tree
	 */
	void enterParameterDefined(BoaScriptParser.ParameterDefinedContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#parameterDefined}.
	 * @param ctx the parse tree
	 */
	void exitParameterDefined(BoaScriptParser.ParameterDefinedContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#parameter}.
	 * @param ctx the parse tree
	 */
	void enterParameter(BoaScriptParser.ParameterContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#parameter}.
	 * @param ctx the parse tree
	 */
	void exitParameter(BoaScriptParser.ParameterContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#functionStatement}.
	 * @param ctx the parse tree
	 */
	void enterFunctionStatement(BoaScriptParser.FunctionStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#functionStatement}.
	 * @param ctx the parse tree
	 */
	void exitFunctionStatement(BoaScriptParser.FunctionStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#classStatement}.
	 * @param ctx the parse tree
	 */
	void enterClassStatement(BoaScriptParser.ClassStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#classStatement}.
	 * @param ctx the parse tree
	 */
	void exitClassStatement(BoaScriptParser.ClassStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#classInsideCall}.
	 * @param ctx the parse tree
	 */
	void enterClassInsideCall(BoaScriptParser.ClassInsideCallContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#classInsideCall}.
	 * @param ctx the parse tree
	 */
	void exitClassInsideCall(BoaScriptParser.ClassInsideCallContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#callingStatement}.
	 * @param ctx the parse tree
	 */
	void enterCallingStatement(BoaScriptParser.CallingStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#callingStatement}.
	 * @param ctx the parse tree
	 */
	void exitCallingStatement(BoaScriptParser.CallingStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#stringReturn}.
	 * @param ctx the parse tree
	 */
	void enterStringReturn(BoaScriptParser.StringReturnContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#stringReturn}.
	 * @param ctx the parse tree
	 */
	void exitStringReturn(BoaScriptParser.StringReturnContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#intReturn}.
	 * @param ctx the parse tree
	 */
	void enterIntReturn(BoaScriptParser.IntReturnContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#intReturn}.
	 * @param ctx the parse tree
	 */
	void exitIntReturn(BoaScriptParser.IntReturnContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#floatReturn}.
	 * @param ctx the parse tree
	 */
	void enterFloatReturn(BoaScriptParser.FloatReturnContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#floatReturn}.
	 * @param ctx the parse tree
	 */
	void exitFloatReturn(BoaScriptParser.FloatReturnContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#numReturn}.
	 * @param ctx the parse tree
	 */
	void enterNumReturn(BoaScriptParser.NumReturnContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#numReturn}.
	 * @param ctx the parse tree
	 */
	void exitNumReturn(BoaScriptParser.NumReturnContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#boolReturn}.
	 * @param ctx the parse tree
	 */
	void enterBoolReturn(BoaScriptParser.BoolReturnContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#boolReturn}.
	 * @param ctx the parse tree
	 */
	void exitBoolReturn(BoaScriptParser.BoolReturnContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#anyReturn}.
	 * @param ctx the parse tree
	 */
	void enterAnyReturn(BoaScriptParser.AnyReturnContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#anyReturn}.
	 * @param ctx the parse tree
	 */
	void exitAnyReturn(BoaScriptParser.AnyReturnContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#voidReturn}.
	 * @param ctx the parse tree
	 */
	void enterVoidReturn(BoaScriptParser.VoidReturnContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#voidReturn}.
	 * @param ctx the parse tree
	 */
	void exitVoidReturn(BoaScriptParser.VoidReturnContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#stringListReturn}.
	 * @param ctx the parse tree
	 */
	void enterStringListReturn(BoaScriptParser.StringListReturnContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#stringListReturn}.
	 * @param ctx the parse tree
	 */
	void exitStringListReturn(BoaScriptParser.StringListReturnContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#returnStatement}.
	 * @param ctx the parse tree
	 */
	void enterReturnStatement(BoaScriptParser.ReturnStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#returnStatement}.
	 * @param ctx the parse tree
	 */
	void exitReturnStatement(BoaScriptParser.ReturnStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#turtleMethods}.
	 * @param ctx the parse tree
	 */
	void enterTurtleMethods(BoaScriptParser.TurtleMethodsContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#turtleMethods}.
	 * @param ctx the parse tree
	 */
	void exitTurtleMethods(BoaScriptParser.TurtleMethodsContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#optionalString}.
	 * @param ctx the parse tree
	 */
	void enterOptionalString(BoaScriptParser.OptionalStringContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#optionalString}.
	 * @param ctx the parse tree
	 */
	void exitOptionalString(BoaScriptParser.OptionalStringContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#printStatement}.
	 * @param ctx the parse tree
	 */
	void enterPrintStatement(BoaScriptParser.PrintStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#printStatement}.
	 * @param ctx the parse tree
	 */
	void exitPrintStatement(BoaScriptParser.PrintStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#inputStatement}.
	 * @param ctx the parse tree
	 */
	void enterInputStatement(BoaScriptParser.InputStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#inputStatement}.
	 * @param ctx the parse tree
	 */
	void exitInputStatement(BoaScriptParser.InputStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#existsStatement}.
	 * @param ctx the parse tree
	 */
	void enterExistsStatement(BoaScriptParser.ExistsStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#existsStatement}.
	 * @param ctx the parse tree
	 */
	void exitExistsStatement(BoaScriptParser.ExistsStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#writeStatement}.
	 * @param ctx the parse tree
	 */
	void enterWriteStatement(BoaScriptParser.WriteStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#writeStatement}.
	 * @param ctx the parse tree
	 */
	void exitWriteStatement(BoaScriptParser.WriteStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#readStatement}.
	 * @param ctx the parse tree
	 */
	void enterReadStatement(BoaScriptParser.ReadStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#readStatement}.
	 * @param ctx the parse tree
	 */
	void exitReadStatement(BoaScriptParser.ReadStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#parse}.
	 * @param ctx the parse tree
	 */
	void enterParse(BoaScriptParser.ParseContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#parse}.
	 * @param ctx the parse tree
	 */
	void exitParse(BoaScriptParser.ParseContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#getType}.
	 * @param ctx the parse tree
	 */
	void enterGetType(BoaScriptParser.GetTypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#getType}.
	 * @param ctx the parse tree
	 */
	void exitGetType(BoaScriptParser.GetTypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#onlyString}.
	 * @param ctx the parse tree
	 */
	void enterOnlyString(BoaScriptParser.OnlyStringContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#onlyString}.
	 * @param ctx the parse tree
	 */
	void exitOnlyString(BoaScriptParser.OnlyStringContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#stringMethod}.
	 * @param ctx the parse tree
	 */
	void enterStringMethod(BoaScriptParser.StringMethodContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#stringMethod}.
	 * @param ctx the parse tree
	 */
	void exitStringMethod(BoaScriptParser.StringMethodContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#splitStatement}.
	 * @param ctx the parse tree
	 */
	void enterSplitStatement(BoaScriptParser.SplitStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#splitStatement}.
	 * @param ctx the parse tree
	 */
	void exitSplitStatement(BoaScriptParser.SplitStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#replaceStatement}.
	 * @param ctx the parse tree
	 */
	void enterReplaceStatement(BoaScriptParser.ReplaceStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#replaceStatement}.
	 * @param ctx the parse tree
	 */
	void exitReplaceStatement(BoaScriptParser.ReplaceStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#containsStatement}.
	 * @param ctx the parse tree
	 */
	void enterContainsStatement(BoaScriptParser.ContainsStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#containsStatement}.
	 * @param ctx the parse tree
	 */
	void exitContainsStatement(BoaScriptParser.ContainsStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#indexOfStatement}.
	 * @param ctx the parse tree
	 */
	void enterIndexOfStatement(BoaScriptParser.IndexOfStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#indexOfStatement}.
	 * @param ctx the parse tree
	 */
	void exitIndexOfStatement(BoaScriptParser.IndexOfStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#concatStatement}.
	 * @param ctx the parse tree
	 */
	void enterConcatStatement(BoaScriptParser.ConcatStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#concatStatement}.
	 * @param ctx the parse tree
	 */
	void exitConcatStatement(BoaScriptParser.ConcatStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#potentialInt}.
	 * @param ctx the parse tree
	 */
	void enterPotentialInt(BoaScriptParser.PotentialIntContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#potentialInt}.
	 * @param ctx the parse tree
	 */
	void exitPotentialInt(BoaScriptParser.PotentialIntContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#potentialFloat}.
	 * @param ctx the parse tree
	 */
	void enterPotentialFloat(BoaScriptParser.PotentialFloatContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#potentialFloat}.
	 * @param ctx the parse tree
	 */
	void exitPotentialFloat(BoaScriptParser.PotentialFloatContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#potentialNum}.
	 * @param ctx the parse tree
	 */
	void enterPotentialNum(BoaScriptParser.PotentialNumContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#potentialNum}.
	 * @param ctx the parse tree
	 */
	void exitPotentialNum(BoaScriptParser.PotentialNumContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#numberMethod}.
	 * @param ctx the parse tree
	 */
	void enterNumberMethod(BoaScriptParser.NumberMethodContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#numberMethod}.
	 * @param ctx the parse tree
	 */
	void exitNumberMethod(BoaScriptParser.NumberMethodContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#minmaxMethod}.
	 * @param ctx the parse tree
	 */
	void enterMinmaxMethod(BoaScriptParser.MinmaxMethodContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#minmaxMethod}.
	 * @param ctx the parse tree
	 */
	void exitMinmaxMethod(BoaScriptParser.MinmaxMethodContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#piMethod}.
	 * @param ctx the parse tree
	 */
	void enterPiMethod(BoaScriptParser.PiMethodContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#piMethod}.
	 * @param ctx the parse tree
	 */
	void exitPiMethod(BoaScriptParser.PiMethodContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#onlyList}.
	 * @param ctx the parse tree
	 */
	void enterOnlyList(BoaScriptParser.OnlyListContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#onlyList}.
	 * @param ctx the parse tree
	 */
	void exitOnlyList(BoaScriptParser.OnlyListContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#potentialData}.
	 * @param ctx the parse tree
	 */
	void enterPotentialData(BoaScriptParser.PotentialDataContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#potentialData}.
	 * @param ctx the parse tree
	 */
	void exitPotentialData(BoaScriptParser.PotentialDataContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#lengthMethod}.
	 * @param ctx the parse tree
	 */
	void enterLengthMethod(BoaScriptParser.LengthMethodContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#lengthMethod}.
	 * @param ctx the parse tree
	 */
	void exitLengthMethod(BoaScriptParser.LengthMethodContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#listMethod}.
	 * @param ctx the parse tree
	 */
	void enterListMethod(BoaScriptParser.ListMethodContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#listMethod}.
	 * @param ctx the parse tree
	 */
	void exitListMethod(BoaScriptParser.ListMethodContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#numListMethod}.
	 * @param ctx the parse tree
	 */
	void enterNumListMethod(BoaScriptParser.NumListMethodContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#numListMethod}.
	 * @param ctx the parse tree
	 */
	void exitNumListMethod(BoaScriptParser.NumListMethodContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#addMethod}.
	 * @param ctx the parse tree
	 */
	void enterAddMethod(BoaScriptParser.AddMethodContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#addMethod}.
	 * @param ctx the parse tree
	 */
	void exitAddMethod(BoaScriptParser.AddMethodContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#containsMethod}.
	 * @param ctx the parse tree
	 */
	void enterContainsMethod(BoaScriptParser.ContainsMethodContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#containsMethod}.
	 * @param ctx the parse tree
	 */
	void exitContainsMethod(BoaScriptParser.ContainsMethodContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#findMethod}.
	 * @param ctx the parse tree
	 */
	void enterFindMethod(BoaScriptParser.FindMethodContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#findMethod}.
	 * @param ctx the parse tree
	 */
	void exitFindMethod(BoaScriptParser.FindMethodContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#removeMethod}.
	 * @param ctx the parse tree
	 */
	void enterRemoveMethod(BoaScriptParser.RemoveMethodContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#removeMethod}.
	 * @param ctx the parse tree
	 */
	void exitRemoveMethod(BoaScriptParser.RemoveMethodContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#removeAtMethod}.
	 * @param ctx the parse tree
	 */
	void enterRemoveAtMethod(BoaScriptParser.RemoveAtMethodContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#removeAtMethod}.
	 * @param ctx the parse tree
	 */
	void exitRemoveAtMethod(BoaScriptParser.RemoveAtMethodContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#randomChoiceMethod}.
	 * @param ctx the parse tree
	 */
	void enterRandomChoiceMethod(BoaScriptParser.RandomChoiceMethodContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#randomChoiceMethod}.
	 * @param ctx the parse tree
	 */
	void exitRandomChoiceMethod(BoaScriptParser.RandomChoiceMethodContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#randomShuffleMethod}.
	 * @param ctx the parse tree
	 */
	void enterRandomShuffleMethod(BoaScriptParser.RandomShuffleMethodContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#randomShuffleMethod}.
	 * @param ctx the parse tree
	 */
	void exitRandomShuffleMethod(BoaScriptParser.RandomShuffleMethodContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#randomIntMethod}.
	 * @param ctx the parse tree
	 */
	void enterRandomIntMethod(BoaScriptParser.RandomIntMethodContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#randomIntMethod}.
	 * @param ctx the parse tree
	 */
	void exitRandomIntMethod(BoaScriptParser.RandomIntMethodContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#randomFloatMethod}.
	 * @param ctx the parse tree
	 */
	void enterRandomFloatMethod(BoaScriptParser.RandomFloatMethodContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#randomFloatMethod}.
	 * @param ctx the parse tree
	 */
	void exitRandomFloatMethod(BoaScriptParser.RandomFloatMethodContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#nowTimeMethod}.
	 * @param ctx the parse tree
	 */
	void enterNowTimeMethod(BoaScriptParser.NowTimeMethodContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#nowTimeMethod}.
	 * @param ctx the parse tree
	 */
	void exitNowTimeMethod(BoaScriptParser.NowTimeMethodContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#sleepMethod}.
	 * @param ctx the parse tree
	 */
	void enterSleepMethod(BoaScriptParser.SleepMethodContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#sleepMethod}.
	 * @param ctx the parse tree
	 */
	void exitSleepMethod(BoaScriptParser.SleepMethodContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#xMovement}.
	 * @param ctx the parse tree
	 */
	void enterXMovement(BoaScriptParser.XMovementContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#xMovement}.
	 * @param ctx the parse tree
	 */
	void exitXMovement(BoaScriptParser.XMovementContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#yMovement}.
	 * @param ctx the parse tree
	 */
	void enterYMovement(BoaScriptParser.YMovementContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#yMovement}.
	 * @param ctx the parse tree
	 */
	void exitYMovement(BoaScriptParser.YMovementContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#penMethods}.
	 * @param ctx the parse tree
	 */
	void enterPenMethods(BoaScriptParser.PenMethodsContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#penMethods}.
	 * @param ctx the parse tree
	 */
	void exitPenMethods(BoaScriptParser.PenMethodsContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#penSizeMethod}.
	 * @param ctx the parse tree
	 */
	void enterPenSizeMethod(BoaScriptParser.PenSizeMethodContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#penSizeMethod}.
	 * @param ctx the parse tree
	 */
	void exitPenSizeMethod(BoaScriptParser.PenSizeMethodContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#penColorMethod}.
	 * @param ctx the parse tree
	 */
	void enterPenColorMethod(BoaScriptParser.PenColorMethodContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#penColorMethod}.
	 * @param ctx the parse tree
	 */
	void exitPenColorMethod(BoaScriptParser.PenColorMethodContext ctx);
	/**
	 * Enter a parse tree produced by {@link BoaScriptParser#visibilityMethod}.
	 * @param ctx the parse tree
	 */
	void enterVisibilityMethod(BoaScriptParser.VisibilityMethodContext ctx);
	/**
	 * Exit a parse tree produced by {@link BoaScriptParser#visibilityMethod}.
	 * @param ctx the parse tree
	 */
	void exitVisibilityMethod(BoaScriptParser.VisibilityMethodContext ctx);
}