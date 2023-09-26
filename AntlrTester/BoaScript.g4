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
AND : '&&'|'and';
OR : '||'|'or';
NOT : '!'|'not';


VAR: 'var'; 
CURLYS: '{'; 
CURLYE: '}'; 
BRACKETS: '('; 
BRACKETE: ')';
SQUARES: '[';
SQUAREE: ']';
END_LINE: '\n';

//Parancsok
RETURN : 'return';
TYPEOF : 'typeOf';

PRINT : 'print';
PRINTLINE : 'printLine';
INPUT : 'input';
INPUTLINE : 'inputLine';
EXISTS : 'exists';
WRITE : 'write';
READ : 'read';

LENGTH : 'length';
SPLIT: 'split';
REPLACE : 'replace';
UPPER : 'toUpper';
LOWER : 'toLower';
CONCAT : 'concat';
INDEXOF : 'indexOf';

ABS : 'abs';
POWM : 'pow';
SQRT : 'sqrt';
ROUND : 'round';
MAX: 'max';
MIN : 'min';
PI : 'pi';

ADD : 'add';
CLEAR : 'clear';
CONTAINS : 'contains';
FIND : 'find';
REMOVE : 'remove';
REMOVEAT : 'removeAt';
SORT : 'sort';

RANDOMCHOICE : 'randomChoice';
RANDOMINT : 'randomInt';
RANDOMFLOAT : 'randomFloat';
SHUFFLE : 'shuffle';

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
                | voidReturn
                | callingStatement
                | classInsideCall;

emptyStatement : END_LINE;

methodStatement:  stringReturn
                | intReturn
                | floatReturn
                | numReturn
                | boolReturn
                | anyReturn;


//Operátorok
arithmeticOp : PLUS|MINUS|MULT|DIV|POW|MOD;
assignPrefix: INC|DEC;
assignPostfix: PLUSE|MINUSE|MULTE|DIVE|POWE|MODE;
operator : PLUS | MINUS | MULT | DIV | POW | MOD;
compOp : GREATER|GREATEREQ|LESS|LESSEQ|EQUAL|NEQUAL;
logicalOp : AND|OR;


negation : NOT expression;

expression: expression logicalOp expression |
            expression compOp expression |
            negation|
            expression arithmeticOp expression |
            brExpression|
            simpleExpression;

brExpression : BRACKETS expression BRACKETE;

simpleExpression : varName
                        | (BOOLEAN | NULL | CHAR | STRING | FLOAT | INT)
                        | indexing
                        | returnStatement
                        | callingStatement;

//Változók
typeName : CHAR_TYPE|STRING_TYPE|FLOAT_TYPE|INT_TYPE|BOOLEAN_TYPE|listType;
varName : ID;
allData : BOOLEAN|NULL|CHAR|STRING|FLOAT|INT|indexing|expression;

variableDeclaration : (VAR varName (':' listType) (EQUALS BRACKETS listExpression BRACKETE)?)
                    | (VAR varName (':' typeName)? (EQUALS expression|methodStatement)?);
assignStatement :(varName EQUALS expression)
                |(assignPrefix varName)
                |(varName assignPrefix)
                |(varName assignPostfix expression);

//Listák
listType : 'list' ':' typeName ;
listExpression : (expression|(expression (fExpression)*?))|stringListReturn;
fExpression : ','expression ;
indexing : varName SQUARES expression SQUAREE;

//Blokkok
blockReturn : RETURN expression END_LINE?;
block : END_LINE? CURLYS statementList blockReturn? CURLYE END_LINE?;
inBlock : END_LINE? CURLYS statementList CURLYE END_LINE?;


//Ciklusok
forStatement: 'for' BRACKETS variableDeclaration ';' ((expression';')|(BOOLEAN';'))  assignStatement BRACKETE inBlock;
loopStatement: 'loop' BRACKETS INT BRACKETE inBlock;
foreachStatement: 'foreach' BRACKETS ID ('in'|':') varName BRACKETE inBlock;

whileStatement : 'while' BRACKETS (expression|BOOLEAN|varName) BRACKETE inBlock;
dowhileStatement : 'do' inBlock 'while' BRACKETS (expression|BOOLEAN|varName) BRACKETE;

//Elágazások
ifStatement : 'if' BRACKETS (expression|BOOLEAN|varName) BRACKETE inBlock (elseifStatement|elseStatement)?;
elseifStatement : 'else if' BRACKETS (expression|BOOLEAN|varName) BRACKETE inBlock (elseifStatement|elseStatement)?;
elseStatement: 'else' inBlock;

//Import

importStatement : 'import' (ID|STRING);

//függvények/metódusok
parameterDefined : ID EQUALS simpleExpression ','?;
parameter : ID ','?;
functionStatement : 'function' ID BRACKETS parameter*? parameterDefined*? BRACKETE block;

//Osztályok
classStatement : 'class' ID block;

classInsideCall : ID'.'(varName|callingStatement);

callingStatement: ID BRACKETS parameter*? BRACKETE;

//Alapvető parancsok

stringReturn: stringMethod
            | getType
            | replaceStatement
            | concatStatement 
            | inputStatement;

