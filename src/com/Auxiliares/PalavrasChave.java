package com.Auxiliares;

public class PalavrasChave {

    private static final String CHAR = "char";
    private static final String ELSE = "else";
    private static final String FALSE = "false";
    private static final String TRUE = "true";
    private static final String INT = "int";
    private static final String IF = "if";
    private static final String MAIN = "main";
    private static final String OUT = "out";
    private static final String PRINTF = "printf";
    private static final String RETURN = "return";
    private static final String STATIC = "static";
    private static final String VOID = "void";
    private static final String WHILE = "while";

    public static boolean isPalavraChave(StringBuffer palavra) {

        String palavra1 = palavra.toString().toLowerCase();

        return palavra1.equals(CHAR) ||
                palavra1.equals(ELSE) ||
                palavra1.equals(FALSE) ||
                palavra1.equals(INT) ||
                palavra1.equals(IF) ||
                palavra1.equals(MAIN) ||
                palavra1.equals(OUT) ||
                palavra1.equals(PRINTF) ||
                palavra1.equals(RETURN) ||
                palavra1.equals(STATIC) ||
                palavra1.equals(VOID) ||
                palavra1.equals(WHILE) ||
                palavra1.equals(TRUE);

    }

    public static int tipoPalavraChave(StringBuffer palavra) {
        String palavra1 = palavra.toString().toLowerCase();

        return switch (palavra1) {
            case CHAR -> Token.CHAR;
            case TRUE -> Token.TRUE;
            case ELSE -> Token.ELSE;
            case FALSE -> Token.FALSE;
            case INT -> Token.INT;
            case IF -> Token.IF;
            case MAIN -> Token.MAIN;
            case OUT -> Token.OUT;
            case PRINTF -> Token.PRINTF;
            case RETURN -> Token.RETURN;
            case STATIC -> Token.STATIC;
            case VOID -> Token.VOID;
            case WHILE -> Token.WHILE;
            default -> -1; //retorna quando não for palavra chave
        };
    }
}
