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
IN : 'in';

FOR : 'for';
LOOP : 'loop';
FOREACH : 'foreach';
WHILE : 'while';
DO : 'do';
IF : 'if';
ELSEIF: 'else if' ;
ELSE : 'else';
IMPORT : 'import';
FUNC:'function';
CLASS : 'class';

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

TIME : 'time';
NOW : 'now';
SLEEP : 'sleep';

TURTLE : 'turtle';
FORWARD : 'forward'|'fw';
BACKWARD : 'backward'|'bw';
LEFT : 'left' ;
RIGHT : 'right';
PENUP: 'penUp';
PENDOWN: 'penDown';
PENSIZE : 'penSize';
PENCOLOR: 'penColor';
SHOW : 'show';
HIDE : 'hide';

//Változó típusok
CHAR_TYPE : 'char';
STRING_TYPE : 'string';
FLOAT_TYPE : 'float';
INT_TYPE : 'int';
BOOLEAN_TYPE : 'bool';
LIST_TYPE : 'list';

//Változó típusok
BOOLEAN : ('true'|'false');
NULL : ('N'|'n')'ull';
CHAR : '\'' . '\'';
STRING : ('"'|'\'') .*? ('"'|'\'');
FLOAT : ([0-9]*|) ('.'+) [0-9]+;
INT : [0-9]+;

//Változó nevek
ID : [a-zA-Z][a-zA-Z0-9]*;

WHITESPACE : ('\t'|' '|'\r') -> skip;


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
allData : BOOLEAN|NULL|CHAR|STRING|FLOAT|INT|expression;

variableDeclaration : (VAR varName (':' listType) (EQUALS BRACKETS listExpression BRACKETE)?)
                    | (VAR varName (':' typeName)? (EQUALS expression)?);
assignStatement :(varName EQUALS expression)
                |(assignPrefix varName)
                |(varName assignPrefix)
                |(varName assignPostfix expression);

//Listák
listType : LIST_TYPE ':' typeName ;
listExpression : (expression|(expression (fExpression)*?))|stringListReturn;
fExpression : ','expression ;
indexing : varName SQUARES expression SQUAREE;

//Blokkok
blockReturn : RETURN expression END_LINE?;
block : END_LINE? CURLYS statementList blockReturn? CURLYE END_LINE?;
inBlock : END_LINE? CURLYS statementList CURLYE END_LINE?;


//Ciklusok
forStatement: FOR BRACKETS variableDeclaration ';' ((expression';')|(BOOLEAN';'))  assignStatement BRACKETE inBlock;
loopStatement: LOOP BRACKETS INT BRACKETE inBlock;
foreachStatement: FOREACH BRACKETS ID (IN|':') varName BRACKETE inBlock;

whileStatement : WHILE BRACKETS (expression|BOOLEAN|varName) BRACKETE inBlock;
dowhileStatement : DO inBlock WHILE BRACKETS (expression|BOOLEAN|varName) BRACKETE;

//Elágazások
ifStatement : IF BRACKETS (expression|BOOLEAN|varName) BRACKETE inBlock (elseifStatement|elseStatement)?;
elseifStatement : ELSEIF BRACKETS (expression|BOOLEAN|varName) BRACKETE inBlock (elseifStatement|elseStatement)?;
elseStatement: ELSE inBlock;

//Import

importStatement : IMPORT (ID|STRING);

//függvények/metódusok
parameterDefined : ID EQUALS simpleExpression ','?;
parameter : ID ','?;
functionStatement : FUNC ID BRACKETS parameter*? parameterDefined*? BRACKETE block;

//Osztályok
classStatement : CLASS ID block;

classInsideCall : ID'.'(varName|callingStatement);

callingStatement: ID BRACKETS parameter*? BRACKETE;

//Alapvető parancsok

stringReturn: stringMethod
            | getType
            | replaceStatement
            | concatStatement 
            | inputStatement
            | nowTimeMethod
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
           | randomShuffleMethod
           | sleepMethod
           | turtleMethods;

