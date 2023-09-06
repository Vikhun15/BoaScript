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
GREATER : '>'|('is greater than');
GREATEREQ: '>='|('is greater or equal to');
LESS : '<'|('is less than');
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
            | ifStatement
            | functionStatement
            | classStatement
            | emptyStatement;

statementLine : (variableDeclaration 
                | assignStatement 
                | dowhileStatement 
                | importStatement 
                | printStatement
                | callingStatement
                | classInsideCall) END_LINE;

emptyStatement : END_LINE;

//Változók
typeName : CHAR_TYPE|STRING_TYPE|FLOAT_TYPE|INT_TYPE|BOOLEAN_TYPE|listType;
varName : ID;
allData : BOOLEAN|NULL|CHAR|STRING|FLOAT|INT|expression;

variableDeclaration : VAR varName (':' typeName)? (EQUALS expression)?;
assignStatement :(varName EQUALS expression)
                |(assignPrefix varName)
                |(varName assignPrefix)
                |(varName assignPostfix expression);

//Listák
listType : SQUARES typeName SQUAREE;
indexing : varName SQUARES expression SQUAREE;

//Operátorok
arithmeticOp : PLUS|MINUS|MULT|DIV|POW|MOD;
assignPrefix: INC|DEC;
assignPostfix: PLUSE|MINUSE|MULTE|DIVE|POWE|MODE;
operator : PLUS | MINUS | MULT | DIV | POW | MOD;
logicalOp : GREATER|GREATEREQ|LESS|LESSEQ|EQUAL|NEQUAL;

expression: expression logicalOp expression |
         expression arithmeticOp expression |
         BRACKETS expression BRACKETE |
         simpleExpression;

simpleExpression : varName
                        | (BOOLEAN | NULL | CHAR | STRING | FLOAT | INT);

//Blokkok
block : END_LINE? CURLYS statementList CURLYE END_LINE?;
inBlock : END_LINE? CURLYS statementList CURLYE END_LINE?;


//Ciklusok

forStatement: 'for' BRACKETS (INT|normalFor) BRACKETE inBlock;
normalFor: (variableDeclaration ';' (expression|BOOLEAN)';'(assignStatement|expression)) ;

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
printStatement : (PRINT|PRINTLINE) BRACKETS (varName|allData) BRACKETE;

//Turtle parancsok