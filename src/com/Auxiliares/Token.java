
package com.Auxiliares;

public class Token {

    // Constantes para tipos de token

    public static final int CHAR = 0;
    public static final int ELSE = 1;
    public static final int FALSE = 2;
    public static final int IF = 3;
    public static final int INT = 4;
    public static final int MAIN = 5;
    public static final int OUT = 6;
    public static final int PRINTF = 7;
    public static final int RETURN = 8;
    public static final int STATIC = 9;
    public static final int VOID = 10;
    public static final int WHILE = 11;
    public static final int TRUE = 12;

    public static final int LITERALNUMERICO = 13;
    public static final int AT = 14;
    public static final int OP = 15;
    public static final int LOG = 16;
    public static final int RELOP = 17;
    public static final int LITERALSTRING = 18;
    public static final int LITERALCHAR = 19;
    public static final int PONTUACAO = 20;
    public static final int LITERALFLOAT = 21;
    public static final int BITWISE = 22;
    public static final int ID = 23;

    // Valor fim de Arquivo

    public static final int EOF = 100;

    // Valores para tokens RELOP(< > <= >=  == )

    public static final int LT = 1;
    public static final int LE = 2;
    public static final int GT = 3;
    public static final int GE = 4;
    public static final int EQ = 5;
    public static final int NE = 6;

    // Valores para tokens AUX

    public static final int ATR = 1;

    // Valores para tokens OP

    public static final int AD = 1;
    public static final int SUB = 2;
    public static final int DIV = 3;
    public static final int MUL = 4;
    public static final int EXP = 5;

    // Valores para tokens LOG

    public static final int AND = 1;
    public static final int OR = 2;
    public static final int NOT = 3;

    // Valores para tokens PONTUACAO

    public static final int AP = 1;
    public static final int FP = 2;
    public static final int AC = 3;
    public static final int FC = 4;
    public static final int PV = 5;
    public static final int VG = 6;

    public static final int SHL = 7;
    public static final int SHR = 8;


    // Atributos

    private int tipo;
    private Object valor;

    // Construtores

    public Token(int tipo, Object valor) {

        this.tipo = tipo;
        this.valor = valor;

    }

    public Token(int tipo) {

        this(tipo, null);

    }

    // M�todos para criar tokens

    public static Token EOF() {

        return new Token(EOF);

    }

    public int getTipo() {

        return this.tipo;

    }

    public Object getValor() {

        return this.valor;

    }

    public String toString() {

        String valorString = "-";

        switch (tipo) {

            case RELOP:
                valorString = tipoRelop((Integer) valor);
                break;

            case AT:
                valorString = "ATR";
                break;

            case OP:
                valorString = tipoOP((Integer) valor);
                break;

            case LOG:
                valorString = tipoLog((Integer) valor);
                break;

            case PONTUACAO:
                valorString = tipoPontuacao((Integer) valor);
                break;

            case BITWISE:
                valorString = tipoBitwise((Integer) valor);
                break;

            default: {

                if (valor != null) {

                    valorString = valor.toString().trim();

                }

            }

        }

        return "<" + tipoString() + ", " + valorString + ">";

    }

    private String tipoString() {
        return switch (tipo) {
            case CHAR -> "char";
            case ELSE -> "else";

            case FALSE -> "false";

            case TRUE -> "true";

            case IF -> "if";
            case INT -> "int";
            case MAIN -> "main";
            case OUT -> "out";
            case PRINTF -> "printf";
            case RETURN -> "return";
            case STATIC -> "static";
            case VOID -> "void";
            case WHILE -> "while";

            case LITERALNUMERICO -> "literalNumerico";

            case LITERALFLOAT -> "literalFloat";
            case LITERALSTRING -> "literalString";
            case LITERALCHAR -> "literalChar";
            case AT -> "at";
            case OP -> "op";
            case LOG -> "log";
            case RELOP -> "relop";

            case BITWISE -> "bitwise";

            case PONTUACAO -> "pontuacao";
            default -> "Erro";
        };
    }

    private String tipoRelop(Integer tipo1) {
        return switch (tipo1) {
            case LT -> "LT";
            case LE -> "LE";
            case GT -> "GT";
            case GE -> "GE";
            case EQ -> "EQ";
            case NE -> "NE";
            default -> "Erro";
        };
    }

    private String tipoOP(Integer tipo1) {
        return switch (tipo1) {
            case AD -> "+";
            case SUB -> "-";
            case MUL -> "*";
            case DIV -> "/";
            case EXP -> "^";
            default -> "Erro";
        };
    }

    private String tipoLog(Integer tipo1) {
        return switch (tipo1) {
            case AND -> "&&";
            case OR -> "||";
            case NOT -> "!";
            default -> "Erro";
        };
    }

    private String tipoBitwise(Integer bitwise) {
        return switch (bitwise) {
            case SHL -> "<<";
            case SHR -> ">>";
            default -> "Erro";
        };
    }


    private String tipoPontuacao(Integer valor2) {
        return switch (valor2) {
            case AP -> "(";
            case FP -> ")";
            case AC -> "{";
            case FC -> "}";
            case PV -> ";";
            case VG -> ",";
            default -> "Erro";
        };
    }

}
