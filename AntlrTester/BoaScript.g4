grammar BoaScript;

//kiterjesztés: .boa

//Lexer szabályok

//Aritmetikai operátorok
PLUS: '+'|'plus'; 
MINUS: '-'|'minus';
MULT: '*'|'multiplied by'; 
DIV: '/'|'divided by'; 
POW: '**'|'^'|'to the power of';
MOD: '%'|'modulus';
EQUALS: '='|'equals';

INC : ('++')|('is incremented by 1');
DEC : ('--')|('is decremented by 1');
PLUSE : '+=';
MINUSE : '-=';
MULTE : '*=';
DIVE : '/=';
POWE : '^=';
MODE : '%=';

//Logikai operátorok
GREATER : '>'|'&gt'|('is greater than');
GREATEREQ: '>='|('is greater or equal to');
LESS : '<'|'&lt'|('is less than');
LESSEQ: '<='|('is less or equal to');
EQUAL : '=='|('is equal to');
NEQUAL : '!='|('is not equal to');


VAR: 'var'; 
CURLYS: '{'; 
CURLYE: '}'; 
BRACKETS: '('; 
BRACKETE: ')';
SQUARES: '[';
SQUAREE: ']';
END_LINE: '\n';
PRINT : 'print';
PRINTLINE : 'printLine';

//Változó típusok
CHAR_TYPE : 'char';
STRING_TYPE : 'string';
FLOAT_TYPE : 'float';
INT_TYPE : 'int';
BOOLEAN_TYPE : 'bool';

//Változó típusok
BOOLEAN : ('true'|'false');
NULL : ('N'|'n')'ull';
CHAR : '\'' . '\'';
STRING : ('"'|'\'') .*? ('"'|'\'');
FLOAT : ([0-9]*|) ('.'+) [0-9]+;
INT : [0-9]+;

//Változó nevek
ID : [a-zA-Z][a-zA-Z0-9]*;

//Üres köz
COMMENTS : ('//.*?')|('/*.*?*/');

WHITESPACE : ('\t'|' '|'\r'|COMMENTS) -> skip;


//Parser szabályok

program: statementList;

statementList: statement*;

statement : statementLine
            | whileStatement
            | forStatement
            | foreachStatement
            | loopStatement
            | ifStatement
            | functionStatement
            | classStatement
            | emptyStatement;

statementLine : everyStatement END_LINE;

everyStatement : variableDeclaration 
                | assignStatement 
                | dowhileStatement 
                | importStatement 
                | printStatement
                | callingStatement
                | classInsideCall;

emptyStatement : END_LINE;

//Operátorok
arithmeticOp : PLUS|MINUS|MULT|DIV|POW|MOD;
assignPrefix: INC|DEC;
assignPostfix: PLUSE|MINUSE|MULTE|DIVE|POWE|MODE;
operator : PLUS | MINUS | MULT | DIV | POW | MOD;
logicalOp : GREATER|GREATEREQ|LESS|LESSEQ|EQUAL|NEQUAL;

expression: expression logicalOp expression |
            expression arithmeticOp expression |
            brExpression|
            simpleExpression;

brExpression : BRACKETS expression BRACKETE;

simpleExpression : varName
                        | (BOOLEAN | NULL | CHAR | STRING | FLOAT | INT)
                        | indexing;

//Változók
typeName : CHAR_TYPE|STRING_TYPE|FLOAT_TYPE|INT_TYPE|BOOLEAN_TYPE|listType;
varName : ID;
allData : BOOLEAN|NULL|CHAR|STRING|FLOAT|INT|indexing|expression;

variableDeclaration : (VAR varName (':' listType) (EQUALS BRACKETS listExpression BRACKETE)?)
                    | (VAR varName (':' typeName)? (EQUALS expression)?);
assignStatement :(varName EQUALS expression)
                |(assignPrefix varName)
                |(varName assignPrefix)
                |(varName assignPostfix expression);

//Listák
listType : 'list' ':' typeName ;
listExpression : (expression|(expression (fExpression)*?));
fExpression : ','expression ;
indexing : varName SQUARES expression SQUAREE;

//Blokkok
block : END_LINE? CURLYS statementList CURLYE END_LINE?;
inBlock : END_LINE? CURLYS statementList CURLYE END_LINE?;


//Ciklusok
forStatement: 'for' BRACKETS variableDeclaration ';' ((expression';')|(BOOLEAN';'))  assignStatement BRACKETE inBlock;
loopStatement: 'loop' BRACKETS INT BRACKETE inBlock;
foreachStatement: 'foreach' BRACKETS ID ('in'|':') varName BRACKETE inBlock;

whileStatement : 'while' BRACKETS (expression|BOOLEAN) BRACKETE inBlock;
dowhileStatement : 'do' inBlock 'while' BRACKETS (expression|BOOLEAN) BRACKETE;

//Elágazások
ifStatement : 'if' BRACKETS (expression|BOOLEAN) BRACKETE inBlock (elseifStatement|elseStatement)?;
elseifStatement : 'else if' BRACKETS (expression|BOOLEAN) BRACKETE inBlock (elseifStatement|elseStatement)?;
elseStatement: 'else' inBlock;

//Import

importStatement : 'import' (ID|STRING);

//function
parameter : (variableDeclaration | assignStatement);
functionStatement : 'function' ID BRACKETS parameter*? BRACKETE block;

//Osztályok
classStatement : 'class' ID block;

classInsideCall : ID'.'(varName|callingStatement);

callingStatement: ID BRACKETS parameter*? BRACKETE;

//Alapvető parancsok
printStatement : (PRINT|PRINTLINE) BRACKETS (allData|varName|) BRACKETE;

//Turtle parancsok

//TODO => lista, foreach

/*
    Dataparse metódusok

    Convert.ToInt(var obj) var => int
    Convert.ToString(var obj) var => string
    Convert.ToBool(var obj) var => bool
    Convert.ToFloat(var obj) var => float

    string metódusok

    .Length() string => int
    .Split(char a) string => list : string
    .Replace(char a, char b) string => string
    .ToUpper() string => string
    .ToLower() string => string
    string.Concat(string, string*) string* => string
    .IndexOf(char a) string => int

    int metódusok

    .Abs() int => int
    .Pow(int x) int => int
    .Sqrt(int x?) int => float
    .Round(int x?) int => float 
    int.Max(int a, int b) int, int => int
    int.Min(int a, int b) int, int => int

 */