intReturn :   lengthMethod
            | indexOfStatement
            | minmaxMethod
            | findMethod
            | randomIntMethod;

floatReturn : piMethod
            | randomFloatMethod;

numReturn : numberMethod
          | numListMethod;

boolReturn : containsMethod
           | existsStatement;

anyReturn : randomChoiceMethod;

voidReturn : addMethod
           | listMethod
           | removeMethod
           | removeAtMethod
           | printStatement
           | writeStatement
           | randomShuffleMethod;

stringListReturn : splitStatement
                 | readStatement;

returnStatement : stringReturn
                | stringListReturn
                | floatReturn
                | intReturn
                | numReturn
                | boolReturn;

//IN/OUT parancsok
optionalString : STRING;
printStatement : (PRINT|PRINTLINE) BRACKETS (allData|varName|) BRACKETE;
inputStatement : (INPUT|INPUTLINE) BRACKETS (STRING|varName|) BRACKETE;
existsStatement : EXISTS BRACKETS (STRING|varName) BRACKETE;
writeStatement : WRITE BRACKETS (STRING|varName) varName optionalString? BRACKETE;
readStatement: READ BRACKETS (STRING|varName) optionalString? BRACKETE;

parse : (BOOLEAN_TYPE|INT_TYPE|FLOAT_TYPE|STRING_TYPE) BRACKETS (allData|varName) BRACKETE;
getType : TYPEOF BRACKETS simpleExpression BRACKETE;

//String metódusok
onlyString : (STRING|varName);
stringMethod : onlyString '.' (LENGTH|UPPER|LOWER);
splitStatement : onlyString '.' SPLIT BRACKETS STRING BRACKETE;
replaceStatement : onlyString '.' REPLACE BRACKETS STRING ',' STRING BRACKETE;
containsStatement : onlyString '.' CONTAINS BRACKETS STRING BRACKETE;
indexOfStatement : onlyString '.' INDEXOF BRACKETS CHAR BRACKETE;
concatStatement : CONCAT BRACKETS onlyString* BRACKETE;

//Number metódusok
potentialInt : (INT|varName);
potentialFloat : (FLOAT|varName);
potentialNum : (INT|FLOAT|varName);
numberMethod : potentialNum '.' (ABS|POWM|SQRT|ROUND) BRACKETS potentialInt? BRACKETE;
minmaxMethod : (MAX|MIN) BRACKETS potentialNum ',' potentialNum BRACKETE;
piMethod : PI BRACKETS BRACKETE;

//Lista metódusok
onlyList : varName;
potentialData : (varName|allData);
lengthMethod : onlyList '.' LENGTH;
listMethod : onlyList '.' (CLEAR|SORT);
numListMethod : onlyList '.' (MAX|MIN);
addMethod : onlyList '.' ADD BRACKETS potentialData BRACKETE;
containsMethod : onlyList '.' CONTAINS BRACKETS potentialData BRACKETE;
findMethod : onlyList '.' FIND BRACKETS potentialData BRACKETE;
removeMethod : onlyList '.' REMOVE BRACKETS potentialData BRACKETE;
removeAtMethod : onlyList '.' REMOVEAT BRACKETS potentialInt BRACKETE;

//Random metódusok
randomChoiceMethod : RANDOMCHOICE BRACKETS varName BRACKETE;
randomShuffleMethod : SHUFFLE BRACKETS varName BRACKETE;
randomIntMethod : RANDOMINT BRACKETS potentialInt ',' potentialInt BRACKETE;
randomFloatMethod : RANDOMFLOAT BRACKETS potentialFloat ',' potentialFloat BRACKETE;

/*
    Dataparse metódusok

    Int(var obj) var => int
    String(var obj) var => string
    Bool(var obj) var => bool
    Float(var obj) var => float
    typeOf(var obj) var => string

    string metódusok

    .Length string => int
    .Split(char a) string => list : string
    .Replace(char a, char b) string => string
    .ToUpper() string => string
    .ToLower() string => string
    Concat(string, string*) string* => string
    .IndexOf(char a) string => int

    int/float metódusok

    .Abs() int => int
    .Pow(int x) int => int
    .Sqrt(int x?) int => float
    .Round(int x?) int => float 
    Max(int a, int b) int, int => int
    Min(int a, int b) int, int => int
    Pi => float

    List metódusok
    .Length => int
    .Add(any value)
    .Clear()
    .Contains(any value) => boolean
    .Find(any value) => int
    .Remove(any value)
    .Max() => int|float
    .Min() => int|float
    .RemoveAt(int index)
    .Sort()

    In/Out metódusok

    printLine()
    print()
    inputLine()
    input()
    Exists(string filename) => boolean
    Write(string filename, list : string data, string delimeter?)
    Read(string filename, string delimeter?) => list : string

    Random metódusok

    RandomChoice(list : any data) => any
    RandomInt(int x, int y) => int
    RandomFloat(float x, float y) => float
    Shuffle(list : any data)

    Turtle metódusok

    Forward(int x) /Fw()
    Backward(int x) /Bw()
    Left(int x)
    Right(int x) 
    Penup() 
    Pendown() 
    PenSize() 
    PenColor() 
    Show() 
    Hide() 




 */