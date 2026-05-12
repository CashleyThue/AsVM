public class Opcode {
    public static final int PUSH = 0;
    public static final int POP = 1;
    public static final int COPY = 2;
    public static final int DUP = 3;

    public static final int ADD = 4;
    public static final int SUB = 5;
    public static final int MUL = 6;
    public static final int DIV = 7;

    public static final int PRINT = 8;

    public static final int LABEL = 9;
    public static final int JMP = 10;
    public static final int CMP = 11;
    public static final int JNZ = 12;
    public static final int JZ = 13;

    public static final int REG = 100;
    public static final int STK = 101;
    public static final int IMM = 102;
}