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

// if(a is greater than b)

GREATER : '>'|('is greater than');
GREATEREQ: '>='|('is greater or equal to');
LESS : '<'|('is less than');
LESSEQ: '<='|('is less or equal to');
EQUAL : '=='|('is equal to');
NEQUAL : '!='|('is not equal to');
logicalOp : (GREATER|GREATEREQ|LESS|LESSEQ|EQUAL|NEQUAL);
condition : simpleExpression logicalOp simpleExpression;

//expr: expr logical_op expr |
//         expr arithmetic_op expr |
//         LPAREN expr RPAREN |
//         INT;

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
            | elseifStatement
            | elseStatement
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
                        | (condition | BOOLEAN | NULL | CHAR | STRING | FLOAT | INT);


expression : (simpleExpression (operator expression)*)
            |(BRACKETS simpleExpression (operator expression)* BRACKETE (operator expression)*?);

/*
expression

   :  expression  POW expression

   |  expression  (TIMES | DIV)  expression

   |  expression  (PLUS | MINUS) expression

   |  LPAREN expression RPAREN

   |  (PLUS | MINUS)* atom

   ;
 */


block : END_LINE? CURLYS statementList CURLYE;

//Ciklusok

forStatement: 'for' BRACKETS (variableDeclaration ';' (condition|BOOLEAN)';'statement) BRACKETE block;
whileStatement : 'while' BRACKETS condition|condition BRACKETE block;
dowhileStatement : 'do' block 'while' BRACKETS condition|BOOLEAN BRACKETE;

//Elágazások

ifStatement : 'if' BRACKETS (condition|BOOLEAN) BRACKETE block (elseifStatement|elseStatement)?;
elseifStatement : 'else if' BRACKETS condition|BOOLEAN BRACKETE block (elseifStatement|elseStatement)?;
elseStatement: 'else' block;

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
WHITESPACE : ('\t'|' '|'\r') -> skip;

//Szemantikai elemzés
//Képernyő-, egyébtervek
//Note to self: a fő futtatóból kivehető az OOP/classok/main function
