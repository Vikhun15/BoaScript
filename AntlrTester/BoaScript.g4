grammar BoaScript;

//kiterjesztés: .boa

program: statementList;

//statementList kivehető
statementList: statement*;

//Aritmetikai operátorok
PLUS: '+'|'plus'; 
MINUS: '-'|'minus';
MULT: '*'|'multiplied by'; 
DIV: '/'|'divided by'; 
POW: '**'|'^'|'to the power of';
MOD: '%'|'modulus';
EQUALS: '='|'equals';
arithmeticOp : (PLUS|MINUS|MULT|DIV|POW|MOD);

//Logikai operátorok

GREATER : '>'|('is greater than');
GREATEREQ: '>='|('is greater or equal to');
LESS : '<'|('is less than');
LESSEQ: '<='|('is less or equal to');
EQUAL : '=='|('is equal to');
NEQUAL : '!='|('is not equal to');
logicalOp : (GREATER|GREATEREQ|LESS|LESSEQ|EQUAL|NEQUAL);

expression: expression logicalOp expression |
         expression arithmeticOp expression |
         BRACKETS expression BRACKETE |
         simpleExpression;

VAR: 'var'; 
CURLYS: '{'; 
CURLYE: '}'; 
BRACKETS: '('; 
BRACKETE: ')';
SQUARES: '[';
SQUAREE: ']';
END_LINE: '\n';

CHAR_TYPE : 'char';
STRING_TYPE : 'string';
FLOAT_TYPE : 'float';
INT_TYPE : 'int';
BOOLEAN_TYPE : 'bool';
listType : SQUARES typeName SQUAREE;

indexing : varName SQUARES expression SQUAREE;


typeName : CHAR_TYPE|STRING_TYPE|FLOAT_TYPE|INT_TYPE|BOOLEAN_TYPE|listType;
varName : ID;
allData : BOOLEAN|NULL|CHAR|STRING|FLOAT|INT|expression;

statement : statementLine
            | whileStatement
            | forStatement
            | ifStatement
            | arithmeticStatement
            | functionStatement
            | classStatement
            | emptyStatement;

statementLine : (variableDeclaration 
                | assignStatement 
                | dowhileStatement 
                | importStatement 
                | printStatement) END_LINE;

emptyStatement : END_LINE;

variableDeclaration : VAR varName (':' typeName)? (EQUALS expression)?;


assignStatement : varName EQUALS expression;
arithmeticStatement : varName arithmeticOp (varName|INT)?;

operator : PLUS | MINUS | MULT | DIV | POW | MOD;

simpleExpression : varName
                        | (BOOLEAN | NULL | CHAR | STRING | FLOAT | INT);


block : END_LINE? CURLYS statementList CURLYE END_LINE?;
inBlock : END_LINE? CURLYS statementList CURLYE END_LINE?;

//Ciklusok

forStatement: 'for' BRACKETS (variableDeclaration ';' (expression|BOOLEAN)';'(assignStatement|expression)) BRACKETE inBlock;
whileStatement : 'while' BRACKETS (expression|BOOLEAN) BRACKETE inBlock;
dowhileStatement : 'do' inBlock 'while' BRACKETS (expression|BOOLEAN) BRACKETE;

//Elágazások

ifStatement : 'if' BRACKETS (expression|BOOLEAN) BRACKETE inBlock (elseifStatement|elseStatement)?;
elseifStatement : 'else if' BRACKETS (expression|BOOLEAN) BRACKETE inBlock (elseifStatement|elseStatement)?;
elseStatement: 'else' inBlock;

//Import

importStatement : 'import' STRING;

//function
parameter : (variableDeclaration | assignStatement);
functionStatement : 'function' ID BRACKETS parameter*? BRACKETE block;

//Osztályok
classStatement : 'class' ID block;

//print (tesztelési célra)
printStatement : 'print' BRACKETS (varName|allData) BRACKETE;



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