stringListReturn : splitStatement
                 | readStatement;

returnStatement : stringReturn
                | stringListReturn
                | floatReturn
                | intReturn
                | numReturn
                | boolReturn
                | anyReturn;

turtleMethods: xMovement
             | yMovement
             | penMethods
             | penSizeMethod
             | penColorMethod
             | visibilityMethod;

//IN/OUT parancsok
optionalString : STRING;
printStatement : (PRINT|PRINTLINE) BRACKETS (returnStatement|allData|varName|) BRACKETE;
inputStatement : (INPUT|INPUTLINE) BRACKETS (onlyString|) BRACKETE;
existsStatement : EXISTS BRACKETS (onlyString) BRACKETE;
writeStatement : WRITE BRACKETS (onlyString) ',' varName (',' optionalString)? BRACKETE;
readStatement: READ BRACKETS (onlyString) (',' optionalString)? BRACKETE;

parse : (BOOLEAN_TYPE|INT_TYPE|FLOAT_TYPE|STRING_TYPE) BRACKETS (allData|varName) BRACKETE;
getType : TYPEOF BRACKETS simpleExpression BRACKETE;

//String metódusok
onlyString : (STRING|varName);
stringMethod : onlyString '.' (LENGTH|UPPER|LOWER);
splitStatement : onlyString '.' SPLIT BRACKETS CHAR BRACKETE;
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
potentialData : (varName|expression);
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
randomFloatMethod : RANDOMFLOAT BRACKETS potentialNum ',' potentialNum BRACKETE;

//time metódusok
nowTimeMethod: TIME '.' NOW;
sleepMethod : TIME '.' SLEEP BRACKETS potentialInt BRACKETE;

//Turtle metódusok

xMovement: TURTLE '.'(FORWARD|BACKWARD) BRACKETS potentialInt BRACKETE;
yMovement: TURTLE '.'(LEFT|RIGHT) BRACKETS potentialFloat BRACKETE;
penMethods : TURTLE '.' (PENUP|PENDOWN) BRACKETS BRACKETE;
penSizeMethod : TURTLE '.' PENSIZE BRACKETS potentialInt BRACKETE;
penColorMethod : TURTLE '.' PENCOLOR BRACKETS onlyString BRACKETE;
visibilityMethod : TURTLE '.' (SHOW|HIDE) BRACKETS BRACKETE;

/*
    Dataparse metódusok

    Int(var obj) var => int
    String(var obj) var => string
    Bool(var obj) var => bool
    Float(var obj) var => float
    typeOf(var obj) var => string

    string metódusok

    //.Length string => int
    //.Split(char a) string => list : string
    //.Replace(char a, char b) string => string
    //.Upper() string => string
    //.Lower() string => string
    //Concat(string, string*) string* => string
    //.IndexOf(char a) string => int

    int/float metódusok

    //.Abs() int => int
    //.Pow(int x) int => int
    //.Sqrt(int x?) int => float
    //.Round(int x?) int => float 
    //Max(int a, int b) int, int => int
    //Min(int a, int b) int, int => int
    //Pi => float

    List metódusok
    //.Length => int
    //.Add(any value)
    //.Clear()
    //.Contains(any value) => boolean
    //.Find(any value) => int
    //.Remove(any value)
    //.Max() => int|float
    //.Min() => int|float
    //.RemoveAt(int index)
    //.Sort()

    In/Out metódusok

    //printLine()
    //print()
    //inputLine()
    //input()
    //Exists(string filename) => boolean
    //Write(string filename, list : string data, string delimeter?)
    //Read(string filename, string delimeter?) => list : string

    Random metódusok

    //RandomChoice(list : any data) => any
    //RandomInt(int x, int y) => int
    //RandomFloat(float x, float y) => float
    //Shuffle(list : any data)

    Time metódusok
    
    //now() => string
    //sleep(int a) => void 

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