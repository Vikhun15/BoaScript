// Generated from c:/Users/okvik/Documents/Programozás projektek/C#/TDK/2023/BoaScript/AntlrTester/BoaScript.g4 by ANTLR 4.13.1
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue"})
public class BoaScriptParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.1", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		T__0=1, T__1=2, T__2=3, T__3=4, PLUS=5, MINUS=6, MULT=7, DIV=8, POW=9, 
		MOD=10, EQUALS=11, INC=12, DEC=13, PLUSE=14, MINUSE=15, MULTE=16, DIVE=17, 
		POWE=18, MODE=19, GREATER=20, GREATEREQ=21, LESS=22, LESSEQ=23, EQUAL=24, 
		NEQUAL=25, AND=26, OR=27, NOT=28, VAR=29, CURLYS=30, CURLYE=31, BRACKETS=32, 
		BRACKETE=33, SQUARES=34, SQUAREE=35, END_LINE=36, IN=37, FOR=38, LOOP=39, 
		FOREACH=40, WHILE=41, DO=42, IF=43, ELSEIF=44, ELSE=45, IMPORT=46, FUNC=47, 
		CLASS=48, RETURN=49, TYPEOF=50, PRINT=51, PRINTLINE=52, INPUT=53, INPUTLINE=54, 
		EXISTS=55, WRITE=56, READ=57, LENGTH=58, SPLIT=59, REPLACE=60, UPPER=61, 
		LOWER=62, CONCAT=63, INDEXOF=64, ABS=65, POWM=66, SQRT=67, ROUND=68, MAX=69, 
		MIN=70, PI=71, ADD=72, CLEAR=73, CONTAINS=74, FIND=75, REMOVE=76, REMOVEAT=77, 
		SORT=78, RANDOMCHOICE=79, RANDOMINT=80, RANDOMFLOAT=81, SHUFFLE=82, TIME=83, 
		NOW=84, SLEEP=85, TURTLE=86, FORWARD=87, BACKWARD=88, LEFT=89, RIGHT=90, 
		PENUP=91, PENDOWN=92, PENSIZE=93, PENCOLOR=94, SHOW=95, HIDE=96, CHAR_TYPE=97, 
		STRING_TYPE=98, FLOAT_TYPE=99, INT_TYPE=100, BOOLEAN_TYPE=101, LIST_TYPE=102, 
		BOOLEAN=103, NULL=104, CHAR=105, STRING=106, FLOAT=107, INT=108, ID=109, 
		WHITESPACE=110;
	public static final int
		RULE_program = 0, RULE_statementList = 1, RULE_statement = 2, RULE_statementLine = 3, 
		RULE_everyStatement = 4, RULE_emptyStatement = 5, RULE_methodStatement = 6, 
		RULE_arithmeticOp = 7, RULE_assignPrefix = 8, RULE_assignPostfix = 9, 
		RULE_operator = 10, RULE_compOp = 11, RULE_logicalOp = 12, RULE_negation = 13, 
		RULE_expression = 14, RULE_brExpression = 15, RULE_simpleExpression = 16, 
		RULE_typeName = 17, RULE_varName = 18, RULE_allData = 19, RULE_variableDeclaration = 20, 
		RULE_assignStatement = 21, RULE_listType = 22, RULE_listExpression = 23, 
		RULE_fExpression = 24, RULE_indexing = 25, RULE_blockReturn = 26, RULE_block = 27, 
		RULE_inBlock = 28, RULE_forStatement = 29, RULE_loopStatement = 30, RULE_foreachStatement = 31, 
		RULE_whileStatement = 32, RULE_dowhileStatement = 33, RULE_ifStatement = 34, 
		RULE_elseifStatement = 35, RULE_elseStatement = 36, RULE_importStatement = 37, 
		RULE_parameterDefined = 38, RULE_parameter = 39, RULE_functionStatement = 40, 
		RULE_classStatement = 41, RULE_classInsideCall = 42, RULE_callingStatement = 43, 
		RULE_stringReturn = 44, RULE_intReturn = 45, RULE_floatReturn = 46, RULE_numReturn = 47, 
		RULE_boolReturn = 48, RULE_anyReturn = 49, RULE_voidReturn = 50, RULE_stringListReturn = 51, 
		RULE_returnStatement = 52, RULE_turtleMethods = 53, RULE_optionalString = 54, 
		RULE_printStatement = 55, RULE_inputStatement = 56, RULE_existsStatement = 57, 
		RULE_writeStatement = 58, RULE_readStatement = 59, RULE_parse = 60, RULE_getType = 61, 
		RULE_onlyString = 62, RULE_stringMethod = 63, RULE_splitStatement = 64, 
		RULE_replaceStatement = 65, RULE_containsStatement = 66, RULE_indexOfStatement = 67, 
		RULE_concatStatement = 68, RULE_potentialInt = 69, RULE_potentialFloat = 70, 
		RULE_potentialNum = 71, RULE_numberMethod = 72, RULE_minmaxMethod = 73, 
		RULE_piMethod = 74, RULE_onlyList = 75, RULE_potentialData = 76, RULE_lengthMethod = 77, 
		RULE_listMethod = 78, RULE_numListMethod = 79, RULE_addMethod = 80, RULE_containsMethod = 81, 
		RULE_findMethod = 82, RULE_removeMethod = 83, RULE_removeAtMethod = 84, 
		RULE_randomChoiceMethod = 85, RULE_randomShuffleMethod = 86, RULE_randomIntMethod = 87, 
		RULE_randomFloatMethod = 88, RULE_nowTimeMethod = 89, RULE_sleepMethod = 90, 
		RULE_xMovement = 91, RULE_yMovement = 92, RULE_penMethods = 93, RULE_penSizeMethod = 94, 
		RULE_penColorMethod = 95, RULE_visibilityMethod = 96;
	private static String[] makeRuleNames() {
		return new String[] {
			"program", "statementList", "statement", "statementLine", "everyStatement", 
			"emptyStatement", "methodStatement", "arithmeticOp", "assignPrefix", 
			"assignPostfix", "operator", "compOp", "logicalOp", "negation", "expression", 
			"brExpression", "simpleExpression", "typeName", "varName", "allData", 
			"variableDeclaration", "assignStatement", "listType", "listExpression", 
			"fExpression", "indexing", "blockReturn", "block", "inBlock", "forStatement", 
			"loopStatement", "foreachStatement", "whileStatement", "dowhileStatement", 
			"ifStatement", "elseifStatement", "elseStatement", "importStatement", 
			"parameterDefined", "parameter", "functionStatement", "classStatement", 
			"classInsideCall", "callingStatement", "stringReturn", "intReturn", "floatReturn", 
			"numReturn", "boolReturn", "anyReturn", "voidReturn", "stringListReturn", 
			"returnStatement", "turtleMethods", "optionalString", "printStatement", 
			"inputStatement", "existsStatement", "writeStatement", "readStatement", 
			"parse", "getType", "onlyString", "stringMethod", "splitStatement", "replaceStatement", 
			"containsStatement", "indexOfStatement", "concatStatement", "potentialInt", 
			"potentialFloat", "potentialNum", "numberMethod", "minmaxMethod", "piMethod", 
			"onlyList", "potentialData", "lengthMethod", "listMethod", "numListMethod", 
			"addMethod", "containsMethod", "findMethod", "removeMethod", "removeAtMethod", 
			"randomChoiceMethod", "randomShuffleMethod", "randomIntMethod", "randomFloatMethod", 
			"nowTimeMethod", "sleepMethod", "xMovement", "yMovement", "penMethods", 
			"penSizeMethod", "penColorMethod", "visibilityMethod"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "':'", "','", "';'", "'.'", null, null, null, null, null, null, 
			null, null, null, "'+='", "'-='", "'*='", "'/='", "'^='", "'%='", null, 
			null, null, null, null, null, null, null, null, "'var'", "'{'", "'}'", 
			"'('", "')'", "'['", "']'", "'\\n'", "'in'", "'for'", "'loop'", "'foreach'", 
			"'while'", "'do'", "'if'", "'else if'", "'else'", "'import'", "'function'", 
			"'class'", "'return'", "'typeOf'", "'print'", "'printLine'", "'input'", 
			"'inputLine'", "'exists'", "'write'", "'read'", "'length'", "'split'", 
			"'replace'", "'toUpper'", "'toLower'", "'concat'", "'indexOf'", "'abs'", 
			"'pow'", "'sqrt'", "'round'", "'max'", "'min'", "'pi'", "'add'", "'clear'", 
			"'contains'", "'find'", "'remove'", "'removeAt'", "'sort'", "'randomChoice'", 
			"'randomInt'", "'randomFloat'", "'shuffle'", "'time'", "'now'", "'sleep'", 
			"'turtle'", null, null, "'left'", "'right'", "'penUp'", "'penDown'", 
			"'penSize'", "'penColor'", "'show'", "'hide'", "'char'", "'string'", 
			"'float'", "'int'", "'bool'", "'list'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, null, null, null, null, "PLUS", "MINUS", "MULT", "DIV", "POW", 
			"MOD", "EQUALS", "INC", "DEC", "PLUSE", "MINUSE", "MULTE", "DIVE", "POWE", 
			"MODE", "GREATER", "GREATEREQ", "LESS", "LESSEQ", "EQUAL", "NEQUAL", 
			"AND", "OR", "NOT", "VAR", "CURLYS", "CURLYE", "BRACKETS", "BRACKETE", 
			"SQUARES", "SQUAREE", "END_LINE", "IN", "FOR", "LOOP", "FOREACH", "WHILE", 
			"DO", "IF", "ELSEIF", "ELSE", "IMPORT", "FUNC", "CLASS", "RETURN", "TYPEOF", 
			"PRINT", "PRINTLINE", "INPUT", "INPUTLINE", "EXISTS", "WRITE", "READ", 
			"LENGTH", "SPLIT", "REPLACE", "UPPER", "LOWER", "CONCAT", "INDEXOF", 
			"ABS", "POWM", "SQRT", "ROUND", "MAX", "MIN", "PI", "ADD", "CLEAR", "CONTAINS", 
			"FIND", "REMOVE", "REMOVEAT", "SORT", "RANDOMCHOICE", "RANDOMINT", "RANDOMFLOAT", 
			"SHUFFLE", "TIME", "NOW", "SLEEP", "TURTLE", "FORWARD", "BACKWARD", "LEFT", 
			"RIGHT", "PENUP", "PENDOWN", "PENSIZE", "PENCOLOR", "SHOW", "HIDE", "CHAR_TYPE", 
			"STRING_TYPE", "FLOAT_TYPE", "INT_TYPE", "BOOLEAN_TYPE", "LIST_TYPE", 
			"BOOLEAN", "NULL", "CHAR", "STRING", "FLOAT", "INT", "ID", "WHITESPACE"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "BoaScript.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public BoaScriptParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgramContext extends ParserRuleContext {
		public StatementListContext statementList() {
			return getRuleContext(StatementListContext.class,0);
		}
		public ProgramContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_program; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterProgram(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitProgram(this);
		}
	}

	public final ProgramContext program() throws RecognitionException {
		ProgramContext _localctx = new ProgramContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_program);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(194);
			statementList();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StatementListContext extends ParserRuleContext {
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public StatementListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_statementList; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterStatementList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitStatementList(this);
		}
	}

	public final StatementListContext statementList() throws RecognitionException {
		StatementListContext _localctx = new StatementListContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_statementList);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(199);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 79322961252724736L) != 0) || ((((_la - 82)) & ~0x3f) == 0 && ((1L << (_la - 82)) & 134217747L) != 0)) {
				{
				{
				setState(196);
				statement();
				}
				}
				setState(201);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StatementContext extends ParserRuleContext {
		public StatementLineContext statementLine() {
			return getRuleContext(StatementLineContext.class,0);
		}
		public WhileStatementContext whileStatement() {
			return getRuleContext(WhileStatementContext.class,0);
		}
		public ForStatementContext forStatement() {
			return getRuleContext(ForStatementContext.class,0);
		}
		public ForeachStatementContext foreachStatement() {
			return getRuleContext(ForeachStatementContext.class,0);
		}
		public LoopStatementContext loopStatement() {
			return getRuleContext(LoopStatementContext.class,0);
		}
		public IfStatementContext ifStatement() {
			return getRuleContext(IfStatementContext.class,0);
		}
		public FunctionStatementContext functionStatement() {
			return getRuleContext(FunctionStatementContext.class,0);
		}
		public ClassStatementContext classStatement() {
			return getRuleContext(ClassStatementContext.class,0);
		}
		public EmptyStatementContext emptyStatement() {
			return getRuleContext(EmptyStatementContext.class,0);
		}
		public StatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_statement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitStatement(this);
		}
	}

	public final StatementContext statement() throws RecognitionException {
		StatementContext _localctx = new StatementContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_statement);
		try {
			setState(211);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case INC:
			case DEC:
			case VAR:
			case DO:
			case IMPORT:
			case PRINT:
			case PRINTLINE:
			case WRITE:
			case SHUFFLE:
			case TIME:
			case TURTLE:
			case ID:
				enterOuterAlt(_localctx, 1);
				{
				setState(202);
				statementLine();
				}
				break;
			case WHILE:
				enterOuterAlt(_localctx, 2);
				{
				setState(203);
				whileStatement();
				}
				break;
			case FOR:
				enterOuterAlt(_localctx, 3);
				{
				setState(204);
				forStatement();
				}
				break;
			case FOREACH:
				enterOuterAlt(_localctx, 4);
				{
				setState(205);
				foreachStatement();
				}
				break;
			case LOOP:
				enterOuterAlt(_localctx, 5);
				{
				setState(206);
				loopStatement();
				}
				break;
			case IF:
				enterOuterAlt(_localctx, 6);
				{
				setState(207);
				ifStatement();
				}
				break;
			case FUNC:
				enterOuterAlt(_localctx, 7);
				{
				setState(208);
				functionStatement();
				}
				break;
			case CLASS:
				enterOuterAlt(_localctx, 8);
				{
				setState(209);
				classStatement();
				}
				break;
			case END_LINE:
				enterOuterAlt(_localctx, 9);
				{
				setState(210);
				emptyStatement();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StatementLineContext extends ParserRuleContext {
		public EveryStatementContext everyStatement() {
			return getRuleContext(EveryStatementContext.class,0);
		}
		public TerminalNode END_LINE() { return getToken(BoaScriptParser.END_LINE, 0); }
		public StatementLineContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_statementLine; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterStatementLine(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitStatementLine(this);
		}
	}

	public final StatementLineContext statementLine() throws RecognitionException {
		StatementLineContext _localctx = new StatementLineContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_statementLine);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(213);
			everyStatement();
			setState(214);
			match(END_LINE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class EveryStatementContext extends ParserRuleContext {
		public VariableDeclarationContext variableDeclaration() {
			return getRuleContext(VariableDeclarationContext.class,0);
		}
		public AssignStatementContext assignStatement() {
			return getRuleContext(AssignStatementContext.class,0);
		}
		public DowhileStatementContext dowhileStatement() {
			return getRuleContext(DowhileStatementContext.class,0);
		}
		public ImportStatementContext importStatement() {
			return getRuleContext(ImportStatementContext.class,0);
		}
		public VoidReturnContext voidReturn() {
			return getRuleContext(VoidReturnContext.class,0);
		}
		public CallingStatementContext callingStatement() {
			return getRuleContext(CallingStatementContext.class,0);
		}
		public ClassInsideCallContext classInsideCall() {
			return getRuleContext(ClassInsideCallContext.class,0);
		}
		public EveryStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_everyStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterEveryStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitEveryStatement(this);
		}
	}

	public final EveryStatementContext everyStatement() throws RecognitionException {
		EveryStatementContext _localctx = new EveryStatementContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_everyStatement);
		try {
			setState(223);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,2,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(216);
				variableDeclaration();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(217);
				assignStatement();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(218);
				dowhileStatement();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(219);
				importStatement();
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(220);
				voidReturn();
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(221);
				callingStatement();
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(222);
				classInsideCall();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class EmptyStatementContext extends ParserRuleContext {
		public TerminalNode END_LINE() { return getToken(BoaScriptParser.END_LINE, 0); }
		public EmptyStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_emptyStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterEmptyStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitEmptyStatement(this);
		}
	}

	public final EmptyStatementContext emptyStatement() throws RecognitionException {
		EmptyStatementContext _localctx = new EmptyStatementContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_emptyStatement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(225);
			match(END_LINE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class MethodStatementContext extends ParserRuleContext {
		public StringReturnContext stringReturn() {
			return getRuleContext(StringReturnContext.class,0);
		}
		public IntReturnContext intReturn() {
			return getRuleContext(IntReturnContext.class,0);
		}
		public FloatReturnContext floatReturn() {
			return getRuleContext(FloatReturnContext.class,0);
		}
		public NumReturnContext numReturn() {
			return getRuleContext(NumReturnContext.class,0);
		}
		public BoolReturnContext boolReturn() {
			return getRuleContext(BoolReturnContext.class,0);
		}
		public AnyReturnContext anyReturn() {
			return getRuleContext(AnyReturnContext.class,0);
		}
		public MethodStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_methodStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterMethodStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitMethodStatement(this);
		}
	}

	public final MethodStatementContext methodStatement() throws RecognitionException {
		MethodStatementContext _localctx = new MethodStatementContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_methodStatement);
		try {
			setState(233);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,3,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(227);
				stringReturn();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(228);
				intReturn();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(229);
				floatReturn();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(230);
				numReturn();
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(231);
				boolReturn();
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(232);
				anyReturn();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArithmeticOpContext extends ParserRuleContext {
		public TerminalNode PLUS() { return getToken(BoaScriptParser.PLUS, 0); }
		public TerminalNode MINUS() { return getToken(BoaScriptParser.MINUS, 0); }
		public TerminalNode MULT() { return getToken(BoaScriptParser.MULT, 0); }
		public TerminalNode DIV() { return getToken(BoaScriptParser.DIV, 0); }
		public TerminalNode POW() { return getToken(BoaScriptParser.POW, 0); }
		public TerminalNode MOD() { return getToken(BoaScriptParser.MOD, 0); }
		public ArithmeticOpContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arithmeticOp; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterArithmeticOp(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitArithmeticOp(this);
		}
	}

	public final ArithmeticOpContext arithmeticOp() throws RecognitionException {
		ArithmeticOpContext _localctx = new ArithmeticOpContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_arithmeticOp);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(235);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 2016L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AssignPrefixContext extends ParserRuleContext {
		public TerminalNode INC() { return getToken(BoaScriptParser.INC, 0); }
		public TerminalNode DEC() { return getToken(BoaScriptParser.DEC, 0); }
		public AssignPrefixContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_assignPrefix; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterAssignPrefix(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitAssignPrefix(this);
		}
	}

	public final AssignPrefixContext assignPrefix() throws RecognitionException {
		AssignPrefixContext _localctx = new AssignPrefixContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_assignPrefix);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(237);
			_la = _input.LA(1);
			if ( !(_la==INC || _la==DEC) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AssignPostfixContext extends ParserRuleContext {
		public TerminalNode PLUSE() { return getToken(BoaScriptParser.PLUSE, 0); }
		public TerminalNode MINUSE() { return getToken(BoaScriptParser.MINUSE, 0); }
		public TerminalNode MULTE() { return getToken(BoaScriptParser.MULTE, 0); }
		public TerminalNode DIVE() { return getToken(BoaScriptParser.DIVE, 0); }
		public TerminalNode POWE() { return getToken(BoaScriptParser.POWE, 0); }
		public TerminalNode MODE() { return getToken(BoaScriptParser.MODE, 0); }
		public AssignPostfixContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_assignPostfix; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterAssignPostfix(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitAssignPostfix(this);
		}
	}

	public final AssignPostfixContext assignPostfix() throws RecognitionException {
		AssignPostfixContext _localctx = new AssignPostfixContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_assignPostfix);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(239);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 1032192L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class OperatorContext extends ParserRuleContext {
		public TerminalNode PLUS() { return getToken(BoaScriptParser.PLUS, 0); }
		public TerminalNode MINUS() { return getToken(BoaScriptParser.MINUS, 0); }
		public TerminalNode MULT() { return getToken(BoaScriptParser.MULT, 0); }
		public TerminalNode DIV() { return getToken(BoaScriptParser.DIV, 0); }
		public TerminalNode POW() { return getToken(BoaScriptParser.POW, 0); }
		public TerminalNode MOD() { return getToken(BoaScriptParser.MOD, 0); }
		public OperatorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_operator; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterOperator(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitOperator(this);
		}
	}

	public final OperatorContext operator() throws RecognitionException {
		OperatorContext _localctx = new OperatorContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_operator);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(241);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 2016L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CompOpContext extends ParserRuleContext {
		public TerminalNode GREATER() { return getToken(BoaScriptParser.GREATER, 0); }
		public TerminalNode GREATEREQ() { return getToken(BoaScriptParser.GREATEREQ, 0); }
		public TerminalNode LESS() { return getToken(BoaScriptParser.LESS, 0); }
		public TerminalNode LESSEQ() { return getToken(BoaScriptParser.LESSEQ, 0); }
		public TerminalNode EQUAL() { return getToken(BoaScriptParser.EQUAL, 0); }
		public TerminalNode NEQUAL() { return getToken(BoaScriptParser.NEQUAL, 0); }
		public CompOpContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_compOp; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterCompOp(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitCompOp(this);
		}
	}

	public final CompOpContext compOp() throws RecognitionException {
		CompOpContext _localctx = new CompOpContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_compOp);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(243);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 66060288L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class LogicalOpContext extends ParserRuleContext {
		public TerminalNode AND() { return getToken(BoaScriptParser.AND, 0); }
		public TerminalNode OR() { return getToken(BoaScriptParser.OR, 0); }
		public LogicalOpContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_logicalOp; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterLogicalOp(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitLogicalOp(this);
		}
	}

	public final LogicalOpContext logicalOp() throws RecognitionException {
		LogicalOpContext _localctx = new LogicalOpContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_logicalOp);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(245);
			_la = _input.LA(1);
			if ( !(_la==AND || _la==OR) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class NegationContext extends ParserRuleContext {
		public TerminalNode NOT() { return getToken(BoaScriptParser.NOT, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public NegationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_negation; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterNegation(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitNegation(this);
		}
	}

	public final NegationContext negation() throws RecognitionException {
		NegationContext _localctx = new NegationContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_negation);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(247);
			match(NOT);
			setState(248);
			expression(0);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionContext extends ParserRuleContext {
		public NegationContext negation() {
			return getRuleContext(NegationContext.class,0);
		}
		public BrExpressionContext brExpression() {
			return getRuleContext(BrExpressionContext.class,0);
		}
		public SimpleExpressionContext simpleExpression() {
			return getRuleContext(SimpleExpressionContext.class,0);
		}
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public LogicalOpContext logicalOp() {
			return getRuleContext(LogicalOpContext.class,0);
		}
		public CompOpContext compOp() {
			return getRuleContext(CompOpContext.class,0);
		}
		public ArithmeticOpContext arithmeticOp() {
			return getRuleContext(ArithmeticOpContext.class,0);
		}
		public ExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitExpression(this);
		}
	}

	public final ExpressionContext expression() throws RecognitionException {
		return expression(0);
	}

	private ExpressionContext expression(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		ExpressionContext _localctx = new ExpressionContext(_ctx, _parentState);
		ExpressionContext _prevctx = _localctx;
		int _startState = 28;
		enterRecursionRule(_localctx, 28, RULE_expression, _p);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(254);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case NOT:
				{
				setState(251);
				negation();
				}
				break;
			case BRACKETS:
				{
				setState(252);
				brExpression();
				}
				break;
			case TYPEOF:
			case INPUT:
			case INPUTLINE:
			case EXISTS:
			case READ:
			case CONCAT:
			case MAX:
			case MIN:
			case PI:
			case RANDOMCHOICE:
			case RANDOMINT:
			case RANDOMFLOAT:
			case TIME:
			case BOOLEAN:
			case NULL:
			case CHAR:
			case STRING:
			case FLOAT:
			case INT:
			case ID:
				{
				setState(253);
				simpleExpression();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			_ctx.stop = _input.LT(-1);
			setState(270);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,6,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(268);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,5,_ctx) ) {
					case 1:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(256);
						if (!(precpred(_ctx, 6))) throw new FailedPredicateException(this, "precpred(_ctx, 6)");
						setState(257);
						logicalOp();
						setState(258);
						expression(7);
						}
						break;
					case 2:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(260);
						if (!(precpred(_ctx, 5))) throw new FailedPredicateException(this, "precpred(_ctx, 5)");
						setState(261);
						compOp();
						setState(262);
						expression(6);
						}
						break;
					case 3:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(264);
						if (!(precpred(_ctx, 3))) throw new FailedPredicateException(this, "precpred(_ctx, 3)");
						setState(265);
						arithmeticOp();
						setState(266);
						expression(4);
						}
						break;
					}
					} 
				}
				setState(272);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,6,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class BrExpressionContext extends ParserRuleContext {
		public TerminalNode BRACKETS() { return getToken(BoaScriptParser.BRACKETS, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode BRACKETE() { return getToken(BoaScriptParser.BRACKETE, 0); }
		public BrExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_brExpression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterBrExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitBrExpression(this);
		}
	}

	public final BrExpressionContext brExpression() throws RecognitionException {
		BrExpressionContext _localctx = new BrExpressionContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_brExpression);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(273);
			match(BRACKETS);
			setState(274);
			expression(0);
			setState(275);
			match(BRACKETE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SimpleExpressionContext extends ParserRuleContext {
		public VarNameContext varName() {
			return getRuleContext(VarNameContext.class,0);
		}
		public TerminalNode BOOLEAN() { return getToken(BoaScriptParser.BOOLEAN, 0); }
		public TerminalNode NULL() { return getToken(BoaScriptParser.NULL, 0); }
		public TerminalNode CHAR() { return getToken(BoaScriptParser.CHAR, 0); }
		public TerminalNode STRING() { return getToken(BoaScriptParser.STRING, 0); }
		public TerminalNode FLOAT() { return getToken(BoaScriptParser.FLOAT, 0); }
		public TerminalNode INT() { return getToken(BoaScriptParser.INT, 0); }
		public IndexingContext indexing() {
			return getRuleContext(IndexingContext.class,0);
		}
		public ReturnStatementContext returnStatement() {
			return getRuleContext(ReturnStatementContext.class,0);
		}
		public CallingStatementContext callingStatement() {
			return getRuleContext(CallingStatementContext.class,0);
		}
		public SimpleExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_simpleExpression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterSimpleExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitSimpleExpression(this);
		}
	}

	public final SimpleExpressionContext simpleExpression() throws RecognitionException {
		SimpleExpressionContext _localctx = new SimpleExpressionContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_simpleExpression);
		int _la;
		try {
			setState(282);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,7,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(277);
				varName();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(278);
				_la = _input.LA(1);
				if ( !(((((_la - 103)) & ~0x3f) == 0 && ((1L << (_la - 103)) & 63L) != 0)) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(279);
				indexing();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(280);
				returnStatement();
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(281);
				callingStatement();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TypeNameContext extends ParserRuleContext {
		public TerminalNode CHAR_TYPE() { return getToken(BoaScriptParser.CHAR_TYPE, 0); }
		public TerminalNode STRING_TYPE() { return getToken(BoaScriptParser.STRING_TYPE, 0); }
		public TerminalNode FLOAT_TYPE() { return getToken(BoaScriptParser.FLOAT_TYPE, 0); }
		public TerminalNode INT_TYPE() { return getToken(BoaScriptParser.INT_TYPE, 0); }
		public TerminalNode BOOLEAN_TYPE() { return getToken(BoaScriptParser.BOOLEAN_TYPE, 0); }
		public ListTypeContext listType() {
			return getRuleContext(ListTypeContext.class,0);
		}
		public TypeNameContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_typeName; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterTypeName(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitTypeName(this);
		}
	}

	public final TypeNameContext typeName() throws RecognitionException {
		TypeNameContext _localctx = new TypeNameContext(_ctx, getState());
		enterRule(_localctx, 34, RULE_typeName);
		try {
			setState(290);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case CHAR_TYPE:
				enterOuterAlt(_localctx, 1);
				{
				setState(284);
				match(CHAR_TYPE);
				}
				break;
			case STRING_TYPE:
				enterOuterAlt(_localctx, 2);
				{
				setState(285);
				match(STRING_TYPE);
				}
				break;
			case FLOAT_TYPE:
				enterOuterAlt(_localctx, 3);
				{
				setState(286);
				match(FLOAT_TYPE);
				}
				break;
			case INT_TYPE:
				enterOuterAlt(_localctx, 4);
				{
				setState(287);
				match(INT_TYPE);
				}
				break;
			case BOOLEAN_TYPE:
				enterOuterAlt(_localctx, 5);
				{
				setState(288);
				match(BOOLEAN_TYPE);
				}
				break;
			case LIST_TYPE:
				enterOuterAlt(_localctx, 6);
				{
				setState(289);
				listType();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class VarNameContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(BoaScriptParser.ID, 0); }
		public VarNameContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_varName; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterVarName(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitVarName(this);
		}
	}

	public final VarNameContext varName() throws RecognitionException {
		VarNameContext _localctx = new VarNameContext(_ctx, getState());
		enterRule(_localctx, 36, RULE_varName);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(292);
			match(ID);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AllDataContext extends ParserRuleContext {
		public TerminalNode BOOLEAN() { return getToken(BoaScriptParser.BOOLEAN, 0); }
		public TerminalNode NULL() { return getToken(BoaScriptParser.NULL, 0); }
		public TerminalNode CHAR() { return getToken(BoaScriptParser.CHAR, 0); }
		public TerminalNode STRING() { return getToken(BoaScriptParser.STRING, 0); }
		public TerminalNode FLOAT() { return getToken(BoaScriptParser.FLOAT, 0); }
		public TerminalNode INT() { return getToken(BoaScriptParser.INT, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public AllDataContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_allData; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterAllData(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitAllData(this);
		}
	}

	public final AllDataContext allData() throws RecognitionException {
		AllDataContext _localctx = new AllDataContext(_ctx, getState());
		enterRule(_localctx, 38, RULE_allData);
		try {
			setState(301);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,9,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(294);
				match(BOOLEAN);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(295);
				match(NULL);
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(296);
				match(CHAR);
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(297);
				match(STRING);
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(298);
				match(FLOAT);
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(299);
				match(INT);
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(300);
				expression(0);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class VariableDeclarationContext extends ParserRuleContext {
		public TerminalNode VAR() { return getToken(BoaScriptParser.VAR, 0); }
		public VarNameContext varName() {
			return getRuleContext(VarNameContext.class,0);
		}
		public ListTypeContext listType() {
			return getRuleContext(ListTypeContext.class,0);
		}
		public TerminalNode EQUALS() { return getToken(BoaScriptParser.EQUALS, 0); }
		public TerminalNode BRACKETS() { return getToken(BoaScriptParser.BRACKETS, 0); }
		public ListExpressionContext listExpression() {
			return getRuleContext(ListExpressionContext.class,0);
		}
		public TerminalNode BRACKETE() { return getToken(BoaScriptParser.BRACKETE, 0); }
		public TypeNameContext typeName() {
			return getRuleContext(TypeNameContext.class,0);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public VariableDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_variableDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterVariableDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitVariableDeclaration(this);
		}
	}

	public final VariableDeclarationContext variableDeclaration() throws RecognitionException {
		VariableDeclarationContext _localctx = new VariableDeclarationContext(_ctx, getState());
		enterRule(_localctx, 40, RULE_variableDeclaration);
		int _la;
		try {
			setState(325);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,13,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				{
				setState(303);
				match(VAR);
				setState(304);
				varName();
				{
				setState(305);
				match(T__0);
				setState(306);
				listType();
				}
				setState(313);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==EQUALS) {
					{
					setState(308);
					match(EQUALS);
					setState(309);
					match(BRACKETS);
					setState(310);
					listExpression();
					setState(311);
					match(BRACKETE);
					}
				}

				}
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				{
				setState(315);
				match(VAR);
				setState(316);
				varName();
				setState(319);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==T__0) {
					{
					setState(317);
					match(T__0);
					setState(318);
					typeName();
					}
				}

				setState(323);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==EQUALS) {
					{
					setState(321);
					match(EQUALS);
					setState(322);
					expression(0);
					}
				}

				}
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AssignStatementContext extends ParserRuleContext {
		public VarNameContext varName() {
			return getRuleContext(VarNameContext.class,0);
		}
		public TerminalNode EQUALS() { return getToken(BoaScriptParser.EQUALS, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public AssignPrefixContext assignPrefix() {
			return getRuleContext(AssignPrefixContext.class,0);
		}
		public AssignPostfixContext assignPostfix() {
			return getRuleContext(AssignPostfixContext.class,0);
		}
		public AssignStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_assignStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterAssignStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitAssignStatement(this);
		}
	}

	public final AssignStatementContext assignStatement() throws RecognitionException {
		AssignStatementContext _localctx = new AssignStatementContext(_ctx, getState());
		enterRule(_localctx, 42, RULE_assignStatement);
		try {
			setState(341);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,14,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				{
				setState(327);
				varName();
				setState(328);
				match(EQUALS);
				setState(329);
				expression(0);
				}
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				{
				setState(331);
				assignPrefix();
				setState(332);
				varName();
				}
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				{
				setState(334);
				varName();
				setState(335);
				assignPrefix();
				}
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				{
				setState(337);
				varName();
				setState(338);
				assignPostfix();
				setState(339);
				expression(0);
				}
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ListTypeContext extends ParserRuleContext {
		public TerminalNode LIST_TYPE() { return getToken(BoaScriptParser.LIST_TYPE, 0); }
		public TypeNameContext typeName() {
			return getRuleContext(TypeNameContext.class,0);
		}
		public ListTypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_listType; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterListType(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitListType(this);
		}
	}

	public final ListTypeContext listType() throws RecognitionException {
		ListTypeContext _localctx = new ListTypeContext(_ctx, getState());
		enterRule(_localctx, 44, RULE_listType);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(343);
			match(LIST_TYPE);
			setState(344);
			match(T__0);
			setState(345);
			typeName();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ListExpressionContext extends ParserRuleContext {
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public List<FExpressionContext> fExpression() {
			return getRuleContexts(FExpressionContext.class);
		}
		public FExpressionContext fExpression(int i) {
			return getRuleContext(FExpressionContext.class,i);
		}
		public StringListReturnContext stringListReturn() {
			return getRuleContext(StringListReturnContext.class,0);
		}
		public ListExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_listExpression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterListExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitListExpression(this);
		}
	}

	public final ListExpressionContext listExpression() throws RecognitionException {
		ListExpressionContext _localctx = new ListExpressionContext(_ctx, getState());
		enterRule(_localctx, 46, RULE_listExpression);
		try {
			int _alt;
			setState(358);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,17,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(355);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,16,_ctx) ) {
				case 1:
					{
					setState(347);
					expression(0);
					}
					break;
				case 2:
					{
					{
					setState(348);
					expression(0);
					setState(352);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,15,_ctx);
					while ( _alt!=1 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
						if ( _alt==1+1 ) {
							{
							{
							setState(349);
							fExpression();
							}
							} 
						}
						setState(354);
						_errHandler.sync(this);
						_alt = getInterpreter().adaptivePredict(_input,15,_ctx);
					}
					}
					}
					break;
				}
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(357);
				stringListReturn();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FExpressionContext extends ParserRuleContext {
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public FExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_fExpression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterFExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitFExpression(this);
		}
	}

	public final FExpressionContext fExpression() throws RecognitionException {
		FExpressionContext _localctx = new FExpressionContext(_ctx, getState());
		enterRule(_localctx, 48, RULE_fExpression);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(360);
			match(T__1);
			setState(361);
			expression(0);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class IndexingContext extends ParserRuleContext {
		public VarNameContext varName() {
			return getRuleContext(VarNameContext.class,0);
		}
		public TerminalNode SQUARES() { return getToken(BoaScriptParser.SQUARES, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode SQUAREE() { return getToken(BoaScriptParser.SQUAREE, 0); }
		public IndexingContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_indexing; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterIndexing(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitIndexing(this);
		}
	}

	public final IndexingContext indexing() throws RecognitionException {
		IndexingContext _localctx = new IndexingContext(_ctx, getState());
		enterRule(_localctx, 50, RULE_indexing);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(363);
			varName();
			setState(364);
			match(SQUARES);
			setState(365);
			expression(0);
			setState(366);
			match(SQUAREE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class BlockReturnContext extends ParserRuleContext {
		public TerminalNode RETURN() { return getToken(BoaScriptParser.RETURN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode END_LINE() { return getToken(BoaScriptParser.END_LINE, 0); }
		public BlockReturnContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_blockReturn; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterBlockReturn(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitBlockReturn(this);
		}
	}

	public final BlockReturnContext blockReturn() throws RecognitionException {
		BlockReturnContext _localctx = new BlockReturnContext(_ctx, getState());
		enterRule(_localctx, 52, RULE_blockReturn);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(368);
			match(RETURN);
			setState(369);
			expression(0);
			setState(371);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==END_LINE) {
				{
				setState(370);
				match(END_LINE);
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class BlockContext extends ParserRuleContext {
		public TerminalNode CURLYS() { return getToken(BoaScriptParser.CURLYS, 0); }
		public StatementListContext statementList() {
			return getRuleContext(StatementListContext.class,0);
		}
		public TerminalNode CURLYE() { return getToken(BoaScriptParser.CURLYE, 0); }
		public List<TerminalNode> END_LINE() { return getTokens(BoaScriptParser.END_LINE); }
		public TerminalNode END_LINE(int i) {
			return getToken(BoaScriptParser.END_LINE, i);
		}
		public BlockReturnContext blockReturn() {
			return getRuleContext(BlockReturnContext.class,0);
		}
		public BlockContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_block; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterBlock(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitBlock(this);
		}
	}

	public final BlockContext block() throws RecognitionException {
		BlockContext _localctx = new BlockContext(_ctx, getState());
		enterRule(_localctx, 54, RULE_block);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(374);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==END_LINE) {
				{
				setState(373);
				match(END_LINE);
				}
			}

			setState(376);
			match(CURLYS);
			setState(377);
			statementList();
			setState(379);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==RETURN) {
				{
				setState(378);
				blockReturn();
				}
			}

			setState(381);
			match(CURLYE);
			setState(383);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,21,_ctx) ) {
			case 1:
				{
				setState(382);
				match(END_LINE);
				}
				break;
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class InBlockContext extends ParserRuleContext {
		public TerminalNode CURLYS() { return getToken(BoaScriptParser.CURLYS, 0); }
		public StatementListContext statementList() {
			return getRuleContext(StatementListContext.class,0);
		}
		public TerminalNode CURLYE() { return getToken(BoaScriptParser.CURLYE, 0); }
		public List<TerminalNode> END_LINE() { return getTokens(BoaScriptParser.END_LINE); }
		public TerminalNode END_LINE(int i) {
			return getToken(BoaScriptParser.END_LINE, i);
		}
		public InBlockContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_inBlock; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterInBlock(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitInBlock(this);
		}
	}

	public final InBlockContext inBlock() throws RecognitionException {
		InBlockContext _localctx = new InBlockContext(_ctx, getState());
		enterRule(_localctx, 56, RULE_inBlock);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(386);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==END_LINE) {
				{
				setState(385);
				match(END_LINE);
				}
			}

			setState(388);
			match(CURLYS);
			setState(389);
			statementList();
			setState(390);
			match(CURLYE);
			setState(392);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,23,_ctx) ) {
			case 1:
				{
				setState(391);
				match(END_LINE);
				}
				break;
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ForStatementContext extends ParserRuleContext {
		public TerminalNode FOR() { return getToken(BoaScriptParser.FOR, 0); }
		public TerminalNode BRACKETS() { return getToken(BoaScriptParser.BRACKETS, 0); }
		public VariableDeclarationContext variableDeclaration() {
			return getRuleContext(VariableDeclarationContext.class,0);
		}
		public AssignStatementContext assignStatement() {
			return getRuleContext(AssignStatementContext.class,0);
		}
		public TerminalNode BRACKETE() { return getToken(BoaScriptParser.BRACKETE, 0); }
		public InBlockContext inBlock() {
			return getRuleContext(InBlockContext.class,0);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode BOOLEAN() { return getToken(BoaScriptParser.BOOLEAN, 0); }
		public ForStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_forStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterForStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitForStatement(this);
		}
	}

	public final ForStatementContext forStatement() throws RecognitionException {
		ForStatementContext _localctx = new ForStatementContext(_ctx, getState());
		enterRule(_localctx, 58, RULE_forStatement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(394);
			match(FOR);
			setState(395);
			match(BRACKETS);
			setState(396);
			variableDeclaration();
			setState(397);
			match(T__2);
			setState(403);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,24,_ctx) ) {
			case 1:
				{
				{
				setState(398);
				expression(0);
				setState(399);
				match(T__2);
				}
				}
				break;
			case 2:
				{
				{
				setState(401);
				match(BOOLEAN);
				setState(402);
				match(T__2);
				}
				}
				break;
			}
			setState(405);
			assignStatement();
			setState(406);
			match(BRACKETE);
			setState(407);
			inBlock();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class LoopStatementContext extends ParserRuleContext {
		public TerminalNode LOOP() { return getToken(BoaScriptParser.LOOP, 0); }
		public TerminalNode BRACKETS() { return getToken(BoaScriptParser.BRACKETS, 0); }
		public TerminalNode INT() { return getToken(BoaScriptParser.INT, 0); }
		public TerminalNode BRACKETE() { return getToken(BoaScriptParser.BRACKETE, 0); }
		public InBlockContext inBlock() {
			return getRuleContext(InBlockContext.class,0);
		}
		public LoopStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_loopStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterLoopStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitLoopStatement(this);
		}
	}

	public final LoopStatementContext loopStatement() throws RecognitionException {
		LoopStatementContext _localctx = new LoopStatementContext(_ctx, getState());
		enterRule(_localctx, 60, RULE_loopStatement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(409);
			match(LOOP);
			setState(410);
			match(BRACKETS);
			setState(411);
			match(INT);
			setState(412);
			match(BRACKETE);
			setState(413);
			inBlock();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ForeachStatementContext extends ParserRuleContext {
		public TerminalNode FOREACH() { return getToken(BoaScriptParser.FOREACH, 0); }
		public TerminalNode BRACKETS() { return getToken(BoaScriptParser.BRACKETS, 0); }
		public TerminalNode ID() { return getToken(BoaScriptParser.ID, 0); }
		public VarNameContext varName() {
			return getRuleContext(VarNameContext.class,0);
		}
		public TerminalNode BRACKETE() { return getToken(BoaScriptParser.BRACKETE, 0); }
		public InBlockContext inBlock() {
			return getRuleContext(InBlockContext.class,0);
		}
		public TerminalNode IN() { return getToken(BoaScriptParser.IN, 0); }
		public ForeachStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_foreachStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterForeachStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitForeachStatement(this);
		}
	}

	public final ForeachStatementContext foreachStatement() throws RecognitionException {
		ForeachStatementContext _localctx = new ForeachStatementContext(_ctx, getState());
		enterRule(_localctx, 62, RULE_foreachStatement);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(415);
			match(FOREACH);
			setState(416);
			match(BRACKETS);
			setState(417);
			match(ID);
			setState(418);
			_la = _input.LA(1);
			if ( !(_la==T__0 || _la==IN) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(419);
			varName();
			setState(420);
			match(BRACKETE);
			setState(421);
			inBlock();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class WhileStatementContext extends ParserRuleContext {
		public TerminalNode WHILE() { return getToken(BoaScriptParser.WHILE, 0); }
		public TerminalNode BRACKETS() { return getToken(BoaScriptParser.BRACKETS, 0); }
		public TerminalNode BRACKETE() { return getToken(BoaScriptParser.BRACKETE, 0); }
		public InBlockContext inBlock() {
			return getRuleContext(InBlockContext.class,0);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode BOOLEAN() { return getToken(BoaScriptParser.BOOLEAN, 0); }
		public VarNameContext varName() {
			return getRuleContext(VarNameContext.class,0);
		}
		public WhileStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_whileStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterWhileStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitWhileStatement(this);
		}
	}

	public final WhileStatementContext whileStatement() throws RecognitionException {
		WhileStatementContext _localctx = new WhileStatementContext(_ctx, getState());
		enterRule(_localctx, 64, RULE_whileStatement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(423);
			match(WHILE);
			setState(424);
			match(BRACKETS);
			setState(428);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,25,_ctx) ) {
			case 1:
				{
				setState(425);
				expression(0);
				}
				break;
			case 2:
				{
				setState(426);
				match(BOOLEAN);
				}
				break;
			case 3:
				{
				setState(427);
				varName();
				}
				break;
			}
			setState(430);
			match(BRACKETE);
			setState(431);
			inBlock();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DowhileStatementContext extends ParserRuleContext {
		public TerminalNode DO() { return getToken(BoaScriptParser.DO, 0); }
		public InBlockContext inBlock() {
			return getRuleContext(InBlockContext.class,0);
		}
		public TerminalNode WHILE() { return getToken(BoaScriptParser.WHILE, 0); }
		public TerminalNode BRACKETS() { return getToken(BoaScriptParser.BRACKETS, 0); }
		public TerminalNode BRACKETE() { return getToken(BoaScriptParser.BRACKETE, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode BOOLEAN() { return getToken(BoaScriptParser.BOOLEAN, 0); }
		public VarNameContext varName() {
			return getRuleContext(VarNameContext.class,0);
		}
		public DowhileStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_dowhileStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterDowhileStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitDowhileStatement(this);
		}
	}

	public final DowhileStatementContext dowhileStatement() throws RecognitionException {
		DowhileStatementContext _localctx = new DowhileStatementContext(_ctx, getState());
		enterRule(_localctx, 66, RULE_dowhileStatement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(433);
			match(DO);
			setState(434);
			inBlock();
			setState(435);
			match(WHILE);
			setState(436);
			match(BRACKETS);
			setState(440);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,26,_ctx) ) {
			case 1:
				{
				setState(437);
				expression(0);
				}
				break;
			case 2:
				{
				setState(438);
				match(BOOLEAN);
				}
				break;
			case 3:
				{
				setState(439);
				varName();
				}
				break;
			}
			setState(442);
			match(BRACKETE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class IfStatementContext extends ParserRuleContext {
		public TerminalNode IF() { return getToken(BoaScriptParser.IF, 0); }
		public TerminalNode BRACKETS() { return getToken(BoaScriptParser.BRACKETS, 0); }
		public TerminalNode BRACKETE() { return getToken(BoaScriptParser.BRACKETE, 0); }
		public InBlockContext inBlock() {
			return getRuleContext(InBlockContext.class,0);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode BOOLEAN() { return getToken(BoaScriptParser.BOOLEAN, 0); }
		public VarNameContext varName() {
			return getRuleContext(VarNameContext.class,0);
		}
		public ElseifStatementContext elseifStatement() {
			return getRuleContext(ElseifStatementContext.class,0);
		}
		public ElseStatementContext elseStatement() {
			return getRuleContext(ElseStatementContext.class,0);
		}
		public IfStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ifStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterIfStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitIfStatement(this);
		}
	}

	public final IfStatementContext ifStatement() throws RecognitionException {
		IfStatementContext _localctx = new IfStatementContext(_ctx, getState());
		enterRule(_localctx, 68, RULE_ifStatement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(444);
			match(IF);
			setState(445);
			match(BRACKETS);
			setState(449);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,27,_ctx) ) {
			case 1:
				{
				setState(446);
				expression(0);
				}
				break;
			case 2:
				{
				setState(447);
				match(BOOLEAN);
				}
				break;
			case 3:
				{
				setState(448);
				varName();
				}
				break;
			}
			setState(451);
			match(BRACKETE);
			setState(452);
			inBlock();
			setState(455);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ELSEIF:
				{
				setState(453);
				elseifStatement();
				}
				break;
			case ELSE:
				{
				setState(454);
				elseStatement();
				}
				break;
			case EOF:
			case INC:
			case DEC:
			case VAR:
			case CURLYE:
			case END_LINE:
			case FOR:
			case LOOP:
			case FOREACH:
			case WHILE:
			case DO:
			case IF:
			case IMPORT:
			case FUNC:
			case CLASS:
			case RETURN:
			case PRINT:
			case PRINTLINE:
			case WRITE:
			case SHUFFLE:
			case TIME:
			case TURTLE:
			case ID:
				break;
			default:
				break;
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ElseifStatementContext extends ParserRuleContext {
		public TerminalNode ELSEIF() { return getToken(BoaScriptParser.ELSEIF, 0); }
		public TerminalNode BRACKETS() { return getToken(BoaScriptParser.BRACKETS, 0); }
		public TerminalNode BRACKETE() { return getToken(BoaScriptParser.BRACKETE, 0); }
		public InBlockContext inBlock() {
			return getRuleContext(InBlockContext.class,0);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode BOOLEAN() { return getToken(BoaScriptParser.BOOLEAN, 0); }
		public VarNameContext varName() {
			return getRuleContext(VarNameContext.class,0);
		}
		public ElseifStatementContext elseifStatement() {
			return getRuleContext(ElseifStatementContext.class,0);
		}
		public ElseStatementContext elseStatement() {
			return getRuleContext(ElseStatementContext.class,0);
		}
		public ElseifStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_elseifStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterElseifStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitElseifStatement(this);
		}
	}

	public final ElseifStatementContext elseifStatement() throws RecognitionException {
		ElseifStatementContext _localctx = new ElseifStatementContext(_ctx, getState());
		enterRule(_localctx, 70, RULE_elseifStatement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(457);
			match(ELSEIF);
			setState(458);
			match(BRACKETS);
			setState(462);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,29,_ctx) ) {
			case 1:
				{
				setState(459);
				expression(0);
				}
				break;
			case 2:
				{
				setState(460);
				match(BOOLEAN);
				}
				break;
			case 3:
				{
				setState(461);
				varName();
				}
				break;
			}
			setState(464);
			match(BRACKETE);
			setState(465);
			inBlock();
			setState(468);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ELSEIF:
				{
				setState(466);
				elseifStatement();
				}
				break;
			case ELSE:
				{
				setState(467);
				elseStatement();
				}
				break;
			case EOF:
			case INC:
			case DEC:
			case VAR:
			case CURLYE:
			case END_LINE:
			case FOR:
			case LOOP:
			case FOREACH:
			case WHILE:
			case DO:
			case IF:
			case IMPORT:
			case FUNC:
			case CLASS:
			case RETURN:
			case PRINT:
			case PRINTLINE:
			case WRITE:
			case SHUFFLE:
			case TIME:
			case TURTLE:
			case ID:
				break;
			default:
				break;
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ElseStatementContext extends ParserRuleContext {
		public TerminalNode ELSE() { return getToken(BoaScriptParser.ELSE, 0); }
		public InBlockContext inBlock() {
			return getRuleContext(InBlockContext.class,0);
		}
		public ElseStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_elseStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterElseStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitElseStatement(this);
		}
	}

	public final ElseStatementContext elseStatement() throws RecognitionException {
		ElseStatementContext _localctx = new ElseStatementContext(_ctx, getState());
		enterRule(_localctx, 72, RULE_elseStatement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(470);
			match(ELSE);
			setState(471);
			inBlock();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ImportStatementContext extends ParserRuleContext {
		public TerminalNode IMPORT() { return getToken(BoaScriptParser.IMPORT, 0); }
		public TerminalNode ID() { return getToken(BoaScriptParser.ID, 0); }
		public TerminalNode STRING() { return getToken(BoaScriptParser.STRING, 0); }
		public ImportStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_importStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterImportStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitImportStatement(this);
		}
	}

	public final ImportStatementContext importStatement() throws RecognitionException {
		ImportStatementContext _localctx = new ImportStatementContext(_ctx, getState());
		enterRule(_localctx, 74, RULE_importStatement);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(473);
			match(IMPORT);
			setState(474);
			_la = _input.LA(1);
			if ( !(_la==STRING || _la==ID) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ParameterDefinedContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(BoaScriptParser.ID, 0); }
		public TerminalNode EQUALS() { return getToken(BoaScriptParser.EQUALS, 0); }
		public SimpleExpressionContext simpleExpression() {
			return getRuleContext(SimpleExpressionContext.class,0);
		}
		public ParameterDefinedContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_parameterDefined; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterParameterDefined(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitParameterDefined(this);
		}
	}

	public final ParameterDefinedContext parameterDefined() throws RecognitionException {
		ParameterDefinedContext _localctx = new ParameterDefinedContext(_ctx, getState());
		enterRule(_localctx, 76, RULE_parameterDefined);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(476);
			match(ID);
			setState(477);
			match(EQUALS);
			setState(478);
			simpleExpression();
			setState(480);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==T__1) {
				{
				setState(479);
				match(T__1);
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ParameterContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(BoaScriptParser.ID, 0); }
		public ParameterContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_parameter; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterParameter(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitParameter(this);
		}
	}

	public final ParameterContext parameter() throws RecognitionException {
		ParameterContext _localctx = new ParameterContext(_ctx, getState());
		enterRule(_localctx, 78, RULE_parameter);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(482);
			match(ID);
			setState(484);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==T__1) {
				{
				setState(483);
				match(T__1);
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FunctionStatementContext extends ParserRuleContext {
		public TerminalNode FUNC() { return getToken(BoaScriptParser.FUNC, 0); }
		public TerminalNode ID() { return getToken(BoaScriptParser.ID, 0); }
		public TerminalNode BRACKETS() { return getToken(BoaScriptParser.BRACKETS, 0); }
		public TerminalNode BRACKETE() { return getToken(BoaScriptParser.BRACKETE, 0); }
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public List<ParameterContext> parameter() {
			return getRuleContexts(ParameterContext.class);
		}
		public ParameterContext parameter(int i) {
			return getRuleContext(ParameterContext.class,i);
		}
		public List<ParameterDefinedContext> parameterDefined() {
			return getRuleContexts(ParameterDefinedContext.class);
		}
		public ParameterDefinedContext parameterDefined(int i) {
			return getRuleContext(ParameterDefinedContext.class,i);
		}
		public FunctionStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_functionStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterFunctionStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitFunctionStatement(this);
		}
	}

	public final FunctionStatementContext functionStatement() throws RecognitionException {
		FunctionStatementContext _localctx = new FunctionStatementContext(_ctx, getState());
		enterRule(_localctx, 80, RULE_functionStatement);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(486);
			match(FUNC);
			setState(487);
			match(ID);
			setState(488);
			match(BRACKETS);
			setState(492);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,33,_ctx);
			while ( _alt!=1 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1+1 ) {
					{
					{
					setState(489);
					parameter();
					}
					} 
				}
				setState(494);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,33,_ctx);
			}
			setState(498);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,34,_ctx);
			while ( _alt!=1 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1+1 ) {
					{
					{
					setState(495);
					parameterDefined();
					}
					} 
				}
				setState(500);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,34,_ctx);
			}
			setState(501);
			match(BRACKETE);
			setState(502);
			block();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ClassStatementContext extends ParserRuleContext {
		public TerminalNode CLASS() { return getToken(BoaScriptParser.CLASS, 0); }
		public TerminalNode ID() { return getToken(BoaScriptParser.ID, 0); }
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public ClassStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_classStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterClassStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitClassStatement(this);
		}
	}

	public final ClassStatementContext classStatement() throws RecognitionException {
		ClassStatementContext _localctx = new ClassStatementContext(_ctx, getState());
		enterRule(_localctx, 82, RULE_classStatement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(504);
			match(CLASS);
			setState(505);
			match(ID);
			setState(506);
			block();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ClassInsideCallContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(BoaScriptParser.ID, 0); }
		public VarNameContext varName() {
			return getRuleContext(VarNameContext.class,0);
		}
		public CallingStatementContext callingStatement() {
			return getRuleContext(CallingStatementContext.class,0);
		}
		public ClassInsideCallContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_classInsideCall; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterClassInsideCall(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitClassInsideCall(this);
		}
	}

	public final ClassInsideCallContext classInsideCall() throws RecognitionException {
		ClassInsideCallContext _localctx = new ClassInsideCallContext(_ctx, getState());
		enterRule(_localctx, 84, RULE_classInsideCall);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(508);
			match(ID);
			setState(509);
			match(T__3);
			setState(512);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,35,_ctx) ) {
			case 1:
				{
				setState(510);
				varName();
				}
				break;
			case 2:
				{
				setState(511);
				callingStatement();
				}
				break;
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CallingStatementContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(BoaScriptParser.ID, 0); }
		public TerminalNode BRACKETS() { return getToken(BoaScriptParser.BRACKETS, 0); }
		public TerminalNode BRACKETE() { return getToken(BoaScriptParser.BRACKETE, 0); }
		public List<ParameterContext> parameter() {
			return getRuleContexts(ParameterContext.class);
		}
		public ParameterContext parameter(int i) {
			return getRuleContext(ParameterContext.class,i);
		}
		public CallingStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_callingStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterCallingStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitCallingStatement(this);
		}
	}

	public final CallingStatementContext callingStatement() throws RecognitionException {
		CallingStatementContext _localctx = new CallingStatementContext(_ctx, getState());
		enterRule(_localctx, 86, RULE_callingStatement);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(514);
			match(ID);
			setState(515);
			match(BRACKETS);
			setState(519);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,36,_ctx);
			while ( _alt!=1 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1+1 ) {
					{
					{
					setState(516);
					parameter();
					}
					} 
				}
				setState(521);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,36,_ctx);
			}
			setState(522);
			match(BRACKETE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StringReturnContext extends ParserRuleContext {
		public StringMethodContext stringMethod() {
			return getRuleContext(StringMethodContext.class,0);
		}
		public GetTypeContext getType() {
			return getRuleContext(GetTypeContext.class,0);
		}
		public ReplaceStatementContext replaceStatement() {
			return getRuleContext(ReplaceStatementContext.class,0);
		}
		public ConcatStatementContext concatStatement() {
			return getRuleContext(ConcatStatementContext.class,0);
		}
		public InputStatementContext inputStatement() {
			return getRuleContext(InputStatementContext.class,0);
		}
		public NowTimeMethodContext nowTimeMethod() {
			return getRuleContext(NowTimeMethodContext.class,0);
		}
		public StringReturnContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_stringReturn; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterStringReturn(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitStringReturn(this);
		}
	}

	public final StringReturnContext stringReturn() throws RecognitionException {
		StringReturnContext _localctx = new StringReturnContext(_ctx, getState());
		enterRule(_localctx, 88, RULE_stringReturn);
		try {
			setState(531);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,37,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(524);
				stringMethod();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(525);
				getType();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(526);
				replaceStatement();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(527);
				concatStatement();
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(528);
				inputStatement();
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(529);
				nowTimeMethod();
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(530);
				inputStatement();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class IntReturnContext extends ParserRuleContext {
		public LengthMethodContext lengthMethod() {
			return getRuleContext(LengthMethodContext.class,0);
		}
		public IndexOfStatementContext indexOfStatement() {
			return getRuleContext(IndexOfStatementContext.class,0);
		}
		public MinmaxMethodContext minmaxMethod() {
			return getRuleContext(MinmaxMethodContext.class,0);
		}
		public FindMethodContext findMethod() {
			return getRuleContext(FindMethodContext.class,0);
		}
		public RandomIntMethodContext randomIntMethod() {
			return getRuleContext(RandomIntMethodContext.class,0);
		}
		public IntReturnContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_intReturn; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterIntReturn(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitIntReturn(this);
		}
	}

	public final IntReturnContext intReturn() throws RecognitionException {
		IntReturnContext _localctx = new IntReturnContext(_ctx, getState());
		enterRule(_localctx, 90, RULE_intReturn);
		try {
			setState(538);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,38,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(533);
				lengthMethod();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(534);
				indexOfStatement();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(535);
				minmaxMethod();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(536);
				findMethod();
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(537);
				randomIntMethod();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FloatReturnContext extends ParserRuleContext {
		public PiMethodContext piMethod() {
			return getRuleContext(PiMethodContext.class,0);
		}
		public RandomFloatMethodContext randomFloatMethod() {
			return getRuleContext(RandomFloatMethodContext.class,0);
		}
		public FloatReturnContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_floatReturn; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterFloatReturn(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitFloatReturn(this);
		}
	}

	public final FloatReturnContext floatReturn() throws RecognitionException {
		FloatReturnContext _localctx = new FloatReturnContext(_ctx, getState());
		enterRule(_localctx, 92, RULE_floatReturn);
		try {
			setState(542);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case PI:
				enterOuterAlt(_localctx, 1);
				{
				setState(540);
				piMethod();
				}
				break;
			case RANDOMFLOAT:
				enterOuterAlt(_localctx, 2);
				{
				setState(541);
				randomFloatMethod();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class NumReturnContext extends ParserRuleContext {
		public NumberMethodContext numberMethod() {
			return getRuleContext(NumberMethodContext.class,0);
		}
		public NumListMethodContext numListMethod() {
			return getRuleContext(NumListMethodContext.class,0);
		}
		public NumReturnContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_numReturn; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterNumReturn(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitNumReturn(this);
		}
	}

	public final NumReturnContext numReturn() throws RecognitionException {
		NumReturnContext _localctx = new NumReturnContext(_ctx, getState());
		enterRule(_localctx, 94, RULE_numReturn);
		try {
			setState(546);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,40,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(544);
				numberMethod();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(545);
				numListMethod();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class BoolReturnContext extends ParserRuleContext {
		public ContainsMethodContext containsMethod() {
			return getRuleContext(ContainsMethodContext.class,0);
		}
		public ExistsStatementContext existsStatement() {
			return getRuleContext(ExistsStatementContext.class,0);
		}
		public BoolReturnContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_boolReturn; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterBoolReturn(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitBoolReturn(this);
		}
	}

	public final BoolReturnContext boolReturn() throws RecognitionException {
		BoolReturnContext _localctx = new BoolReturnContext(_ctx, getState());
		enterRule(_localctx, 96, RULE_boolReturn);
		try {
			setState(550);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ID:
				enterOuterAlt(_localctx, 1);
				{
				setState(548);
				containsMethod();
				}
				break;
			case EXISTS:
				enterOuterAlt(_localctx, 2);
				{
				setState(549);
				existsStatement();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AnyReturnContext extends ParserRuleContext {
		public RandomChoiceMethodContext randomChoiceMethod() {
			return getRuleContext(RandomChoiceMethodContext.class,0);
		}
		public AnyReturnContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_anyReturn; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterAnyReturn(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitAnyReturn(this);
		}
	}

	public final AnyReturnContext anyReturn() throws RecognitionException {
		AnyReturnContext _localctx = new AnyReturnContext(_ctx, getState());
		enterRule(_localctx, 98, RULE_anyReturn);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(552);
			randomChoiceMethod();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class VoidReturnContext extends ParserRuleContext {
		public AddMethodContext addMethod() {
			return getRuleContext(AddMethodContext.class,0);
		}
		public ListMethodContext listMethod() {
			return getRuleContext(ListMethodContext.class,0);
		}
		public RemoveMethodContext removeMethod() {
			return getRuleContext(RemoveMethodContext.class,0);
		}
		public RemoveAtMethodContext removeAtMethod() {
			return getRuleContext(RemoveAtMethodContext.class,0);
		}
		public PrintStatementContext printStatement() {
			return getRuleContext(PrintStatementContext.class,0);
		}
		public WriteStatementContext writeStatement() {
			return getRuleContext(WriteStatementContext.class,0);
		}
		public RandomShuffleMethodContext randomShuffleMethod() {
			return getRuleContext(RandomShuffleMethodContext.class,0);
		}
		public SleepMethodContext sleepMethod() {
			return getRuleContext(SleepMethodContext.class,0);
		}
		public TurtleMethodsContext turtleMethods() {
			return getRuleContext(TurtleMethodsContext.class,0);
		}
		public VoidReturnContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_voidReturn; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterVoidReturn(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitVoidReturn(this);
		}
	}

	public final VoidReturnContext voidReturn() throws RecognitionException {
		VoidReturnContext _localctx = new VoidReturnContext(_ctx, getState());
		enterRule(_localctx, 100, RULE_voidReturn);
		try {
			setState(563);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,42,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(554);
				addMethod();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(555);
				listMethod();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(556);
				removeMethod();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(557);
				removeAtMethod();
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(558);
				printStatement();
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(559);
				writeStatement();
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(560);
				randomShuffleMethod();
				}
				break;
			case 8:
				enterOuterAlt(_localctx, 8);
				{
				setState(561);
				sleepMethod();
				}
				break;
			case 9:
				enterOuterAlt(_localctx, 9);
				{
				setState(562);
				turtleMethods();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StringListReturnContext extends ParserRuleContext {
		public SplitStatementContext splitStatement() {
			return getRuleContext(SplitStatementContext.class,0);
		}
		public ReadStatementContext readStatement() {
			return getRuleContext(ReadStatementContext.class,0);
		}
		public StringListReturnContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_stringListReturn; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterStringListReturn(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitStringListReturn(this);
		}
	}

	public final StringListReturnContext stringListReturn() throws RecognitionException {
		StringListReturnContext _localctx = new StringListReturnContext(_ctx, getState());
		enterRule(_localctx, 102, RULE_stringListReturn);
		try {
			setState(567);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case STRING:
			case ID:
				enterOuterAlt(_localctx, 1);
				{
				setState(565);
				splitStatement();
				}
				break;
			case READ:
				enterOuterAlt(_localctx, 2);
				{
				setState(566);
				readStatement();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ReturnStatementContext extends ParserRuleContext {
		public StringReturnContext stringReturn() {
			return getRuleContext(StringReturnContext.class,0);
		}
		public StringListReturnContext stringListReturn() {
			return getRuleContext(StringListReturnContext.class,0);
		}
		public FloatReturnContext floatReturn() {
			return getRuleContext(FloatReturnContext.class,0);
		}
		public IntReturnContext intReturn() {
			return getRuleContext(IntReturnContext.class,0);
		}
		public NumReturnContext numReturn() {
			return getRuleContext(NumReturnContext.class,0);
		}
		public BoolReturnContext boolReturn() {
			return getRuleContext(BoolReturnContext.class,0);
		}
		public AnyReturnContext anyReturn() {
			return getRuleContext(AnyReturnContext.class,0);
		}
		public ReturnStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_returnStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterReturnStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitReturnStatement(this);
		}
	}

	public final ReturnStatementContext returnStatement() throws RecognitionException {
		ReturnStatementContext _localctx = new ReturnStatementContext(_ctx, getState());
		enterRule(_localctx, 104, RULE_returnStatement);
		try {
			setState(576);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,44,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(569);
				stringReturn();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(570);
				stringListReturn();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(571);
				floatReturn();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(572);
				intReturn();
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(573);
				numReturn();
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(574);
				boolReturn();
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(575);
				anyReturn();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TurtleMethodsContext extends ParserRuleContext {
		public XMovementContext xMovement() {
			return getRuleContext(XMovementContext.class,0);
		}
		public YMovementContext yMovement() {
			return getRuleContext(YMovementContext.class,0);
		}
		public PenMethodsContext penMethods() {
			return getRuleContext(PenMethodsContext.class,0);
		}
		public PenSizeMethodContext penSizeMethod() {
			return getRuleContext(PenSizeMethodContext.class,0);
		}
		public PenColorMethodContext penColorMethod() {
			return getRuleContext(PenColorMethodContext.class,0);
		}
		public VisibilityMethodContext visibilityMethod() {
			return getRuleContext(VisibilityMethodContext.class,0);
		}
		public TurtleMethodsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_turtleMethods; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterTurtleMethods(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitTurtleMethods(this);
		}
	}

	public final TurtleMethodsContext turtleMethods() throws RecognitionException {
		TurtleMethodsContext _localctx = new TurtleMethodsContext(_ctx, getState());
		enterRule(_localctx, 106, RULE_turtleMethods);
		try {
			setState(584);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,45,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(578);
				xMovement();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(579);
				yMovement();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(580);
				penMethods();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(581);
				penSizeMethod();
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(582);
				penColorMethod();
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(583);
				visibilityMethod();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class OptionalStringContext extends ParserRuleContext {
		public TerminalNode STRING() { return getToken(BoaScriptParser.STRING, 0); }
		public OptionalStringContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_optionalString; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterOptionalString(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitOptionalString(this);
		}
	}

	public final OptionalStringContext optionalString() throws RecognitionException {
		OptionalStringContext _localctx = new OptionalStringContext(_ctx, getState());
		enterRule(_localctx, 108, RULE_optionalString);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(586);
			match(STRING);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PrintStatementContext extends ParserRuleContext {
		public TerminalNode BRACKETS() { return getToken(BoaScriptParser.BRACKETS, 0); }
		public TerminalNode BRACKETE() { return getToken(BoaScriptParser.BRACKETE, 0); }
		public TerminalNode PRINT() { return getToken(BoaScriptParser.PRINT, 0); }
		public TerminalNode PRINTLINE() { return getToken(BoaScriptParser.PRINTLINE, 0); }
		public ReturnStatementContext returnStatement() {
			return getRuleContext(ReturnStatementContext.class,0);
		}
		public AllDataContext allData() {
			return getRuleContext(AllDataContext.class,0);
		}
		public VarNameContext varName() {
			return getRuleContext(VarNameContext.class,0);
		}
		public PrintStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_printStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterPrintStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitPrintStatement(this);
		}
	}

	public final PrintStatementContext printStatement() throws RecognitionException {
		PrintStatementContext _localctx = new PrintStatementContext(_ctx, getState());
		enterRule(_localctx, 110, RULE_printStatement);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(588);
			_la = _input.LA(1);
			if ( !(_la==PRINT || _la==PRINTLINE) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(589);
			match(BRACKETS);
			setState(594);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,46,_ctx) ) {
			case 1:
				{
				setState(590);
				returnStatement();
				}
				break;
			case 2:
				{
				setState(591);
				allData();
				}
				break;
			case 3:
				{
				setState(592);
				varName();
				}
				break;
			case 4:
				{
				}
				break;
			}
			setState(596);
			match(BRACKETE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class InputStatementContext extends ParserRuleContext {
		public TerminalNode BRACKETS() { return getToken(BoaScriptParser.BRACKETS, 0); }
		public TerminalNode BRACKETE() { return getToken(BoaScriptParser.BRACKETE, 0); }
		public TerminalNode INPUT() { return getToken(BoaScriptParser.INPUT, 0); }
		public TerminalNode INPUTLINE() { return getToken(BoaScriptParser.INPUTLINE, 0); }
		public OnlyStringContext onlyString() {
			return getRuleContext(OnlyStringContext.class,0);
		}
		public InputStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_inputStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterInputStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitInputStatement(this);
		}
	}

	public final InputStatementContext inputStatement() throws RecognitionException {
		InputStatementContext _localctx = new InputStatementContext(_ctx, getState());
		enterRule(_localctx, 112, RULE_inputStatement);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(598);
			_la = _input.LA(1);
			if ( !(_la==INPUT || _la==INPUTLINE) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(599);
			match(BRACKETS);
			setState(602);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case STRING:
			case ID:
				{
				setState(600);
				onlyString();
				}
				break;
			case BRACKETE:
				{
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(604);
			match(BRACKETE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExistsStatementContext extends ParserRuleContext {
		public TerminalNode EXISTS() { return getToken(BoaScriptParser.EXISTS, 0); }
		public TerminalNode BRACKETS() { return getToken(BoaScriptParser.BRACKETS, 0); }
		public TerminalNode BRACKETE() { return getToken(BoaScriptParser.BRACKETE, 0); }
		public OnlyStringContext onlyString() {
			return getRuleContext(OnlyStringContext.class,0);
		}
		public ExistsStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_existsStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterExistsStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitExistsStatement(this);
		}
	}

	public final ExistsStatementContext existsStatement() throws RecognitionException {
		ExistsStatementContext _localctx = new ExistsStatementContext(_ctx, getState());
		enterRule(_localctx, 114, RULE_existsStatement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(606);
			match(EXISTS);
			setState(607);
			match(BRACKETS);
			{
			setState(608);
			onlyString();
			}
			setState(609);
			match(BRACKETE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class WriteStatementContext extends ParserRuleContext {
		public TerminalNode WRITE() { return getToken(BoaScriptParser.WRITE, 0); }
		public TerminalNode BRACKETS() { return getToken(BoaScriptParser.BRACKETS, 0); }
		public VarNameContext varName() {
			return getRuleContext(VarNameContext.class,0);
		}
		public TerminalNode BRACKETE() { return getToken(BoaScriptParser.BRACKETE, 0); }
		public OnlyStringContext onlyString() {
			return getRuleContext(OnlyStringContext.class,0);
		}
		public OptionalStringContext optionalString() {
			return getRuleContext(OptionalStringContext.class,0);
		}
		public WriteStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_writeStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterWriteStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitWriteStatement(this);
		}
	}

	public final WriteStatementContext writeStatement() throws RecognitionException {
		WriteStatementContext _localctx = new WriteStatementContext(_ctx, getState());
		enterRule(_localctx, 116, RULE_writeStatement);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(611);
			match(WRITE);
			setState(612);
			match(BRACKETS);
			{
			setState(613);
			onlyString();
			}
			setState(614);
			match(T__1);
			setState(615);
			varName();
			setState(618);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==T__1) {
				{
				setState(616);
				match(T__1);
				setState(617);
				optionalString();
				}
			}

			setState(620);
			match(BRACKETE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ReadStatementContext extends ParserRuleContext {
		public TerminalNode READ() { return getToken(BoaScriptParser.READ, 0); }
		public TerminalNode BRACKETS() { return getToken(BoaScriptParser.BRACKETS, 0); }
		public TerminalNode BRACKETE() { return getToken(BoaScriptParser.BRACKETE, 0); }
		public OnlyStringContext onlyString() {
			return getRuleContext(OnlyStringContext.class,0);
		}
		public OptionalStringContext optionalString() {
			return getRuleContext(OptionalStringContext.class,0);
		}
		public ReadStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_readStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterReadStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitReadStatement(this);
		}
	}

	public final ReadStatementContext readStatement() throws RecognitionException {
		ReadStatementContext _localctx = new ReadStatementContext(_ctx, getState());
		enterRule(_localctx, 118, RULE_readStatement);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(622);
			match(READ);
			setState(623);
			match(BRACKETS);
			{
			setState(624);
			onlyString();
			}
			setState(627);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==T__1) {
				{
				setState(625);
				match(T__1);
				setState(626);
				optionalString();
				}
			}

			setState(629);
			match(BRACKETE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ParseContext extends ParserRuleContext {
		public TerminalNode BRACKETS() { return getToken(BoaScriptParser.BRACKETS, 0); }
		public TerminalNode BRACKETE() { return getToken(BoaScriptParser.BRACKETE, 0); }
		public TerminalNode BOOLEAN_TYPE() { return getToken(BoaScriptParser.BOOLEAN_TYPE, 0); }
		public TerminalNode INT_TYPE() { return getToken(BoaScriptParser.INT_TYPE, 0); }
		public TerminalNode FLOAT_TYPE() { return getToken(BoaScriptParser.FLOAT_TYPE, 0); }
		public TerminalNode STRING_TYPE() { return getToken(BoaScriptParser.STRING_TYPE, 0); }
		public AllDataContext allData() {
			return getRuleContext(AllDataContext.class,0);
		}
		public VarNameContext varName() {
			return getRuleContext(VarNameContext.class,0);
		}
		public ParseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_parse; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterParse(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitParse(this);
		}
	}

	public final ParseContext parse() throws RecognitionException {
		ParseContext _localctx = new ParseContext(_ctx, getState());
		enterRule(_localctx, 120, RULE_parse);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(631);
			_la = _input.LA(1);
			if ( !(((((_la - 98)) & ~0x3f) == 0 && ((1L << (_la - 98)) & 15L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(632);
			match(BRACKETS);
			setState(635);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,50,_ctx) ) {
			case 1:
				{
				setState(633);
				allData();
				}
				break;
			case 2:
				{
				setState(634);
				varName();
				}
				break;
			}
			setState(637);
			match(BRACKETE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class GetTypeContext extends ParserRuleContext {
		public TerminalNode TYPEOF() { return getToken(BoaScriptParser.TYPEOF, 0); }
		public TerminalNode BRACKETS() { return getToken(BoaScriptParser.BRACKETS, 0); }
		public SimpleExpressionContext simpleExpression() {
			return getRuleContext(SimpleExpressionContext.class,0);
		}
		public TerminalNode BRACKETE() { return getToken(BoaScriptParser.BRACKETE, 0); }
		public GetTypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_getType; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterGetType(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitGetType(this);
		}
	}

	public final GetTypeContext getType() throws RecognitionException {
		GetTypeContext _localctx = new GetTypeContext(_ctx, getState());
		enterRule(_localctx, 122, RULE_getType);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(639);
			match(TYPEOF);
			setState(640);
			match(BRACKETS);
			setState(641);
			simpleExpression();
			setState(642);
			match(BRACKETE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class OnlyStringContext extends ParserRuleContext {
		public TerminalNode STRING() { return getToken(BoaScriptParser.STRING, 0); }
		public VarNameContext varName() {
			return getRuleContext(VarNameContext.class,0);
		}
		public OnlyStringContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_onlyString; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterOnlyString(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitOnlyString(this);
		}
	}

	public final OnlyStringContext onlyString() throws RecognitionException {
		OnlyStringContext _localctx = new OnlyStringContext(_ctx, getState());
		enterRule(_localctx, 124, RULE_onlyString);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(646);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case STRING:
				{
				setState(644);
				match(STRING);
				}
				break;
			case ID:
				{
				setState(645);
				varName();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StringMethodContext extends ParserRuleContext {
		public OnlyStringContext onlyString() {
			return getRuleContext(OnlyStringContext.class,0);
		}
		public TerminalNode LENGTH() { return getToken(BoaScriptParser.LENGTH, 0); }
		public TerminalNode UPPER() { return getToken(BoaScriptParser.UPPER, 0); }
		public TerminalNode LOWER() { return getToken(BoaScriptParser.LOWER, 0); }
		public StringMethodContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_stringMethod; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterStringMethod(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitStringMethod(this);
		}
	}

	public final StringMethodContext stringMethod() throws RecognitionException {
		StringMethodContext _localctx = new StringMethodContext(_ctx, getState());
		enterRule(_localctx, 126, RULE_stringMethod);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(648);
			onlyString();
			setState(649);
			match(T__3);
			setState(650);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 7205759403792793600L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SplitStatementContext extends ParserRuleContext {
		public OnlyStringContext onlyString() {
			return getRuleContext(OnlyStringContext.class,0);
		}
		public TerminalNode SPLIT() { return getToken(BoaScriptParser.SPLIT, 0); }
		public TerminalNode BRACKETS() { return getToken(BoaScriptParser.BRACKETS, 0); }
		public TerminalNode CHAR() { return getToken(BoaScriptParser.CHAR, 0); }
		public TerminalNode BRACKETE() { return getToken(BoaScriptParser.BRACKETE, 0); }
		public SplitStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_splitStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterSplitStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitSplitStatement(this);
		}
	}

	public final SplitStatementContext splitStatement() throws RecognitionException {
		SplitStatementContext _localctx = new SplitStatementContext(_ctx, getState());
		enterRule(_localctx, 128, RULE_splitStatement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(652);
			onlyString();
			setState(653);
			match(T__3);
			setState(654);
			match(SPLIT);
			setState(655);
			match(BRACKETS);
			setState(656);
			match(CHAR);
			setState(657);
			match(BRACKETE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ReplaceStatementContext extends ParserRuleContext {
		public OnlyStringContext onlyString() {
			return getRuleContext(OnlyStringContext.class,0);
		}
		public TerminalNode REPLACE() { return getToken(BoaScriptParser.REPLACE, 0); }
		public TerminalNode BRACKETS() { return getToken(BoaScriptParser.BRACKETS, 0); }
		public List<TerminalNode> STRING() { return getTokens(BoaScriptParser.STRING); }
		public TerminalNode STRING(int i) {
			return getToken(BoaScriptParser.STRING, i);
		}
		public TerminalNode BRACKETE() { return getToken(BoaScriptParser.BRACKETE, 0); }
		public ReplaceStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_replaceStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterReplaceStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitReplaceStatement(this);
		}
	}

	public final ReplaceStatementContext replaceStatement() throws RecognitionException {
		ReplaceStatementContext _localctx = new ReplaceStatementContext(_ctx, getState());
		enterRule(_localctx, 130, RULE_replaceStatement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(659);
			onlyString();
			setState(660);
			match(T__3);
			setState(661);
			match(REPLACE);
			setState(662);
			match(BRACKETS);
			setState(663);
			match(STRING);
			setState(664);
			match(T__1);
			setState(665);
			match(STRING);
			setState(666);
			match(BRACKETE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ContainsStatementContext extends ParserRuleContext {
		public OnlyStringContext onlyString() {
			return getRuleContext(OnlyStringContext.class,0);
		}
		public TerminalNode CONTAINS() { return getToken(BoaScriptParser.CONTAINS, 0); }
		public TerminalNode BRACKETS() { return getToken(BoaScriptParser.BRACKETS, 0); }
		public TerminalNode STRING() { return getToken(BoaScriptParser.STRING, 0); }
		public TerminalNode BRACKETE() { return getToken(BoaScriptParser.BRACKETE, 0); }
		public ContainsStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_containsStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterContainsStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitContainsStatement(this);
		}
	}

	public final ContainsStatementContext containsStatement() throws RecognitionException {
		ContainsStatementContext _localctx = new ContainsStatementContext(_ctx, getState());
		enterRule(_localctx, 132, RULE_containsStatement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(668);
			onlyString();
			setState(669);
			match(T__3);
			setState(670);
			match(CONTAINS);
			setState(671);
			match(BRACKETS);
			setState(672);
			match(STRING);
			setState(673);
			match(BRACKETE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class IndexOfStatementContext extends ParserRuleContext {
		public OnlyStringContext onlyString() {
			return getRuleContext(OnlyStringContext.class,0);
		}
		public TerminalNode INDEXOF() { return getToken(BoaScriptParser.INDEXOF, 0); }
		public TerminalNode BRACKETS() { return getToken(BoaScriptParser.BRACKETS, 0); }
		public TerminalNode CHAR() { return getToken(BoaScriptParser.CHAR, 0); }
		public TerminalNode BRACKETE() { return getToken(BoaScriptParser.BRACKETE, 0); }
		public IndexOfStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_indexOfStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterIndexOfStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitIndexOfStatement(this);
		}
	}

	public final IndexOfStatementContext indexOfStatement() throws RecognitionException {
		IndexOfStatementContext _localctx = new IndexOfStatementContext(_ctx, getState());
		enterRule(_localctx, 134, RULE_indexOfStatement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(675);
			onlyString();
			setState(676);
			match(T__3);
			setState(677);
			match(INDEXOF);
			setState(678);
			match(BRACKETS);
			setState(679);
			match(CHAR);
			setState(680);
			match(BRACKETE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ConcatStatementContext extends ParserRuleContext {
		public TerminalNode CONCAT() { return getToken(BoaScriptParser.CONCAT, 0); }
		public TerminalNode BRACKETS() { return getToken(BoaScriptParser.BRACKETS, 0); }
		public TerminalNode BRACKETE() { return getToken(BoaScriptParser.BRACKETE, 0); }
		public List<OnlyStringContext> onlyString() {
			return getRuleContexts(OnlyStringContext.class);
		}
		public OnlyStringContext onlyString(int i) {
			return getRuleContext(OnlyStringContext.class,i);
		}
		public ConcatStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_concatStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterConcatStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitConcatStatement(this);
		}
	}

	public final ConcatStatementContext concatStatement() throws RecognitionException {
		ConcatStatementContext _localctx = new ConcatStatementContext(_ctx, getState());
		enterRule(_localctx, 136, RULE_concatStatement);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(682);
			match(CONCAT);
			setState(683);
			match(BRACKETS);
			setState(687);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==STRING || _la==ID) {
				{
				{
				setState(684);
				onlyString();
				}
				}
				setState(689);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(690);
			match(BRACKETE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PotentialIntContext extends ParserRuleContext {
		public TerminalNode INT() { return getToken(BoaScriptParser.INT, 0); }
		public VarNameContext varName() {
			return getRuleContext(VarNameContext.class,0);
		}
		public PotentialIntContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_potentialInt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterPotentialInt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitPotentialInt(this);
		}
	}

	public final PotentialIntContext potentialInt() throws RecognitionException {
		PotentialIntContext _localctx = new PotentialIntContext(_ctx, getState());
		enterRule(_localctx, 138, RULE_potentialInt);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(694);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case INT:
				{
				setState(692);
				match(INT);
				}
				break;
			case ID:
				{
				setState(693);
				varName();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PotentialFloatContext extends ParserRuleContext {
		public TerminalNode FLOAT() { return getToken(BoaScriptParser.FLOAT, 0); }
		public VarNameContext varName() {
			return getRuleContext(VarNameContext.class,0);
		}
		public PotentialFloatContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_potentialFloat; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterPotentialFloat(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitPotentialFloat(this);
		}
	}

	public final PotentialFloatContext potentialFloat() throws RecognitionException {
		PotentialFloatContext _localctx = new PotentialFloatContext(_ctx, getState());
		enterRule(_localctx, 140, RULE_potentialFloat);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(698);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case FLOAT:
				{
				setState(696);
				match(FLOAT);
				}
				break;
			case ID:
				{
				setState(697);
				varName();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PotentialNumContext extends ParserRuleContext {
		public TerminalNode INT() { return getToken(BoaScriptParser.INT, 0); }
		public TerminalNode FLOAT() { return getToken(BoaScriptParser.FLOAT, 0); }
		public VarNameContext varName() {
			return getRuleContext(VarNameContext.class,0);
		}
		public PotentialNumContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_potentialNum; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterPotentialNum(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitPotentialNum(this);
		}
	}

	public final PotentialNumContext potentialNum() throws RecognitionException {
		PotentialNumContext _localctx = new PotentialNumContext(_ctx, getState());
		enterRule(_localctx, 142, RULE_potentialNum);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(703);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case INT:
				{
				setState(700);
				match(INT);
				}
				break;
			case FLOAT:
				{
				setState(701);
				match(FLOAT);
				}
				break;
			case ID:
				{
				setState(702);
				varName();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class NumberMethodContext extends ParserRuleContext {
		public PotentialNumContext potentialNum() {
			return getRuleContext(PotentialNumContext.class,0);
		}
		public TerminalNode BRACKETS() { return getToken(BoaScriptParser.BRACKETS, 0); }
		public TerminalNode BRACKETE() { return getToken(BoaScriptParser.BRACKETE, 0); }
		public TerminalNode ABS() { return getToken(BoaScriptParser.ABS, 0); }
		public TerminalNode POWM() { return getToken(BoaScriptParser.POWM, 0); }
		public TerminalNode SQRT() { return getToken(BoaScriptParser.SQRT, 0); }
		public TerminalNode ROUND() { return getToken(BoaScriptParser.ROUND, 0); }
		public PotentialIntContext potentialInt() {
			return getRuleContext(PotentialIntContext.class,0);
		}
		public NumberMethodContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_numberMethod; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterNumberMethod(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitNumberMethod(this);
		}
	}

	public final NumberMethodContext numberMethod() throws RecognitionException {
		NumberMethodContext _localctx = new NumberMethodContext(_ctx, getState());
		enterRule(_localctx, 144, RULE_numberMethod);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(705);
			potentialNum();
			setState(706);
			match(T__3);
			setState(707);
			_la = _input.LA(1);
			if ( !(((((_la - 65)) & ~0x3f) == 0 && ((1L << (_la - 65)) & 15L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(708);
			match(BRACKETS);
			setState(710);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==INT || _la==ID) {
				{
				setState(709);
				potentialInt();
				}
			}

			setState(712);
			match(BRACKETE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class MinmaxMethodContext extends ParserRuleContext {
		public TerminalNode BRACKETS() { return getToken(BoaScriptParser.BRACKETS, 0); }
		public List<PotentialNumContext> potentialNum() {
			return getRuleContexts(PotentialNumContext.class);
		}
		public PotentialNumContext potentialNum(int i) {
			return getRuleContext(PotentialNumContext.class,i);
		}
		public TerminalNode BRACKETE() { return getToken(BoaScriptParser.BRACKETE, 0); }
		public TerminalNode MAX() { return getToken(BoaScriptParser.MAX, 0); }
		public TerminalNode MIN() { return getToken(BoaScriptParser.MIN, 0); }
		public MinmaxMethodContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_minmaxMethod; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterMinmaxMethod(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitMinmaxMethod(this);
		}
	}

	public final MinmaxMethodContext minmaxMethod() throws RecognitionException {
		MinmaxMethodContext _localctx = new MinmaxMethodContext(_ctx, getState());
		enterRule(_localctx, 146, RULE_minmaxMethod);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(714);
			_la = _input.LA(1);
			if ( !(_la==MAX || _la==MIN) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(715);
			match(BRACKETS);
			setState(716);
			potentialNum();
			setState(717);
			match(T__1);
			setState(718);
			potentialNum();
			setState(719);
			match(BRACKETE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PiMethodContext extends ParserRuleContext {
		public TerminalNode PI() { return getToken(BoaScriptParser.PI, 0); }
		public TerminalNode BRACKETS() { return getToken(BoaScriptParser.BRACKETS, 0); }
		public TerminalNode BRACKETE() { return getToken(BoaScriptParser.BRACKETE, 0); }
		public PiMethodContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_piMethod; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterPiMethod(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitPiMethod(this);
		}
	}

	public final PiMethodContext piMethod() throws RecognitionException {
		PiMethodContext _localctx = new PiMethodContext(_ctx, getState());
		enterRule(_localctx, 148, RULE_piMethod);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(721);
			match(PI);
			setState(722);
			match(BRACKETS);
			setState(723);
			match(BRACKETE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class OnlyListContext extends ParserRuleContext {
		public VarNameContext varName() {
			return getRuleContext(VarNameContext.class,0);
		}
		public OnlyListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_onlyList; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterOnlyList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitOnlyList(this);
		}
	}

	public final OnlyListContext onlyList() throws RecognitionException {
		OnlyListContext _localctx = new OnlyListContext(_ctx, getState());
		enterRule(_localctx, 150, RULE_onlyList);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(725);
			varName();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PotentialDataContext extends ParserRuleContext {
		public VarNameContext varName() {
			return getRuleContext(VarNameContext.class,0);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public PotentialDataContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_potentialData; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterPotentialData(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitPotentialData(this);
		}
	}

	public final PotentialDataContext potentialData() throws RecognitionException {
		PotentialDataContext _localctx = new PotentialDataContext(_ctx, getState());
		enterRule(_localctx, 152, RULE_potentialData);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(729);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,57,_ctx) ) {
			case 1:
				{
				setState(727);
				varName();
				}
				break;
			case 2:
				{
				setState(728);
				expression(0);
				}
				break;
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class LengthMethodContext extends ParserRuleContext {
		public OnlyListContext onlyList() {
			return getRuleContext(OnlyListContext.class,0);
		}
		public TerminalNode LENGTH() { return getToken(BoaScriptParser.LENGTH, 0); }
		public LengthMethodContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_lengthMethod; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterLengthMethod(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitLengthMethod(this);
		}
	}

	public final LengthMethodContext lengthMethod() throws RecognitionException {
		LengthMethodContext _localctx = new LengthMethodContext(_ctx, getState());
		enterRule(_localctx, 154, RULE_lengthMethod);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(731);
			onlyList();
			setState(732);
			match(T__3);
			setState(733);
			match(LENGTH);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ListMethodContext extends ParserRuleContext {
		public OnlyListContext onlyList() {
			return getRuleContext(OnlyListContext.class,0);
		}
		public TerminalNode CLEAR() { return getToken(BoaScriptParser.CLEAR, 0); }
		public TerminalNode SORT() { return getToken(BoaScriptParser.SORT, 0); }
		public ListMethodContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_listMethod; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterListMethod(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitListMethod(this);
		}
	}

	public final ListMethodContext listMethod() throws RecognitionException {
		ListMethodContext _localctx = new ListMethodContext(_ctx, getState());
		enterRule(_localctx, 156, RULE_listMethod);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(735);
			onlyList();
			setState(736);
			match(T__3);
			setState(737);
			_la = _input.LA(1);
			if ( !(_la==CLEAR || _la==SORT) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class NumListMethodContext extends ParserRuleContext {
		public OnlyListContext onlyList() {
			return getRuleContext(OnlyListContext.class,0);
		}
		public TerminalNode MAX() { return getToken(BoaScriptParser.MAX, 0); }
		public TerminalNode MIN() { return getToken(BoaScriptParser.MIN, 0); }
		public NumListMethodContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_numListMethod; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterNumListMethod(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitNumListMethod(this);
		}
	}

	public final NumListMethodContext numListMethod() throws RecognitionException {
		NumListMethodContext _localctx = new NumListMethodContext(_ctx, getState());
		enterRule(_localctx, 158, RULE_numListMethod);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(739);
			onlyList();
			setState(740);
			match(T__3);
			setState(741);
			_la = _input.LA(1);
			if ( !(_la==MAX || _la==MIN) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AddMethodContext extends ParserRuleContext {
		public OnlyListContext onlyList() {
			return getRuleContext(OnlyListContext.class,0);
		}
		public TerminalNode ADD() { return getToken(BoaScriptParser.ADD, 0); }
		public TerminalNode BRACKETS() { return getToken(BoaScriptParser.BRACKETS, 0); }
		public PotentialDataContext potentialData() {
			return getRuleContext(PotentialDataContext.class,0);
		}
		public TerminalNode BRACKETE() { return getToken(BoaScriptParser.BRACKETE, 0); }
		public AddMethodContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_addMethod; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterAddMethod(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitAddMethod(this);
		}
	}

	public final AddMethodContext addMethod() throws RecognitionException {
		AddMethodContext _localctx = new AddMethodContext(_ctx, getState());
		enterRule(_localctx, 160, RULE_addMethod);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(743);
			onlyList();
			setState(744);
			match(T__3);
			setState(745);
			match(ADD);
			setState(746);
			match(BRACKETS);
			setState(747);
			potentialData();
			setState(748);
			match(BRACKETE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ContainsMethodContext extends ParserRuleContext {
		public OnlyListContext onlyList() {
			return getRuleContext(OnlyListContext.class,0);
		}
		public TerminalNode CONTAINS() { return getToken(BoaScriptParser.CONTAINS, 0); }
		public TerminalNode BRACKETS() { return getToken(BoaScriptParser.BRACKETS, 0); }
		public PotentialDataContext potentialData() {
			return getRuleContext(PotentialDataContext.class,0);
		}
		public TerminalNode BRACKETE() { return getToken(BoaScriptParser.BRACKETE, 0); }
		public ContainsMethodContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_containsMethod; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterContainsMethod(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitContainsMethod(this);
		}
	}

	public final ContainsMethodContext containsMethod() throws RecognitionException {
		ContainsMethodContext _localctx = new ContainsMethodContext(_ctx, getState());
		enterRule(_localctx, 162, RULE_containsMethod);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(750);
			onlyList();
			setState(751);
			match(T__3);
			setState(752);
			match(CONTAINS);
			setState(753);
			match(BRACKETS);
			setState(754);
			potentialData();
			setState(755);
			match(BRACKETE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FindMethodContext extends ParserRuleContext {
		public OnlyListContext onlyList() {
			return getRuleContext(OnlyListContext.class,0);
		}
		public TerminalNode FIND() { return getToken(BoaScriptParser.FIND, 0); }
		public TerminalNode BRACKETS() { return getToken(BoaScriptParser.BRACKETS, 0); }
		public PotentialDataContext potentialData() {
			return getRuleContext(PotentialDataContext.class,0);
		}
		public TerminalNode BRACKETE() { return getToken(BoaScriptParser.BRACKETE, 0); }
		public FindMethodContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_findMethod; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterFindMethod(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitFindMethod(this);
		}
	}

	public final FindMethodContext findMethod() throws RecognitionException {
		FindMethodContext _localctx = new FindMethodContext(_ctx, getState());
		enterRule(_localctx, 164, RULE_findMethod);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(757);
			onlyList();
			setState(758);
			match(T__3);
			setState(759);
			match(FIND);
			setState(760);
			match(BRACKETS);
			setState(761);
			potentialData();
			setState(762);
			match(BRACKETE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class RemoveMethodContext extends ParserRuleContext {
		public OnlyListContext onlyList() {
			return getRuleContext(OnlyListContext.class,0);
		}
		public TerminalNode REMOVE() { return getToken(BoaScriptParser.REMOVE, 0); }
		public TerminalNode BRACKETS() { return getToken(BoaScriptParser.BRACKETS, 0); }
		public PotentialDataContext potentialData() {
			return getRuleContext(PotentialDataContext.class,0);
		}
		public TerminalNode BRACKETE() { return getToken(BoaScriptParser.BRACKETE, 0); }
		public RemoveMethodContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_removeMethod; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterRemoveMethod(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitRemoveMethod(this);
		}
	}

	public final RemoveMethodContext removeMethod() throws RecognitionException {
		RemoveMethodContext _localctx = new RemoveMethodContext(_ctx, getState());
		enterRule(_localctx, 166, RULE_removeMethod);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(764);
			onlyList();
			setState(765);
			match(T__3);
			setState(766);
			match(REMOVE);
			setState(767);
			match(BRACKETS);
			setState(768);
			potentialData();
			setState(769);
			match(BRACKETE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class RemoveAtMethodContext extends ParserRuleContext {
		public OnlyListContext onlyList() {
			return getRuleContext(OnlyListContext.class,0);
		}
		public TerminalNode REMOVEAT() { return getToken(BoaScriptParser.REMOVEAT, 0); }
		public TerminalNode BRACKETS() { return getToken(BoaScriptParser.BRACKETS, 0); }
		public PotentialIntContext potentialInt() {
			return getRuleContext(PotentialIntContext.class,0);
		}
		public TerminalNode BRACKETE() { return getToken(BoaScriptParser.BRACKETE, 0); }
		public RemoveAtMethodContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_removeAtMethod; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterRemoveAtMethod(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitRemoveAtMethod(this);
		}
	}

	public final RemoveAtMethodContext removeAtMethod() throws RecognitionException {
		RemoveAtMethodContext _localctx = new RemoveAtMethodContext(_ctx, getState());
		enterRule(_localctx, 168, RULE_removeAtMethod);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(771);
			onlyList();
			setState(772);
			match(T__3);
			setState(773);
			match(REMOVEAT);
			setState(774);
			match(BRACKETS);
			setState(775);
			potentialInt();
			setState(776);
			match(BRACKETE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class RandomChoiceMethodContext extends ParserRuleContext {
		public TerminalNode RANDOMCHOICE() { return getToken(BoaScriptParser.RANDOMCHOICE, 0); }
		public TerminalNode BRACKETS() { return getToken(BoaScriptParser.BRACKETS, 0); }
		public VarNameContext varName() {
			return getRuleContext(VarNameContext.class,0);
		}
		public TerminalNode BRACKETE() { return getToken(BoaScriptParser.BRACKETE, 0); }
		public RandomChoiceMethodContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_randomChoiceMethod; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterRandomChoiceMethod(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitRandomChoiceMethod(this);
		}
	}

	public final RandomChoiceMethodContext randomChoiceMethod() throws RecognitionException {
		RandomChoiceMethodContext _localctx = new RandomChoiceMethodContext(_ctx, getState());
		enterRule(_localctx, 170, RULE_randomChoiceMethod);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(778);
			match(RANDOMCHOICE);
			setState(779);
			match(BRACKETS);
			setState(780);
			varName();
			setState(781);
			match(BRACKETE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class RandomShuffleMethodContext extends ParserRuleContext {
		public TerminalNode SHUFFLE() { return getToken(BoaScriptParser.SHUFFLE, 0); }
		public TerminalNode BRACKETS() { return getToken(BoaScriptParser.BRACKETS, 0); }
		public VarNameContext varName() {
			return getRuleContext(VarNameContext.class,0);
		}
		public TerminalNode BRACKETE() { return getToken(BoaScriptParser.BRACKETE, 0); }
		public RandomShuffleMethodContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_randomShuffleMethod; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterRandomShuffleMethod(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitRandomShuffleMethod(this);
		}
	}

	public final RandomShuffleMethodContext randomShuffleMethod() throws RecognitionException {
		RandomShuffleMethodContext _localctx = new RandomShuffleMethodContext(_ctx, getState());
		enterRule(_localctx, 172, RULE_randomShuffleMethod);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(783);
			match(SHUFFLE);
			setState(784);
			match(BRACKETS);
			setState(785);
			varName();
			setState(786);
			match(BRACKETE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class RandomIntMethodContext extends ParserRuleContext {
		public TerminalNode RANDOMINT() { return getToken(BoaScriptParser.RANDOMINT, 0); }
		public TerminalNode BRACKETS() { return getToken(BoaScriptParser.BRACKETS, 0); }
		public List<PotentialIntContext> potentialInt() {
			return getRuleContexts(PotentialIntContext.class);
		}
		public PotentialIntContext potentialInt(int i) {
			return getRuleContext(PotentialIntContext.class,i);
		}
		public TerminalNode BRACKETE() { return getToken(BoaScriptParser.BRACKETE, 0); }
		public RandomIntMethodContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_randomIntMethod; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterRandomIntMethod(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitRandomIntMethod(this);
		}
	}

	public final RandomIntMethodContext randomIntMethod() throws RecognitionException {
		RandomIntMethodContext _localctx = new RandomIntMethodContext(_ctx, getState());
		enterRule(_localctx, 174, RULE_randomIntMethod);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(788);
			match(RANDOMINT);
			setState(789);
			match(BRACKETS);
			setState(790);
			potentialInt();
			setState(791);
			match(T__1);
			setState(792);
			potentialInt();
			setState(793);
			match(BRACKETE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class RandomFloatMethodContext extends ParserRuleContext {
		public TerminalNode RANDOMFLOAT() { return getToken(BoaScriptParser.RANDOMFLOAT, 0); }
		public TerminalNode BRACKETS() { return getToken(BoaScriptParser.BRACKETS, 0); }
		public List<PotentialNumContext> potentialNum() {
			return getRuleContexts(PotentialNumContext.class);
		}
		public PotentialNumContext potentialNum(int i) {
			return getRuleContext(PotentialNumContext.class,i);
		}
		public TerminalNode BRACKETE() { return getToken(BoaScriptParser.BRACKETE, 0); }
		public RandomFloatMethodContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_randomFloatMethod; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterRandomFloatMethod(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitRandomFloatMethod(this);
		}
	}

	public final RandomFloatMethodContext randomFloatMethod() throws RecognitionException {
		RandomFloatMethodContext _localctx = new RandomFloatMethodContext(_ctx, getState());
		enterRule(_localctx, 176, RULE_randomFloatMethod);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(795);
			match(RANDOMFLOAT);
			setState(796);
			match(BRACKETS);
			setState(797);
			potentialNum();
			setState(798);
			match(T__1);
			setState(799);
			potentialNum();
			setState(800);
			match(BRACKETE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class NowTimeMethodContext extends ParserRuleContext {
		public TerminalNode TIME() { return getToken(BoaScriptParser.TIME, 0); }
		public TerminalNode NOW() { return getToken(BoaScriptParser.NOW, 0); }
		public NowTimeMethodContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_nowTimeMethod; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterNowTimeMethod(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitNowTimeMethod(this);
		}
	}

	public final NowTimeMethodContext nowTimeMethod() throws RecognitionException {
		NowTimeMethodContext _localctx = new NowTimeMethodContext(_ctx, getState());
		enterRule(_localctx, 178, RULE_nowTimeMethod);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(802);
			match(TIME);
			setState(803);
			match(T__3);
			setState(804);
			match(NOW);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SleepMethodContext extends ParserRuleContext {
		public TerminalNode TIME() { return getToken(BoaScriptParser.TIME, 0); }
		public TerminalNode SLEEP() { return getToken(BoaScriptParser.SLEEP, 0); }
		public TerminalNode BRACKETS() { return getToken(BoaScriptParser.BRACKETS, 0); }
		public PotentialIntContext potentialInt() {
			return getRuleContext(PotentialIntContext.class,0);
		}
		public TerminalNode BRACKETE() { return getToken(BoaScriptParser.BRACKETE, 0); }
		public SleepMethodContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_sleepMethod; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterSleepMethod(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitSleepMethod(this);
		}
	}

	public final SleepMethodContext sleepMethod() throws RecognitionException {
		SleepMethodContext _localctx = new SleepMethodContext(_ctx, getState());
		enterRule(_localctx, 180, RULE_sleepMethod);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(806);
			match(TIME);
			setState(807);
			match(T__3);
			setState(808);
			match(SLEEP);
			setState(809);
			match(BRACKETS);
			setState(810);
			potentialInt();
			setState(811);
			match(BRACKETE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class XMovementContext extends ParserRuleContext {
		public TerminalNode TURTLE() { return getToken(BoaScriptParser.TURTLE, 0); }
		public TerminalNode BRACKETS() { return getToken(BoaScriptParser.BRACKETS, 0); }
		public PotentialIntContext potentialInt() {
			return getRuleContext(PotentialIntContext.class,0);
		}
		public TerminalNode BRACKETE() { return getToken(BoaScriptParser.BRACKETE, 0); }
		public TerminalNode FORWARD() { return getToken(BoaScriptParser.FORWARD, 0); }
		public TerminalNode BACKWARD() { return getToken(BoaScriptParser.BACKWARD, 0); }
		public XMovementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_xMovement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterXMovement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitXMovement(this);
		}
	}

	public final XMovementContext xMovement() throws RecognitionException {
		XMovementContext _localctx = new XMovementContext(_ctx, getState());
		enterRule(_localctx, 182, RULE_xMovement);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(813);
			match(TURTLE);
			setState(814);
			match(T__3);
			setState(815);
			_la = _input.LA(1);
			if ( !(_la==FORWARD || _la==BACKWARD) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(816);
			match(BRACKETS);
			setState(817);
			potentialInt();
			setState(818);
			match(BRACKETE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class YMovementContext extends ParserRuleContext {
		public TerminalNode TURTLE() { return getToken(BoaScriptParser.TURTLE, 0); }
		public TerminalNode BRACKETS() { return getToken(BoaScriptParser.BRACKETS, 0); }
		public PotentialFloatContext potentialFloat() {
			return getRuleContext(PotentialFloatContext.class,0);
		}
		public TerminalNode BRACKETE() { return getToken(BoaScriptParser.BRACKETE, 0); }
		public TerminalNode LEFT() { return getToken(BoaScriptParser.LEFT, 0); }
		public TerminalNode RIGHT() { return getToken(BoaScriptParser.RIGHT, 0); }
		public YMovementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_yMovement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterYMovement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitYMovement(this);
		}
	}

	public final YMovementContext yMovement() throws RecognitionException {
		YMovementContext _localctx = new YMovementContext(_ctx, getState());
		enterRule(_localctx, 184, RULE_yMovement);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(820);
			match(TURTLE);
			setState(821);
			match(T__3);
			setState(822);
			_la = _input.LA(1);
			if ( !(_la==LEFT || _la==RIGHT) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(823);
			match(BRACKETS);
			setState(824);
			potentialFloat();
			setState(825);
			match(BRACKETE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PenMethodsContext extends ParserRuleContext {
		public TerminalNode TURTLE() { return getToken(BoaScriptParser.TURTLE, 0); }
		public TerminalNode BRACKETS() { return getToken(BoaScriptParser.BRACKETS, 0); }
		public TerminalNode BRACKETE() { return getToken(BoaScriptParser.BRACKETE, 0); }
		public TerminalNode PENUP() { return getToken(BoaScriptParser.PENUP, 0); }
		public TerminalNode PENDOWN() { return getToken(BoaScriptParser.PENDOWN, 0); }
		public PenMethodsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_penMethods; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterPenMethods(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitPenMethods(this);
		}
	}

	public final PenMethodsContext penMethods() throws RecognitionException {
		PenMethodsContext _localctx = new PenMethodsContext(_ctx, getState());
		enterRule(_localctx, 186, RULE_penMethods);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(827);
			match(TURTLE);
			setState(828);
			match(T__3);
			setState(829);
			_la = _input.LA(1);
			if ( !(_la==PENUP || _la==PENDOWN) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(830);
			match(BRACKETS);
			setState(831);
			match(BRACKETE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PenSizeMethodContext extends ParserRuleContext {
		public TerminalNode TURTLE() { return getToken(BoaScriptParser.TURTLE, 0); }
		public TerminalNode PENSIZE() { return getToken(BoaScriptParser.PENSIZE, 0); }
		public TerminalNode BRACKETS() { return getToken(BoaScriptParser.BRACKETS, 0); }
		public PotentialIntContext potentialInt() {
			return getRuleContext(PotentialIntContext.class,0);
		}
		public TerminalNode BRACKETE() { return getToken(BoaScriptParser.BRACKETE, 0); }
		public PenSizeMethodContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_penSizeMethod; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterPenSizeMethod(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitPenSizeMethod(this);
		}
	}

	public final PenSizeMethodContext penSizeMethod() throws RecognitionException {
		PenSizeMethodContext _localctx = new PenSizeMethodContext(_ctx, getState());
		enterRule(_localctx, 188, RULE_penSizeMethod);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(833);
			match(TURTLE);
			setState(834);
			match(T__3);
			setState(835);
			match(PENSIZE);
			setState(836);
			match(BRACKETS);
			setState(837);
			potentialInt();
			setState(838);
			match(BRACKETE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PenColorMethodContext extends ParserRuleContext {
		public TerminalNode TURTLE() { return getToken(BoaScriptParser.TURTLE, 0); }
		public TerminalNode PENCOLOR() { return getToken(BoaScriptParser.PENCOLOR, 0); }
		public TerminalNode BRACKETS() { return getToken(BoaScriptParser.BRACKETS, 0); }
		public OnlyStringContext onlyString() {
			return getRuleContext(OnlyStringContext.class,0);
		}
		public TerminalNode BRACKETE() { return getToken(BoaScriptParser.BRACKETE, 0); }
		public PenColorMethodContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_penColorMethod; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterPenColorMethod(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitPenColorMethod(this);
		}
	}

	public final PenColorMethodContext penColorMethod() throws RecognitionException {
		PenColorMethodContext _localctx = new PenColorMethodContext(_ctx, getState());
		enterRule(_localctx, 190, RULE_penColorMethod);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(840);
			match(TURTLE);
			setState(841);
			match(T__3);
			setState(842);
			match(PENCOLOR);
			setState(843);
			match(BRACKETS);
			setState(844);
			onlyString();
			setState(845);
			match(BRACKETE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class VisibilityMethodContext extends ParserRuleContext {
		public TerminalNode TURTLE() { return getToken(BoaScriptParser.TURTLE, 0); }
		public TerminalNode BRACKETS() { return getToken(BoaScriptParser.BRACKETS, 0); }
		public TerminalNode BRACKETE() { return getToken(BoaScriptParser.BRACKETE, 0); }
		public TerminalNode SHOW() { return getToken(BoaScriptParser.SHOW, 0); }
		public TerminalNode HIDE() { return getToken(BoaScriptParser.HIDE, 0); }
		public VisibilityMethodContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_visibilityMethod; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).enterVisibilityMethod(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof BoaScriptListener ) ((BoaScriptListener)listener).exitVisibilityMethod(this);
		}
	}

	public final VisibilityMethodContext visibilityMethod() throws RecognitionException {
		VisibilityMethodContext _localctx = new VisibilityMethodContext(_ctx, getState());
		enterRule(_localctx, 192, RULE_visibilityMethod);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(847);
			match(TURTLE);
			setState(848);
			match(T__3);
			setState(849);
			_la = _input.LA(1);
			if ( !(_la==SHOW || _la==HIDE) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(850);
			match(BRACKETS);
			setState(851);
			match(BRACKETE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public boolean sempred(RuleContext _localctx, int ruleIndex, int predIndex) {
		switch (ruleIndex) {
		case 14:
			return expression_sempred((ExpressionContext)_localctx, predIndex);
		}
		return true;
	}
	private boolean expression_sempred(ExpressionContext _localctx, int predIndex) {
		switch (predIndex) {
		case 0:
			return precpred(_ctx, 6);
		case 1:
			return precpred(_ctx, 5);
		case 2:
			return precpred(_ctx, 3);
		}
		return true;
	}

	public static final String _serializedATN =
		"\u0004\u0001n\u0356\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007\u000f"+
		"\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0002\u0012\u0007\u0012"+
		"\u0002\u0013\u0007\u0013\u0002\u0014\u0007\u0014\u0002\u0015\u0007\u0015"+
		"\u0002\u0016\u0007\u0016\u0002\u0017\u0007\u0017\u0002\u0018\u0007\u0018"+
		"\u0002\u0019\u0007\u0019\u0002\u001a\u0007\u001a\u0002\u001b\u0007\u001b"+
		"\u0002\u001c\u0007\u001c\u0002\u001d\u0007\u001d\u0002\u001e\u0007\u001e"+
		"\u0002\u001f\u0007\u001f\u0002 \u0007 \u0002!\u0007!\u0002\"\u0007\"\u0002"+
		"#\u0007#\u0002$\u0007$\u0002%\u0007%\u0002&\u0007&\u0002\'\u0007\'\u0002"+
		"(\u0007(\u0002)\u0007)\u0002*\u0007*\u0002+\u0007+\u0002,\u0007,\u0002"+
		"-\u0007-\u0002.\u0007.\u0002/\u0007/\u00020\u00070\u00021\u00071\u0002"+
		"2\u00072\u00023\u00073\u00024\u00074\u00025\u00075\u00026\u00076\u0002"+
		"7\u00077\u00028\u00078\u00029\u00079\u0002:\u0007:\u0002;\u0007;\u0002"+
		"<\u0007<\u0002=\u0007=\u0002>\u0007>\u0002?\u0007?\u0002@\u0007@\u0002"+
		"A\u0007A\u0002B\u0007B\u0002C\u0007C\u0002D\u0007D\u0002E\u0007E\u0002"+
		"F\u0007F\u0002G\u0007G\u0002H\u0007H\u0002I\u0007I\u0002J\u0007J\u0002"+
		"K\u0007K\u0002L\u0007L\u0002M\u0007M\u0002N\u0007N\u0002O\u0007O\u0002"+
		"P\u0007P\u0002Q\u0007Q\u0002R\u0007R\u0002S\u0007S\u0002T\u0007T\u0002"+
		"U\u0007U\u0002V\u0007V\u0002W\u0007W\u0002X\u0007X\u0002Y\u0007Y\u0002"+
		"Z\u0007Z\u0002[\u0007[\u0002\\\u0007\\\u0002]\u0007]\u0002^\u0007^\u0002"+
		"_\u0007_\u0002`\u0007`\u0001\u0000\u0001\u0000\u0001\u0001\u0005\u0001"+
		"\u00c6\b\u0001\n\u0001\f\u0001\u00c9\t\u0001\u0001\u0002\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001"+
		"\u0002\u0003\u0002\u00d4\b\u0002\u0001\u0003\u0001\u0003\u0001\u0003\u0001"+
		"\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001"+
		"\u0004\u0003\u0004\u00e0\b\u0004\u0001\u0005\u0001\u0005\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0003\u0006\u00ea"+
		"\b\u0006\u0001\u0007\u0001\u0007\u0001\b\u0001\b\u0001\t\u0001\t\u0001"+
		"\n\u0001\n\u0001\u000b\u0001\u000b\u0001\f\u0001\f\u0001\r\u0001\r\u0001"+
		"\r\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0003\u000e\u00ff\b"+
		"\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001"+
		"\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001"+
		"\u000e\u0005\u000e\u010d\b\u000e\n\u000e\f\u000e\u0110\t\u000e\u0001\u000f"+
		"\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u0010\u0001\u0010\u0001\u0010"+
		"\u0001\u0010\u0001\u0010\u0003\u0010\u011b\b\u0010\u0001\u0011\u0001\u0011"+
		"\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0003\u0011\u0123\b\u0011"+
		"\u0001\u0012\u0001\u0012\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013"+
		"\u0001\u0013\u0001\u0013\u0001\u0013\u0003\u0013\u012e\b\u0013\u0001\u0014"+
		"\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014"+
		"\u0001\u0014\u0001\u0014\u0001\u0014\u0003\u0014\u013a\b\u0014\u0001\u0014"+
		"\u0001\u0014\u0001\u0014\u0001\u0014\u0003\u0014\u0140\b\u0014\u0001\u0014"+
		"\u0001\u0014\u0003\u0014\u0144\b\u0014\u0003\u0014\u0146\b\u0014\u0001"+
		"\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0001"+
		"\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0001"+
		"\u0015\u0001\u0015\u0003\u0015\u0156\b\u0015\u0001\u0016\u0001\u0016\u0001"+
		"\u0016\u0001\u0016\u0001\u0017\u0001\u0017\u0001\u0017\u0005\u0017\u015f"+
		"\b\u0017\n\u0017\f\u0017\u0162\t\u0017\u0003\u0017\u0164\b\u0017\u0001"+
		"\u0017\u0003\u0017\u0167\b\u0017\u0001\u0018\u0001\u0018\u0001\u0018\u0001"+
		"\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u001a\u0001"+
		"\u001a\u0001\u001a\u0003\u001a\u0174\b\u001a\u0001\u001b\u0003\u001b\u0177"+
		"\b\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0003\u001b\u017c\b\u001b"+
		"\u0001\u001b\u0001\u001b\u0003\u001b\u0180\b\u001b\u0001\u001c\u0003\u001c"+
		"\u0183\b\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0003\u001c"+
		"\u0189\b\u001c\u0001\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0001\u001d"+
		"\u0001\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0003\u001d\u0194\b\u001d"+
		"\u0001\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0001\u001e\u0001\u001e"+
		"\u0001\u001e\u0001\u001e\u0001\u001e\u0001\u001e\u0001\u001f\u0001\u001f"+
		"\u0001\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0001\u001f"+
		"\u0001 \u0001 \u0001 \u0001 \u0001 \u0003 \u01ad\b \u0001 \u0001 \u0001"+
		" \u0001!\u0001!\u0001!\u0001!\u0001!\u0001!\u0001!\u0003!\u01b9\b!\u0001"+
		"!\u0001!\u0001\"\u0001\"\u0001\"\u0001\"\u0001\"\u0003\"\u01c2\b\"\u0001"+
		"\"\u0001\"\u0001\"\u0001\"\u0003\"\u01c8\b\"\u0001#\u0001#\u0001#\u0001"+
		"#\u0001#\u0003#\u01cf\b#\u0001#\u0001#\u0001#\u0001#\u0003#\u01d5\b#\u0001"+
		"$\u0001$\u0001$\u0001%\u0001%\u0001%\u0001&\u0001&\u0001&\u0001&\u0003"+
		"&\u01e1\b&\u0001\'\u0001\'\u0003\'\u01e5\b\'\u0001(\u0001(\u0001(\u0001"+
		"(\u0005(\u01eb\b(\n(\f(\u01ee\t(\u0001(\u0005(\u01f1\b(\n(\f(\u01f4\t"+
		"(\u0001(\u0001(\u0001(\u0001)\u0001)\u0001)\u0001)\u0001*\u0001*\u0001"+
		"*\u0001*\u0003*\u0201\b*\u0001+\u0001+\u0001+\u0005+\u0206\b+\n+\f+\u0209"+
		"\t+\u0001+\u0001+\u0001,\u0001,\u0001,\u0001,\u0001,\u0001,\u0001,\u0003"+
		",\u0214\b,\u0001-\u0001-\u0001-\u0001-\u0001-\u0003-\u021b\b-\u0001.\u0001"+
		".\u0003.\u021f\b.\u0001/\u0001/\u0003/\u0223\b/\u00010\u00010\u00030\u0227"+
		"\b0\u00011\u00011\u00012\u00012\u00012\u00012\u00012\u00012\u00012\u0001"+
		"2\u00012\u00032\u0234\b2\u00013\u00013\u00033\u0238\b3\u00014\u00014\u0001"+
		"4\u00014\u00014\u00014\u00014\u00034\u0241\b4\u00015\u00015\u00015\u0001"+
		"5\u00015\u00015\u00035\u0249\b5\u00016\u00016\u00017\u00017\u00017\u0001"+
		"7\u00017\u00017\u00037\u0253\b7\u00017\u00017\u00018\u00018\u00018\u0001"+
		"8\u00038\u025b\b8\u00018\u00018\u00019\u00019\u00019\u00019\u00019\u0001"+
		":\u0001:\u0001:\u0001:\u0001:\u0001:\u0001:\u0003:\u026b\b:\u0001:\u0001"+
		":\u0001;\u0001;\u0001;\u0001;\u0001;\u0003;\u0274\b;\u0001;\u0001;\u0001"+
		"<\u0001<\u0001<\u0001<\u0003<\u027c\b<\u0001<\u0001<\u0001=\u0001=\u0001"+
		"=\u0001=\u0001=\u0001>\u0001>\u0003>\u0287\b>\u0001?\u0001?\u0001?\u0001"+
		"?\u0001@\u0001@\u0001@\u0001@\u0001@\u0001@\u0001@\u0001A\u0001A\u0001"+
		"A\u0001A\u0001A\u0001A\u0001A\u0001A\u0001A\u0001B\u0001B\u0001B\u0001"+
		"B\u0001B\u0001B\u0001B\u0001C\u0001C\u0001C\u0001C\u0001C\u0001C\u0001"+
		"C\u0001D\u0001D\u0001D\u0005D\u02ae\bD\nD\fD\u02b1\tD\u0001D\u0001D\u0001"+
		"E\u0001E\u0003E\u02b7\bE\u0001F\u0001F\u0003F\u02bb\bF\u0001G\u0001G\u0001"+
		"G\u0003G\u02c0\bG\u0001H\u0001H\u0001H\u0001H\u0001H\u0003H\u02c7\bH\u0001"+
		"H\u0001H\u0001I\u0001I\u0001I\u0001I\u0001I\u0001I\u0001I\u0001J\u0001"+
		"J\u0001J\u0001J\u0001K\u0001K\u0001L\u0001L\u0003L\u02da\bL\u0001M\u0001"+
		"M\u0001M\u0001M\u0001N\u0001N\u0001N\u0001N\u0001O\u0001O\u0001O\u0001"+
		"O\u0001P\u0001P\u0001P\u0001P\u0001P\u0001P\u0001P\u0001Q\u0001Q\u0001"+
		"Q\u0001Q\u0001Q\u0001Q\u0001Q\u0001R\u0001R\u0001R\u0001R\u0001R\u0001"+
		"R\u0001R\u0001S\u0001S\u0001S\u0001S\u0001S\u0001S\u0001S\u0001T\u0001"+
		"T\u0001T\u0001T\u0001T\u0001T\u0001T\u0001U\u0001U\u0001U\u0001U\u0001"+
		"U\u0001V\u0001V\u0001V\u0001V\u0001V\u0001W\u0001W\u0001W\u0001W\u0001"+
		"W\u0001W\u0001W\u0001X\u0001X\u0001X\u0001X\u0001X\u0001X\u0001X\u0001"+
		"Y\u0001Y\u0001Y\u0001Y\u0001Z\u0001Z\u0001Z\u0001Z\u0001Z\u0001Z\u0001"+
		"Z\u0001[\u0001[\u0001[\u0001[\u0001[\u0001[\u0001[\u0001\\\u0001\\\u0001"+
		"\\\u0001\\\u0001\\\u0001\\\u0001\\\u0001]\u0001]\u0001]\u0001]\u0001]"+
		"\u0001]\u0001^\u0001^\u0001^\u0001^\u0001^\u0001^\u0001^\u0001_\u0001"+
		"_\u0001_\u0001_\u0001_\u0001_\u0001_\u0001`\u0001`\u0001`\u0001`\u0001"+
		"`\u0001`\u0001`\u0004\u0160\u01ec\u01f2\u0207\u0001\u001ca\u0000\u0002"+
		"\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014\u0016\u0018\u001a\u001c\u001e"+
		" \"$&(*,.02468:<>@BDFHJLNPRTVXZ\\^`bdfhjlnprtvxz|~\u0080\u0082\u0084\u0086"+
		"\u0088\u008a\u008c\u008e\u0090\u0092\u0094\u0096\u0098\u009a\u009c\u009e"+
		"\u00a0\u00a2\u00a4\u00a6\u00a8\u00aa\u00ac\u00ae\u00b0\u00b2\u00b4\u00b6"+
		"\u00b8\u00ba\u00bc\u00be\u00c0\u0000\u0013\u0001\u0000\u0005\n\u0001\u0000"+
		"\f\r\u0001\u0000\u000e\u0013\u0001\u0000\u0014\u0019\u0001\u0000\u001a"+
		"\u001b\u0001\u0000gl\u0002\u0000\u0001\u0001%%\u0002\u0000jjmm\u0001\u0000"+
		"34\u0001\u000056\u0001\u0000be\u0002\u0000::=>\u0001\u0000AD\u0001\u0000"+
		"EF\u0002\u0000IINN\u0001\u0000WX\u0001\u0000YZ\u0001\u0000[\\\u0001\u0000"+
		"_`\u036f\u0000\u00c2\u0001\u0000\u0000\u0000\u0002\u00c7\u0001\u0000\u0000"+
		"\u0000\u0004\u00d3\u0001\u0000\u0000\u0000\u0006\u00d5\u0001\u0000\u0000"+
		"\u0000\b\u00df\u0001\u0000\u0000\u0000\n\u00e1\u0001\u0000\u0000\u0000"+
		"\f\u00e9\u0001\u0000\u0000\u0000\u000e\u00eb\u0001\u0000\u0000\u0000\u0010"+
		"\u00ed\u0001\u0000\u0000\u0000\u0012\u00ef\u0001\u0000\u0000\u0000\u0014"+
		"\u00f1\u0001\u0000\u0000\u0000\u0016\u00f3\u0001\u0000\u0000\u0000\u0018"+
		"\u00f5\u0001\u0000\u0000\u0000\u001a\u00f7\u0001\u0000\u0000\u0000\u001c"+
		"\u00fe\u0001\u0000\u0000\u0000\u001e\u0111\u0001\u0000\u0000\u0000 \u011a"+
		"\u0001\u0000\u0000\u0000\"\u0122\u0001\u0000\u0000\u0000$\u0124\u0001"+
		"\u0000\u0000\u0000&\u012d\u0001\u0000\u0000\u0000(\u0145\u0001\u0000\u0000"+
		"\u0000*\u0155\u0001\u0000\u0000\u0000,\u0157\u0001\u0000\u0000\u0000."+
		"\u0166\u0001\u0000\u0000\u00000\u0168\u0001\u0000\u0000\u00002\u016b\u0001"+
		"\u0000\u0000\u00004\u0170\u0001\u0000\u0000\u00006\u0176\u0001\u0000\u0000"+
		"\u00008\u0182\u0001\u0000\u0000\u0000:\u018a\u0001\u0000\u0000\u0000<"+
		"\u0199\u0001\u0000\u0000\u0000>\u019f\u0001\u0000\u0000\u0000@\u01a7\u0001"+
		"\u0000\u0000\u0000B\u01b1\u0001\u0000\u0000\u0000D\u01bc\u0001\u0000\u0000"+
		"\u0000F\u01c9\u0001\u0000\u0000\u0000H\u01d6\u0001\u0000\u0000\u0000J"+
		"\u01d9\u0001\u0000\u0000\u0000L\u01dc\u0001\u0000\u0000\u0000N\u01e2\u0001"+
		"\u0000\u0000\u0000P\u01e6\u0001\u0000\u0000\u0000R\u01f8\u0001\u0000\u0000"+
		"\u0000T\u01fc\u0001\u0000\u0000\u0000V\u0202\u0001\u0000\u0000\u0000X"+
		"\u0213\u0001\u0000\u0000\u0000Z\u021a\u0001\u0000\u0000\u0000\\\u021e"+
		"\u0001\u0000\u0000\u0000^\u0222\u0001\u0000\u0000\u0000`\u0226\u0001\u0000"+
		"\u0000\u0000b\u0228\u0001\u0000\u0000\u0000d\u0233\u0001\u0000\u0000\u0000"+
		"f\u0237\u0001\u0000\u0000\u0000h\u0240\u0001\u0000\u0000\u0000j\u0248"+
		"\u0001\u0000\u0000\u0000l\u024a\u0001\u0000\u0000\u0000n\u024c\u0001\u0000"+
		"\u0000\u0000p\u0256\u0001\u0000\u0000\u0000r\u025e\u0001\u0000\u0000\u0000"+
		"t\u0263\u0001\u0000\u0000\u0000v\u026e\u0001\u0000\u0000\u0000x\u0277"+
		"\u0001\u0000\u0000\u0000z\u027f\u0001\u0000\u0000\u0000|\u0286\u0001\u0000"+
		"\u0000\u0000~\u0288\u0001\u0000\u0000\u0000\u0080\u028c\u0001\u0000\u0000"+
		"\u0000\u0082\u0293\u0001\u0000\u0000\u0000\u0084\u029c\u0001\u0000\u0000"+
		"\u0000\u0086\u02a3\u0001\u0000\u0000\u0000\u0088\u02aa\u0001\u0000\u0000"+
		"\u0000\u008a\u02b6\u0001\u0000\u0000\u0000\u008c\u02ba\u0001\u0000\u0000"+
		"\u0000\u008e\u02bf\u0001\u0000\u0000\u0000\u0090\u02c1\u0001\u0000\u0000"+
		"\u0000\u0092\u02ca\u0001\u0000\u0000\u0000\u0094\u02d1\u0001\u0000\u0000"+
		"\u0000\u0096\u02d5\u0001\u0000\u0000\u0000\u0098\u02d9\u0001\u0000\u0000"+
		"\u0000\u009a\u02db\u0001\u0000\u0000\u0000\u009c\u02df\u0001\u0000\u0000"+
		"\u0000\u009e\u02e3\u0001\u0000\u0000\u0000\u00a0\u02e7\u0001\u0000\u0000"+
		"\u0000\u00a2\u02ee\u0001\u0000\u0000\u0000\u00a4\u02f5\u0001\u0000\u0000"+
		"\u0000\u00a6\u02fc\u0001\u0000\u0000\u0000\u00a8\u0303\u0001\u0000\u0000"+
		"\u0000\u00aa\u030a\u0001\u0000\u0000\u0000\u00ac\u030f\u0001\u0000\u0000"+
		"\u0000\u00ae\u0314\u0001\u0000\u0000\u0000\u00b0\u031b\u0001\u0000\u0000"+
		"\u0000\u00b2\u0322\u0001\u0000\u0000\u0000\u00b4\u0326\u0001\u0000\u0000"+
		"\u0000\u00b6\u032d\u0001\u0000\u0000\u0000\u00b8\u0334\u0001\u0000\u0000"+
		"\u0000\u00ba\u033b\u0001\u0000\u0000\u0000\u00bc\u0341\u0001\u0000\u0000"+
		"\u0000\u00be\u0348\u0001\u0000\u0000\u0000\u00c0\u034f\u0001\u0000\u0000"+
		"\u0000\u00c2\u00c3\u0003\u0002\u0001\u0000\u00c3\u0001\u0001\u0000\u0000"+
		"\u0000\u00c4\u00c6\u0003\u0004\u0002\u0000\u00c5\u00c4\u0001\u0000\u0000"+
		"\u0000\u00c6\u00c9\u0001\u0000\u0000\u0000\u00c7\u00c5\u0001\u0000\u0000"+
		"\u0000\u00c7\u00c8\u0001\u0000\u0000\u0000\u00c8\u0003\u0001\u0000\u0000"+
		"\u0000\u00c9\u00c7\u0001\u0000\u0000\u0000\u00ca\u00d4\u0003\u0006\u0003"+
		"\u0000\u00cb\u00d4\u0003@ \u0000\u00cc\u00d4\u0003:\u001d\u0000\u00cd"+
		"\u00d4\u0003>\u001f\u0000\u00ce\u00d4\u0003<\u001e\u0000\u00cf\u00d4\u0003"+
		"D\"\u0000\u00d0\u00d4\u0003P(\u0000\u00d1\u00d4\u0003R)\u0000\u00d2\u00d4"+
		"\u0003\n\u0005\u0000\u00d3\u00ca\u0001\u0000\u0000\u0000\u00d3\u00cb\u0001"+
		"\u0000\u0000\u0000\u00d3\u00cc\u0001\u0000\u0000\u0000\u00d3\u00cd\u0001"+
		"\u0000\u0000\u0000\u00d3\u00ce\u0001\u0000\u0000\u0000\u00d3\u00cf\u0001"+
		"\u0000\u0000\u0000\u00d3\u00d0\u0001\u0000\u0000\u0000\u00d3\u00d1\u0001"+
		"\u0000\u0000\u0000\u00d3\u00d2\u0001\u0000\u0000\u0000\u00d4\u0005\u0001"+
		"\u0000\u0000\u0000\u00d5\u00d6\u0003\b\u0004\u0000\u00d6\u00d7\u0005$"+
		"\u0000\u0000\u00d7\u0007\u0001\u0000\u0000\u0000\u00d8\u00e0\u0003(\u0014"+
		"\u0000\u00d9\u00e0\u0003*\u0015\u0000\u00da\u00e0\u0003B!\u0000\u00db"+
		"\u00e0\u0003J%\u0000\u00dc\u00e0\u0003d2\u0000\u00dd\u00e0\u0003V+\u0000"+
		"\u00de\u00e0\u0003T*\u0000\u00df\u00d8\u0001\u0000\u0000\u0000\u00df\u00d9"+
		"\u0001\u0000\u0000\u0000\u00df\u00da\u0001\u0000\u0000\u0000\u00df\u00db"+
		"\u0001\u0000\u0000\u0000\u00df\u00dc\u0001\u0000\u0000\u0000\u00df\u00dd"+
		"\u0001\u0000\u0000\u0000\u00df\u00de\u0001\u0000\u0000\u0000\u00e0\t\u0001"+
		"\u0000\u0000\u0000\u00e1\u00e2\u0005$\u0000\u0000\u00e2\u000b\u0001\u0000"+
		"\u0000\u0000\u00e3\u00ea\u0003X,\u0000\u00e4\u00ea\u0003Z-\u0000\u00e5"+
		"\u00ea\u0003\\.\u0000\u00e6\u00ea\u0003^/\u0000\u00e7\u00ea\u0003`0\u0000"+
		"\u00e8\u00ea\u0003b1\u0000\u00e9\u00e3\u0001\u0000\u0000\u0000\u00e9\u00e4"+
		"\u0001\u0000\u0000\u0000\u00e9\u00e5\u0001\u0000\u0000\u0000\u00e9\u00e6"+
		"\u0001\u0000\u0000\u0000\u00e9\u00e7\u0001\u0000\u0000\u0000\u00e9\u00e8"+
		"\u0001\u0000\u0000\u0000\u00ea\r\u0001\u0000\u0000\u0000\u00eb\u00ec\u0007"+
		"\u0000\u0000\u0000\u00ec\u000f\u0001\u0000\u0000\u0000\u00ed\u00ee\u0007"+
		"\u0001\u0000\u0000\u00ee\u0011\u0001\u0000\u0000\u0000\u00ef\u00f0\u0007"+
		"\u0002\u0000\u0000\u00f0\u0013\u0001\u0000\u0000\u0000\u00f1\u00f2\u0007"+
		"\u0000\u0000\u0000\u00f2\u0015\u0001\u0000\u0000\u0000\u00f3\u00f4\u0007"+
		"\u0003\u0000\u0000\u00f4\u0017\u0001\u0000\u0000\u0000\u00f5\u00f6\u0007"+
		"\u0004\u0000\u0000\u00f6\u0019\u0001\u0000\u0000\u0000\u00f7\u00f8\u0005"+
		"\u001c\u0000\u0000\u00f8\u00f9\u0003\u001c\u000e\u0000\u00f9\u001b\u0001"+
		"\u0000\u0000\u0000\u00fa\u00fb\u0006\u000e\uffff\uffff\u0000\u00fb\u00ff"+
		"\u0003\u001a\r\u0000\u00fc\u00ff\u0003\u001e\u000f\u0000\u00fd\u00ff\u0003"+
		" \u0010\u0000\u00fe\u00fa\u0001\u0000\u0000\u0000\u00fe\u00fc\u0001\u0000"+
		"\u0000\u0000\u00fe\u00fd\u0001\u0000\u0000\u0000\u00ff\u010e\u0001\u0000"+
		"\u0000\u0000\u0100\u0101\n\u0006\u0000\u0000\u0101\u0102\u0003\u0018\f"+
		"\u0000\u0102\u0103\u0003\u001c\u000e\u0007\u0103\u010d\u0001\u0000\u0000"+
		"\u0000\u0104\u0105\n\u0005\u0000\u0000\u0105\u0106\u0003\u0016\u000b\u0000"+
		"\u0106\u0107\u0003\u001c\u000e\u0006\u0107\u010d\u0001\u0000\u0000\u0000"+
		"\u0108\u0109\n\u0003\u0000\u0000\u0109\u010a\u0003\u000e\u0007\u0000\u010a"+
		"\u010b\u0003\u001c\u000e\u0004\u010b\u010d\u0001\u0000\u0000\u0000\u010c"+
		"\u0100\u0001\u0000\u0000\u0000\u010c\u0104\u0001\u0000\u0000\u0000\u010c"+
		"\u0108\u0001\u0000\u0000\u0000\u010d\u0110\u0001\u0000\u0000\u0000\u010e"+
		"\u010c\u0001\u0000\u0000\u0000\u010e\u010f\u0001\u0000\u0000\u0000\u010f"+
		"\u001d\u0001\u0000\u0000\u0000\u0110\u010e\u0001\u0000\u0000\u0000\u0111"+
		"\u0112\u0005 \u0000\u0000\u0112\u0113\u0003\u001c\u000e\u0000\u0113\u0114"+
		"\u0005!\u0000\u0000\u0114\u001f\u0001\u0000\u0000\u0000\u0115\u011b\u0003"+
		"$\u0012\u0000\u0116\u011b\u0007\u0005\u0000\u0000\u0117\u011b\u00032\u0019"+
		"\u0000\u0118\u011b\u0003h4\u0000\u0119\u011b\u0003V+\u0000\u011a\u0115"+
		"\u0001\u0000\u0000\u0000\u011a\u0116\u0001\u0000\u0000\u0000\u011a\u0117"+
		"\u0001\u0000\u0000\u0000\u011a\u0118\u0001\u0000\u0000\u0000\u011a\u0119"+
		"\u0001\u0000\u0000\u0000\u011b!\u0001\u0000\u0000\u0000\u011c\u0123\u0005"+
		"a\u0000\u0000\u011d\u0123\u0005b\u0000\u0000\u011e\u0123\u0005c\u0000"+
		"\u0000\u011f\u0123\u0005d\u0000\u0000\u0120\u0123\u0005e\u0000\u0000\u0121"+
		"\u0123\u0003,\u0016\u0000\u0122\u011c\u0001\u0000\u0000\u0000\u0122\u011d"+
		"\u0001\u0000\u0000\u0000\u0122\u011e\u0001\u0000\u0000\u0000\u0122\u011f"+
		"\u0001\u0000\u0000\u0000\u0122\u0120\u0001\u0000\u0000\u0000\u0122\u0121"+
		"\u0001\u0000\u0000\u0000\u0123#\u0001\u0000\u0000\u0000\u0124\u0125\u0005"+
		"m\u0000\u0000\u0125%\u0001\u0000\u0000\u0000\u0126\u012e\u0005g\u0000"+
		"\u0000\u0127\u012e\u0005h\u0000\u0000\u0128\u012e\u0005i\u0000\u0000\u0129"+
		"\u012e\u0005j\u0000\u0000\u012a\u012e\u0005k\u0000\u0000\u012b\u012e\u0005"+
		"l\u0000\u0000\u012c\u012e\u0003\u001c\u000e\u0000\u012d\u0126\u0001\u0000"+
		"\u0000\u0000\u012d\u0127\u0001\u0000\u0000\u0000\u012d\u0128\u0001\u0000"+
		"\u0000\u0000\u012d\u0129\u0001\u0000\u0000\u0000\u012d\u012a\u0001\u0000"+
		"\u0000\u0000\u012d\u012b\u0001\u0000\u0000\u0000\u012d\u012c\u0001\u0000"+
		"\u0000\u0000\u012e\'\u0001\u0000\u0000\u0000\u012f\u0130\u0005\u001d\u0000"+
		"\u0000\u0130\u0131\u0003$\u0012\u0000\u0131\u0132\u0005\u0001\u0000\u0000"+
		"\u0132\u0133\u0003,\u0016\u0000\u0133\u0139\u0001\u0000\u0000\u0000\u0134"+
		"\u0135\u0005\u000b\u0000\u0000\u0135\u0136\u0005 \u0000\u0000\u0136\u0137"+
		"\u0003.\u0017\u0000\u0137\u0138\u0005!\u0000\u0000\u0138\u013a\u0001\u0000"+
		"\u0000\u0000\u0139\u0134\u0001\u0000\u0000\u0000\u0139\u013a\u0001\u0000"+
		"\u0000\u0000\u013a\u0146\u0001\u0000\u0000\u0000\u013b\u013c\u0005\u001d"+
		"\u0000\u0000\u013c\u013f\u0003$\u0012\u0000\u013d\u013e\u0005\u0001\u0000"+
		"\u0000\u013e\u0140\u0003\"\u0011\u0000\u013f\u013d\u0001\u0000\u0000\u0000"+
		"\u013f\u0140\u0001\u0000\u0000\u0000\u0140\u0143\u0001\u0000\u0000\u0000"+
		"\u0141\u0142\u0005\u000b\u0000\u0000\u0142\u0144\u0003\u001c\u000e\u0000"+
		"\u0143\u0141\u0001\u0000\u0000\u0000\u0143\u0144\u0001\u0000\u0000\u0000"+
		"\u0144\u0146\u0001\u0000\u0000\u0000\u0145\u012f\u0001\u0000\u0000\u0000"+
		"\u0145\u013b\u0001\u0000\u0000\u0000\u0146)\u0001\u0000\u0000\u0000\u0147"+
		"\u0148\u0003$\u0012\u0000\u0148\u0149\u0005\u000b\u0000\u0000\u0149\u014a"+
		"\u0003\u001c\u000e\u0000\u014a\u0156\u0001\u0000\u0000\u0000\u014b\u014c"+
		"\u0003\u0010\b\u0000\u014c\u014d\u0003$\u0012\u0000\u014d\u0156\u0001"+
		"\u0000\u0000\u0000\u014e\u014f\u0003$\u0012\u0000\u014f\u0150\u0003\u0010"+
		"\b\u0000\u0150\u0156\u0001\u0000\u0000\u0000\u0151\u0152\u0003$\u0012"+
		"\u0000\u0152\u0153\u0003\u0012\t\u0000\u0153\u0154\u0003\u001c\u000e\u0000"+
		"\u0154\u0156\u0001\u0000\u0000\u0000\u0155\u0147\u0001\u0000\u0000\u0000"+
		"\u0155\u014b\u0001\u0000\u0000\u0000\u0155\u014e\u0001\u0000\u0000\u0000"+
		"\u0155\u0151\u0001\u0000\u0000\u0000\u0156+\u0001\u0000\u0000\u0000\u0157"+
		"\u0158\u0005f\u0000\u0000\u0158\u0159\u0005\u0001\u0000\u0000\u0159\u015a"+
		"\u0003\"\u0011\u0000\u015a-\u0001\u0000\u0000\u0000\u015b\u0164\u0003"+
		"\u001c\u000e\u0000\u015c\u0160\u0003\u001c\u000e\u0000\u015d\u015f\u0003"+
		"0\u0018\u0000\u015e\u015d\u0001\u0000\u0000\u0000\u015f\u0162\u0001\u0000"+
		"\u0000\u0000\u0160\u0161\u0001\u0000\u0000\u0000\u0160\u015e\u0001\u0000"+
		"\u0000\u0000\u0161\u0164\u0001\u0000\u0000\u0000\u0162\u0160\u0001\u0000"+
		"\u0000\u0000\u0163\u015b\u0001\u0000\u0000\u0000\u0163\u015c\u0001\u0000"+
		"\u0000\u0000\u0164\u0167\u0001\u0000\u0000\u0000\u0165\u0167\u0003f3\u0000"+
		"\u0166\u0163\u0001\u0000\u0000\u0000\u0166\u0165\u0001\u0000\u0000\u0000"+
		"\u0167/\u0001\u0000\u0000\u0000\u0168\u0169\u0005\u0002\u0000\u0000\u0169"+
		"\u016a\u0003\u001c\u000e\u0000\u016a1\u0001\u0000\u0000\u0000\u016b\u016c"+
		"\u0003$\u0012\u0000\u016c\u016d\u0005\"\u0000\u0000\u016d\u016e\u0003"+
		"\u001c\u000e\u0000\u016e\u016f\u0005#\u0000\u0000\u016f3\u0001\u0000\u0000"+
		"\u0000\u0170\u0171\u00051\u0000\u0000\u0171\u0173\u0003\u001c\u000e\u0000"+
		"\u0172\u0174\u0005$\u0000\u0000\u0173\u0172\u0001\u0000\u0000\u0000\u0173"+
		"\u0174\u0001\u0000\u0000\u0000\u01745\u0001\u0000\u0000\u0000\u0175\u0177"+
		"\u0005$\u0000\u0000\u0176\u0175\u0001\u0000\u0000\u0000\u0176\u0177\u0001"+
		"\u0000\u0000\u0000\u0177\u0178\u0001\u0000\u0000\u0000\u0178\u0179\u0005"+
		"\u001e\u0000\u0000\u0179\u017b\u0003\u0002\u0001\u0000\u017a\u017c\u0003"+
		"4\u001a\u0000\u017b\u017a\u0001\u0000\u0000\u0000\u017b\u017c\u0001\u0000"+
		"\u0000\u0000\u017c\u017d\u0001\u0000\u0000\u0000\u017d\u017f\u0005\u001f"+
		"\u0000\u0000\u017e\u0180\u0005$\u0000\u0000\u017f\u017e\u0001\u0000\u0000"+
		"\u0000\u017f\u0180\u0001\u0000\u0000\u0000\u01807\u0001\u0000\u0000\u0000"+
		"\u0181\u0183\u0005$\u0000\u0000\u0182\u0181\u0001\u0000\u0000\u0000\u0182"+
		"\u0183\u0001\u0000\u0000\u0000\u0183\u0184\u0001\u0000\u0000\u0000\u0184"+
		"\u0185\u0005\u001e\u0000\u0000\u0185\u0186\u0003\u0002\u0001\u0000\u0186"+
		"\u0188\u0005\u001f\u0000\u0000\u0187\u0189\u0005$\u0000\u0000\u0188\u0187"+
		"\u0001\u0000\u0000\u0000\u0188\u0189\u0001\u0000\u0000\u0000\u01899\u0001"+
		"\u0000\u0000\u0000\u018a\u018b\u0005&\u0000\u0000\u018b\u018c\u0005 \u0000"+
		"\u0000\u018c\u018d\u0003(\u0014\u0000\u018d\u0193\u0005\u0003\u0000\u0000"+
		"\u018e\u018f\u0003\u001c\u000e\u0000\u018f\u0190\u0005\u0003\u0000\u0000"+
		"\u0190\u0194\u0001\u0000\u0000\u0000\u0191\u0192\u0005g\u0000\u0000\u0192"+
		"\u0194\u0005\u0003\u0000\u0000\u0193\u018e\u0001\u0000\u0000\u0000\u0193"+
		"\u0191\u0001\u0000\u0000\u0000\u0194\u0195\u0001\u0000\u0000\u0000\u0195"+
		"\u0196\u0003*\u0015\u0000\u0196\u0197\u0005!\u0000\u0000\u0197\u0198\u0003"+
		"8\u001c\u0000\u0198;\u0001\u0000\u0000\u0000\u0199\u019a\u0005\'\u0000"+
		"\u0000\u019a\u019b\u0005 \u0000\u0000\u019b\u019c\u0005l\u0000\u0000\u019c"+
		"\u019d\u0005!\u0000\u0000\u019d\u019e\u00038\u001c\u0000\u019e=\u0001"+
		"\u0000\u0000\u0000\u019f\u01a0\u0005(\u0000\u0000\u01a0\u01a1\u0005 \u0000"+
		"\u0000\u01a1\u01a2\u0005m\u0000\u0000\u01a2\u01a3\u0007\u0006\u0000\u0000"+
		"\u01a3\u01a4\u0003$\u0012\u0000\u01a4\u01a5\u0005!\u0000\u0000\u01a5\u01a6"+
		"\u00038\u001c\u0000\u01a6?\u0001\u0000\u0000\u0000\u01a7\u01a8\u0005)"+
		"\u0000\u0000\u01a8\u01ac\u0005 \u0000\u0000\u01a9\u01ad\u0003\u001c\u000e"+
		"\u0000\u01aa\u01ad\u0005g\u0000\u0000\u01ab\u01ad\u0003$\u0012\u0000\u01ac"+
		"\u01a9\u0001\u0000\u0000\u0000\u01ac\u01aa\u0001\u0000\u0000\u0000\u01ac"+
		"\u01ab\u0001\u0000\u0000\u0000\u01ad\u01ae\u0001\u0000\u0000\u0000\u01ae"+
		"\u01af\u0005!\u0000\u0000\u01af\u01b0\u00038\u001c\u0000\u01b0A\u0001"+
		"\u0000\u0000\u0000\u01b1\u01b2\u0005*\u0000\u0000\u01b2\u01b3\u00038\u001c"+
		"\u0000\u01b3\u01b4\u0005)\u0000\u0000\u01b4\u01b8\u0005 \u0000\u0000\u01b5"+
		"\u01b9\u0003\u001c\u000e\u0000\u01b6\u01b9\u0005g\u0000\u0000\u01b7\u01b9"+
		"\u0003$\u0012\u0000\u01b8\u01b5\u0001\u0000\u0000\u0000\u01b8\u01b6\u0001"+
		"\u0000\u0000\u0000\u01b8\u01b7\u0001\u0000\u0000\u0000\u01b9\u01ba\u0001"+
		"\u0000\u0000\u0000\u01ba\u01bb\u0005!\u0000\u0000\u01bbC\u0001\u0000\u0000"+
		"\u0000\u01bc\u01bd\u0005+\u0000\u0000\u01bd\u01c1\u0005 \u0000\u0000\u01be"+
		"\u01c2\u0003\u001c\u000e\u0000\u01bf\u01c2\u0005g\u0000\u0000\u01c0\u01c2"+
		"\u0003$\u0012\u0000\u01c1\u01be\u0001\u0000\u0000\u0000\u01c1\u01bf\u0001"+
		"\u0000\u0000\u0000\u01c1\u01c0\u0001\u0000\u0000\u0000\u01c2\u01c3\u0001"+
		"\u0000\u0000\u0000\u01c3\u01c4\u0005!\u0000\u0000\u01c4\u01c7\u00038\u001c"+
		"\u0000\u01c5\u01c8\u0003F#\u0000\u01c6\u01c8\u0003H$\u0000\u01c7\u01c5"+
		"\u0001\u0000\u0000\u0000\u01c7\u01c6\u0001\u0000\u0000\u0000\u01c7\u01c8"+
		"\u0001\u0000\u0000\u0000\u01c8E\u0001\u0000\u0000\u0000\u01c9\u01ca\u0005"+
		",\u0000\u0000\u01ca\u01ce\u0005 \u0000\u0000\u01cb\u01cf\u0003\u001c\u000e"+
		"\u0000\u01cc\u01cf\u0005g\u0000\u0000\u01cd\u01cf\u0003$\u0012\u0000\u01ce"+
		"\u01cb\u0001\u0000\u0000\u0000\u01ce\u01cc\u0001\u0000\u0000\u0000\u01ce"+
		"\u01cd\u0001\u0000\u0000\u0000\u01cf\u01d0\u0001\u0000\u0000\u0000\u01d0"+
		"\u01d1\u0005!\u0000\u0000\u01d1\u01d4\u00038\u001c\u0000\u01d2\u01d5\u0003"+
		"F#\u0000\u01d3\u01d5\u0003H$\u0000\u01d4\u01d2\u0001\u0000\u0000\u0000"+
		"\u01d4\u01d3\u0001\u0000\u0000\u0000\u01d4\u01d5\u0001\u0000\u0000\u0000"+
		"\u01d5G\u0001\u0000\u0000\u0000\u01d6\u01d7\u0005-\u0000\u0000\u01d7\u01d8"+
		"\u00038\u001c\u0000\u01d8I\u0001\u0000\u0000\u0000\u01d9\u01da\u0005."+
		"\u0000\u0000\u01da\u01db\u0007\u0007\u0000\u0000\u01dbK\u0001\u0000\u0000"+
		"\u0000\u01dc\u01dd\u0005m\u0000\u0000\u01dd\u01de\u0005\u000b\u0000\u0000"+
		"\u01de\u01e0\u0003 \u0010\u0000\u01df\u01e1\u0005\u0002\u0000\u0000\u01e0"+
		"\u01df\u0001\u0000\u0000\u0000\u01e0\u01e1\u0001\u0000\u0000\u0000\u01e1"+
		"M\u0001\u0000\u0000\u0000\u01e2\u01e4\u0005m\u0000\u0000\u01e3\u01e5\u0005"+
		"\u0002\u0000\u0000\u01e4\u01e3\u0001\u0000\u0000\u0000\u01e4\u01e5\u0001"+
		"\u0000\u0000\u0000\u01e5O\u0001\u0000\u0000\u0000\u01e6\u01e7\u0005/\u0000"+
		"\u0000\u01e7\u01e8\u0005m\u0000\u0000\u01e8\u01ec\u0005 \u0000\u0000\u01e9"+
		"\u01eb\u0003N\'\u0000\u01ea\u01e9\u0001\u0000\u0000\u0000\u01eb\u01ee"+
		"\u0001\u0000\u0000\u0000\u01ec\u01ed\u0001\u0000\u0000\u0000\u01ec\u01ea"+
		"\u0001\u0000\u0000\u0000\u01ed\u01f2\u0001\u0000\u0000\u0000\u01ee\u01ec"+
		"\u0001\u0000\u0000\u0000\u01ef\u01f1\u0003L&\u0000\u01f0\u01ef\u0001\u0000"+
		"\u0000\u0000\u01f1\u01f4\u0001\u0000\u0000\u0000\u01f2\u01f3\u0001\u0000"+
		"\u0000\u0000\u01f2\u01f0\u0001\u0000\u0000\u0000\u01f3\u01f5\u0001\u0000"+
		"\u0000\u0000\u01f4\u01f2\u0001\u0000\u0000\u0000\u01f5\u01f6\u0005!\u0000"+
		"\u0000\u01f6\u01f7\u00036\u001b\u0000\u01f7Q\u0001\u0000\u0000\u0000\u01f8"+
		"\u01f9\u00050\u0000\u0000\u01f9\u01fa\u0005m\u0000\u0000\u01fa\u01fb\u0003"+
		"6\u001b\u0000\u01fbS\u0001\u0000\u0000\u0000\u01fc\u01fd\u0005m\u0000"+
		"\u0000\u01fd\u0200\u0005\u0004\u0000\u0000\u01fe\u0201\u0003$\u0012\u0000"+
		"\u01ff\u0201\u0003V+\u0000\u0200\u01fe\u0001\u0000\u0000\u0000\u0200\u01ff"+
		"\u0001\u0000\u0000\u0000\u0201U\u0001\u0000\u0000\u0000\u0202\u0203\u0005"+
		"m\u0000\u0000\u0203\u0207\u0005 \u0000\u0000\u0204\u0206\u0003N\'\u0000"+
		"\u0205\u0204\u0001\u0000\u0000\u0000\u0206\u0209\u0001\u0000\u0000\u0000"+
		"\u0207\u0208\u0001\u0000\u0000\u0000\u0207\u0205\u0001\u0000\u0000\u0000"+
		"\u0208\u020a\u0001\u0000\u0000\u0000\u0209\u0207\u0001\u0000\u0000\u0000"+
		"\u020a\u020b\u0005!\u0000\u0000\u020bW\u0001\u0000\u0000\u0000\u020c\u0214"+
		"\u0003~?\u0000\u020d\u0214\u0003z=\u0000\u020e\u0214\u0003\u0082A\u0000"+
		"\u020f\u0214\u0003\u0088D\u0000\u0210\u0214\u0003p8\u0000\u0211\u0214"+
		"\u0003\u00b2Y\u0000\u0212\u0214\u0003p8\u0000\u0213\u020c\u0001\u0000"+
		"\u0000\u0000\u0213\u020d\u0001\u0000\u0000\u0000\u0213\u020e\u0001\u0000"+
		"\u0000\u0000\u0213\u020f\u0001\u0000\u0000\u0000\u0213\u0210\u0001\u0000"+
		"\u0000\u0000\u0213\u0211\u0001\u0000\u0000\u0000\u0213\u0212\u0001\u0000"+
		"\u0000\u0000\u0214Y\u0001\u0000\u0000\u0000\u0215\u021b\u0003\u009aM\u0000"+
		"\u0216\u021b\u0003\u0086C\u0000\u0217\u021b\u0003\u0092I\u0000\u0218\u021b"+
		"\u0003\u00a4R\u0000\u0219\u021b\u0003\u00aeW\u0000\u021a\u0215\u0001\u0000"+
		"\u0000\u0000\u021a\u0216\u0001\u0000\u0000\u0000\u021a\u0217\u0001\u0000"+
		"\u0000\u0000\u021a\u0218\u0001\u0000\u0000\u0000\u021a\u0219\u0001\u0000"+
		"\u0000\u0000\u021b[\u0001\u0000\u0000\u0000\u021c\u021f\u0003\u0094J\u0000"+
		"\u021d\u021f\u0003\u00b0X\u0000\u021e\u021c\u0001\u0000\u0000\u0000\u021e"+
		"\u021d\u0001\u0000\u0000\u0000\u021f]\u0001\u0000\u0000\u0000\u0220\u0223"+
		"\u0003\u0090H\u0000\u0221\u0223\u0003\u009eO\u0000\u0222\u0220\u0001\u0000"+
		"\u0000\u0000\u0222\u0221\u0001\u0000\u0000\u0000\u0223_\u0001\u0000\u0000"+
		"\u0000\u0224\u0227\u0003\u00a2Q\u0000\u0225\u0227\u0003r9\u0000\u0226"+
		"\u0224\u0001\u0000\u0000\u0000\u0226\u0225\u0001\u0000\u0000\u0000\u0227"+
		"a\u0001\u0000\u0000\u0000\u0228\u0229\u0003\u00aaU\u0000\u0229c\u0001"+
		"\u0000\u0000\u0000\u022a\u0234\u0003\u00a0P\u0000\u022b\u0234\u0003\u009c"+
		"N\u0000\u022c\u0234\u0003\u00a6S\u0000\u022d\u0234\u0003\u00a8T\u0000"+
		"\u022e\u0234\u0003n7\u0000\u022f\u0234\u0003t:\u0000\u0230\u0234\u0003"+
		"\u00acV\u0000\u0231\u0234\u0003\u00b4Z\u0000\u0232\u0234\u0003j5\u0000"+
		"\u0233\u022a\u0001\u0000\u0000\u0000\u0233\u022b\u0001\u0000\u0000\u0000"+
		"\u0233\u022c\u0001\u0000\u0000\u0000\u0233\u022d\u0001\u0000\u0000\u0000"+
		"\u0233\u022e\u0001\u0000\u0000\u0000\u0233\u022f\u0001\u0000\u0000\u0000"+
		"\u0233\u0230\u0001\u0000\u0000\u0000\u0233\u0231\u0001\u0000\u0000\u0000"+
		"\u0233\u0232\u0001\u0000\u0000\u0000\u0234e\u0001\u0000\u0000\u0000\u0235"+
		"\u0238\u0003\u0080@\u0000\u0236\u0238\u0003v;\u0000\u0237\u0235\u0001"+
		"\u0000\u0000\u0000\u0237\u0236\u0001\u0000\u0000\u0000\u0238g\u0001\u0000"+
		"\u0000\u0000\u0239\u0241\u0003X,\u0000\u023a\u0241\u0003f3\u0000\u023b"+
		"\u0241\u0003\\.\u0000\u023c\u0241\u0003Z-\u0000\u023d\u0241\u0003^/\u0000"+
		"\u023e\u0241\u0003`0\u0000\u023f\u0241\u0003b1\u0000\u0240\u0239\u0001"+
		"\u0000\u0000\u0000\u0240\u023a\u0001\u0000\u0000\u0000\u0240\u023b\u0001"+
		"\u0000\u0000\u0000\u0240\u023c\u0001\u0000\u0000\u0000\u0240\u023d\u0001"+
		"\u0000\u0000\u0000\u0240\u023e\u0001\u0000\u0000\u0000\u0240\u023f\u0001"+
		"\u0000\u0000\u0000\u0241i\u0001\u0000\u0000\u0000\u0242\u0249\u0003\u00b6"+
		"[\u0000\u0243\u0249\u0003\u00b8\\\u0000\u0244\u0249\u0003\u00ba]\u0000"+
		"\u0245\u0249\u0003\u00bc^\u0000\u0246\u0249\u0003\u00be_\u0000\u0247\u0249"+
		"\u0003\u00c0`\u0000\u0248\u0242\u0001\u0000\u0000\u0000\u0248\u0243\u0001"+
		"\u0000\u0000\u0000\u0248\u0244\u0001\u0000\u0000\u0000\u0248\u0245\u0001"+
		"\u0000\u0000\u0000\u0248\u0246\u0001\u0000\u0000\u0000\u0248\u0247\u0001"+
		"\u0000\u0000\u0000\u0249k\u0001\u0000\u0000\u0000\u024a\u024b\u0005j\u0000"+
		"\u0000\u024bm\u0001\u0000\u0000\u0000\u024c\u024d\u0007\b\u0000\u0000"+
		"\u024d\u0252\u0005 \u0000\u0000\u024e\u0253\u0003h4\u0000\u024f\u0253"+
		"\u0003&\u0013\u0000\u0250\u0253\u0003$\u0012\u0000\u0251\u0253\u0001\u0000"+
		"\u0000\u0000\u0252\u024e\u0001\u0000\u0000\u0000\u0252\u024f\u0001\u0000"+
		"\u0000\u0000\u0252\u0250\u0001\u0000\u0000\u0000\u0252\u0251\u0001\u0000"+
		"\u0000\u0000\u0253\u0254\u0001\u0000\u0000\u0000\u0254\u0255\u0005!\u0000"+
		"\u0000\u0255o\u0001\u0000\u0000\u0000\u0256\u0257\u0007\t\u0000\u0000"+
		"\u0257\u025a\u0005 \u0000\u0000\u0258\u025b\u0003|>\u0000\u0259\u025b"+
		"\u0001\u0000\u0000\u0000\u025a\u0258\u0001\u0000\u0000\u0000\u025a\u0259"+
		"\u0001\u0000\u0000\u0000\u025b\u025c\u0001\u0000\u0000\u0000\u025c\u025d"+
		"\u0005!\u0000\u0000\u025dq\u0001\u0000\u0000\u0000\u025e\u025f\u00057"+
		"\u0000\u0000\u025f\u0260\u0005 \u0000\u0000\u0260\u0261\u0003|>\u0000"+
		"\u0261\u0262\u0005!\u0000\u0000\u0262s\u0001\u0000\u0000\u0000\u0263\u0264"+
		"\u00058\u0000\u0000\u0264\u0265\u0005 \u0000\u0000\u0265\u0266\u0003|"+
		">\u0000\u0266\u0267\u0005\u0002\u0000\u0000\u0267\u026a\u0003$\u0012\u0000"+
		"\u0268\u0269\u0005\u0002\u0000\u0000\u0269\u026b\u0003l6\u0000\u026a\u0268"+
		"\u0001\u0000\u0000\u0000\u026a\u026b\u0001\u0000\u0000\u0000\u026b\u026c"+
		"\u0001\u0000\u0000\u0000\u026c\u026d\u0005!\u0000\u0000\u026du\u0001\u0000"+
		"\u0000\u0000\u026e\u026f\u00059\u0000\u0000\u026f\u0270\u0005 \u0000\u0000"+
		"\u0270\u0273\u0003|>\u0000\u0271\u0272\u0005\u0002\u0000\u0000\u0272\u0274"+
		"\u0003l6\u0000\u0273\u0271\u0001\u0000\u0000\u0000\u0273\u0274\u0001\u0000"+
		"\u0000\u0000\u0274\u0275\u0001\u0000\u0000\u0000\u0275\u0276\u0005!\u0000"+
		"\u0000\u0276w\u0001\u0000\u0000\u0000\u0277\u0278\u0007\n\u0000\u0000"+
		"\u0278\u027b\u0005 \u0000\u0000\u0279\u027c\u0003&\u0013\u0000\u027a\u027c"+
		"\u0003$\u0012\u0000\u027b\u0279\u0001\u0000\u0000\u0000\u027b\u027a\u0001"+
		"\u0000\u0000\u0000\u027c\u027d\u0001\u0000\u0000\u0000\u027d\u027e\u0005"+
		"!\u0000\u0000\u027ey\u0001\u0000\u0000\u0000\u027f\u0280\u00052\u0000"+
		"\u0000\u0280\u0281\u0005 \u0000\u0000\u0281\u0282\u0003 \u0010\u0000\u0282"+
		"\u0283\u0005!\u0000\u0000\u0283{\u0001\u0000\u0000\u0000\u0284\u0287\u0005"+
		"j\u0000\u0000\u0285\u0287\u0003$\u0012\u0000\u0286\u0284\u0001\u0000\u0000"+
		"\u0000\u0286\u0285\u0001\u0000\u0000\u0000\u0287}\u0001\u0000\u0000\u0000"+
		"\u0288\u0289\u0003|>\u0000\u0289\u028a\u0005\u0004\u0000\u0000\u028a\u028b"+
		"\u0007\u000b\u0000\u0000\u028b\u007f\u0001\u0000\u0000\u0000\u028c\u028d"+
		"\u0003|>\u0000\u028d\u028e\u0005\u0004\u0000\u0000\u028e\u028f\u0005;"+
		"\u0000\u0000\u028f\u0290\u0005 \u0000\u0000\u0290\u0291\u0005i\u0000\u0000"+
		"\u0291\u0292\u0005!\u0000\u0000\u0292\u0081\u0001\u0000\u0000\u0000\u0293"+
		"\u0294\u0003|>\u0000\u0294\u0295\u0005\u0004\u0000\u0000\u0295\u0296\u0005"+
		"<\u0000\u0000\u0296\u0297\u0005 \u0000\u0000\u0297\u0298\u0005j\u0000"+
		"\u0000\u0298\u0299\u0005\u0002\u0000\u0000\u0299\u029a\u0005j\u0000\u0000"+
		"\u029a\u029b\u0005!\u0000\u0000\u029b\u0083\u0001\u0000\u0000\u0000\u029c"+
		"\u029d\u0003|>\u0000\u029d\u029e\u0005\u0004\u0000\u0000\u029e\u029f\u0005"+
		"J\u0000\u0000\u029f\u02a0\u0005 \u0000\u0000\u02a0\u02a1\u0005j\u0000"+
		"\u0000\u02a1\u02a2\u0005!\u0000\u0000\u02a2\u0085\u0001\u0000\u0000\u0000"+
		"\u02a3\u02a4\u0003|>\u0000\u02a4\u02a5\u0005\u0004\u0000\u0000\u02a5\u02a6"+
		"\u0005@\u0000\u0000\u02a6\u02a7\u0005 \u0000\u0000\u02a7\u02a8\u0005i"+
		"\u0000\u0000\u02a8\u02a9\u0005!\u0000\u0000\u02a9\u0087\u0001\u0000\u0000"+
		"\u0000\u02aa\u02ab\u0005?\u0000\u0000\u02ab\u02af\u0005 \u0000\u0000\u02ac"+
		"\u02ae\u0003|>\u0000\u02ad\u02ac\u0001\u0000\u0000\u0000\u02ae\u02b1\u0001"+
		"\u0000\u0000\u0000\u02af\u02ad\u0001\u0000\u0000\u0000\u02af\u02b0\u0001"+
		"\u0000\u0000\u0000\u02b0\u02b2\u0001\u0000\u0000\u0000\u02b1\u02af\u0001"+
		"\u0000\u0000\u0000\u02b2\u02b3\u0005!\u0000\u0000\u02b3\u0089\u0001\u0000"+
		"\u0000\u0000\u02b4\u02b7\u0005l\u0000\u0000\u02b5\u02b7\u0003$\u0012\u0000"+
		"\u02b6\u02b4\u0001\u0000\u0000\u0000\u02b6\u02b5\u0001\u0000\u0000\u0000"+
		"\u02b7\u008b\u0001\u0000\u0000\u0000\u02b8\u02bb\u0005k\u0000\u0000\u02b9"+
		"\u02bb\u0003$\u0012\u0000\u02ba\u02b8\u0001\u0000\u0000\u0000\u02ba\u02b9"+
		"\u0001\u0000\u0000\u0000\u02bb\u008d\u0001\u0000\u0000\u0000\u02bc\u02c0"+
		"\u0005l\u0000\u0000\u02bd\u02c0\u0005k\u0000\u0000\u02be\u02c0\u0003$"+
		"\u0012\u0000\u02bf\u02bc\u0001\u0000\u0000\u0000\u02bf\u02bd\u0001\u0000"+
		"\u0000\u0000\u02bf\u02be\u0001\u0000\u0000\u0000\u02c0\u008f\u0001\u0000"+
		"\u0000\u0000\u02c1\u02c2\u0003\u008eG\u0000\u02c2\u02c3\u0005\u0004\u0000"+
		"\u0000\u02c3\u02c4\u0007\f\u0000\u0000\u02c4\u02c6\u0005 \u0000\u0000"+
		"\u02c5\u02c7\u0003\u008aE\u0000\u02c6\u02c5\u0001\u0000\u0000\u0000\u02c6"+
		"\u02c7\u0001\u0000\u0000\u0000\u02c7\u02c8\u0001\u0000\u0000\u0000\u02c8"+
		"\u02c9\u0005!\u0000\u0000\u02c9\u0091\u0001\u0000\u0000\u0000\u02ca\u02cb"+
		"\u0007\r\u0000\u0000\u02cb\u02cc\u0005 \u0000\u0000\u02cc\u02cd\u0003"+
		"\u008eG\u0000\u02cd\u02ce\u0005\u0002\u0000\u0000\u02ce\u02cf\u0003\u008e"+
		"G\u0000\u02cf\u02d0\u0005!\u0000\u0000\u02d0\u0093\u0001\u0000\u0000\u0000"+
		"\u02d1\u02d2\u0005G\u0000\u0000\u02d2\u02d3\u0005 \u0000\u0000\u02d3\u02d4"+
		"\u0005!\u0000\u0000\u02d4\u0095\u0001\u0000\u0000\u0000\u02d5\u02d6\u0003"+
		"$\u0012\u0000\u02d6\u0097\u0001\u0000\u0000\u0000\u02d7\u02da\u0003$\u0012"+
		"\u0000\u02d8\u02da\u0003\u001c\u000e\u0000\u02d9\u02d7\u0001\u0000\u0000"+
		"\u0000\u02d9\u02d8\u0001\u0000\u0000\u0000\u02da\u0099\u0001\u0000\u0000"+
		"\u0000\u02db\u02dc\u0003\u0096K\u0000\u02dc\u02dd\u0005\u0004\u0000\u0000"+
		"\u02dd\u02de\u0005:\u0000\u0000\u02de\u009b\u0001\u0000\u0000\u0000\u02df"+
		"\u02e0\u0003\u0096K\u0000\u02e0\u02e1\u0005\u0004\u0000\u0000\u02e1\u02e2"+
		"\u0007\u000e\u0000\u0000\u02e2\u009d\u0001\u0000\u0000\u0000\u02e3\u02e4"+
		"\u0003\u0096K\u0000\u02e4\u02e5\u0005\u0004\u0000\u0000\u02e5\u02e6\u0007"+
		"\r\u0000\u0000\u02e6\u009f\u0001\u0000\u0000\u0000\u02e7\u02e8\u0003\u0096"+
		"K\u0000\u02e8\u02e9\u0005\u0004\u0000\u0000\u02e9\u02ea\u0005H\u0000\u0000"+
		"\u02ea\u02eb\u0005 \u0000\u0000\u02eb\u02ec\u0003\u0098L\u0000\u02ec\u02ed"+
		"\u0005!\u0000\u0000\u02ed\u00a1\u0001\u0000\u0000\u0000\u02ee\u02ef\u0003"+
		"\u0096K\u0000\u02ef\u02f0\u0005\u0004\u0000\u0000\u02f0\u02f1\u0005J\u0000"+
		"\u0000\u02f1\u02f2\u0005 \u0000\u0000\u02f2\u02f3\u0003\u0098L\u0000\u02f3"+
		"\u02f4\u0005!\u0000\u0000\u02f4\u00a3\u0001\u0000\u0000\u0000\u02f5\u02f6"+
		"\u0003\u0096K\u0000\u02f6\u02f7\u0005\u0004\u0000\u0000\u02f7\u02f8\u0005"+
		"K\u0000\u0000\u02f8\u02f9\u0005 \u0000\u0000\u02f9\u02fa\u0003\u0098L"+
		"\u0000\u02fa\u02fb\u0005!\u0000\u0000\u02fb\u00a5\u0001\u0000\u0000\u0000"+
		"\u02fc\u02fd\u0003\u0096K\u0000\u02fd\u02fe\u0005\u0004\u0000\u0000\u02fe"+
		"\u02ff\u0005L\u0000\u0000\u02ff\u0300\u0005 \u0000\u0000\u0300\u0301\u0003"+
		"\u0098L\u0000\u0301\u0302\u0005!\u0000\u0000\u0302\u00a7\u0001\u0000\u0000"+
		"\u0000\u0303\u0304\u0003\u0096K\u0000\u0304\u0305\u0005\u0004\u0000\u0000"+
		"\u0305\u0306\u0005M\u0000\u0000\u0306\u0307\u0005 \u0000\u0000\u0307\u0308"+
		"\u0003\u008aE\u0000\u0308\u0309\u0005!\u0000\u0000\u0309\u00a9\u0001\u0000"+
		"\u0000\u0000\u030a\u030b\u0005O\u0000\u0000\u030b\u030c\u0005 \u0000\u0000"+
		"\u030c\u030d\u0003$\u0012\u0000\u030d\u030e\u0005!\u0000\u0000\u030e\u00ab"+
		"\u0001\u0000\u0000\u0000\u030f\u0310\u0005R\u0000\u0000\u0310\u0311\u0005"+
		" \u0000\u0000\u0311\u0312\u0003$\u0012\u0000\u0312\u0313\u0005!\u0000"+
		"\u0000\u0313\u00ad\u0001\u0000\u0000\u0000\u0314\u0315\u0005P\u0000\u0000"+
		"\u0315\u0316\u0005 \u0000\u0000\u0316\u0317\u0003\u008aE\u0000\u0317\u0318"+
		"\u0005\u0002\u0000\u0000\u0318\u0319\u0003\u008aE\u0000\u0319\u031a\u0005"+
		"!\u0000\u0000\u031a\u00af\u0001\u0000\u0000\u0000\u031b\u031c\u0005Q\u0000"+
		"\u0000\u031c\u031d\u0005 \u0000\u0000\u031d\u031e\u0003\u008eG\u0000\u031e"+
		"\u031f\u0005\u0002\u0000\u0000\u031f\u0320\u0003\u008eG\u0000\u0320\u0321"+
		"\u0005!\u0000\u0000\u0321\u00b1\u0001\u0000\u0000\u0000\u0322\u0323\u0005"+
		"S\u0000\u0000\u0323\u0324\u0005\u0004\u0000\u0000\u0324\u0325\u0005T\u0000"+
		"\u0000\u0325\u00b3\u0001\u0000\u0000\u0000\u0326\u0327\u0005S\u0000\u0000"+
		"\u0327\u0328\u0005\u0004\u0000\u0000\u0328\u0329\u0005U\u0000\u0000\u0329"+
		"\u032a\u0005 \u0000\u0000\u032a\u032b\u0003\u008aE\u0000\u032b\u032c\u0005"+
		"!\u0000\u0000\u032c\u00b5\u0001\u0000\u0000\u0000\u032d\u032e\u0005V\u0000"+
		"\u0000\u032e\u032f\u0005\u0004\u0000\u0000\u032f\u0330\u0007\u000f\u0000"+
		"\u0000\u0330\u0331\u0005 \u0000\u0000\u0331\u0332\u0003\u008aE\u0000\u0332"+
		"\u0333\u0005!\u0000\u0000\u0333\u00b7\u0001\u0000\u0000\u0000\u0334\u0335"+
		"\u0005V\u0000\u0000\u0335\u0336\u0005\u0004\u0000\u0000\u0336\u0337\u0007"+
		"\u0010\u0000\u0000\u0337\u0338\u0005 \u0000\u0000\u0338\u0339\u0003\u008c"+
		"F\u0000\u0339\u033a\u0005!\u0000\u0000\u033a\u00b9\u0001\u0000\u0000\u0000"+
		"\u033b\u033c\u0005V\u0000\u0000\u033c\u033d\u0005\u0004\u0000\u0000\u033d"+
		"\u033e\u0007\u0011\u0000\u0000\u033e\u033f\u0005 \u0000\u0000\u033f\u0340"+
		"\u0005!\u0000\u0000\u0340\u00bb\u0001\u0000\u0000\u0000\u0341\u0342\u0005"+
		"V\u0000\u0000\u0342\u0343\u0005\u0004\u0000\u0000\u0343\u0344\u0005]\u0000"+
		"\u0000\u0344\u0345\u0005 \u0000\u0000\u0345\u0346\u0003\u008aE\u0000\u0346"+
		"\u0347\u0005!\u0000\u0000\u0347\u00bd\u0001\u0000\u0000\u0000\u0348\u0349"+
		"\u0005V\u0000\u0000\u0349\u034a\u0005\u0004\u0000\u0000\u034a\u034b\u0005"+
		"^\u0000\u0000\u034b\u034c\u0005 \u0000\u0000\u034c\u034d\u0003|>\u0000"+
		"\u034d\u034e\u0005!\u0000\u0000\u034e\u00bf\u0001\u0000\u0000\u0000\u034f"+
		"\u0350\u0005V\u0000\u0000\u0350\u0351\u0005\u0004\u0000\u0000\u0351\u0352"+
		"\u0007\u0012\u0000\u0000\u0352\u0353\u0005 \u0000\u0000\u0353\u0354\u0005"+
		"!\u0000\u0000\u0354\u00c1\u0001\u0000\u0000\u0000:\u00c7\u00d3\u00df\u00e9"+
		"\u00fe\u010c\u010e\u011a\u0122\u012d\u0139\u013f\u0143\u0145\u0155\u0160"+
		"\u0163\u0166\u0173\u0176\u017b\u017f\u0182\u0188\u0193\u01ac\u01b8\u01c1"+
		"\u01c7\u01ce\u01d4\u01e0\u01e4\u01ec\u01f2\u0200\u0207\u0213\u021a\u021e"+
		"\u0222\u0226\u0233\u0237\u0240\u0248\u0252\u025a\u026a\u0273\u027b\u0286"+
		"\u02af\u02b6\u02ba\u02bf\u02c6\u02d9";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}