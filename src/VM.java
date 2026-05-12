import java.io.FileReader;
import java.io.IOException;

public class VM {
    public static void main(String[] args) throws IOException {
        var stack = new DataStack();
        var alu = new ALU(stack);
        var io = new IO(stack);
        var bytecode = new BytecodeProgram();
        
        String code;
        try (FileReader reader = new FileReader(args[0])) {
            code = String.join("\n", reader.readAllLines());
        }

        Compiler.compile(code, bytecode);

        execute(bytecode, stack, alu, io, stack.regs);
    }

    public static void execute(
            BytecodeProgram program,
            DataStack stack,
            ALU alu,
            IO io,
            int[] regs
    ) {
        boolean zeroFlag = false;
        int ip = 0;

        while (ip < program.size()) {
            int opcode =
                    program.get(ip++);

            switch (opcode) {
                case Opcode.PUSH:
                    int type =
                            program.get(ip++);
                    int val =
                            program.get(ip++);

                    switch (type) {
                        case Opcode.IMM:
                            stack.push(val);
                            break;
                        case Opcode.REG:
                            stack.push(regs[val]);
                            break;
                        case Opcode.STK:
                            stack.push(stack.peek());
                            break;
                    }
                    break;

                case Opcode.POP:
                    stack.pop();
                    break;

                case Opcode.COPY:
                    int fromType =
                            program.get(ip++);
                    int fromVal =
                            program.get(ip++);
                    int toType =
                            program.get(ip++);
                    int toVal =
                            program.get(ip++);
                    int temp = 0;

                    // resolve source
                    switch (fromType) {
                        case Opcode.IMM:
                            temp = fromVal;
                            break;
                        case Opcode.REG:
                            temp = regs[fromVal];
                            break;
                        case Opcode.STK:
                            temp = stack.peek();
                            break;
                    }

                    // write destination
                    if (toType == Opcode.REG) {
                        regs[toVal] = temp;
                    }

                    break;
                case Opcode.DUP:
                    stack.push(stack.peek());
                case Opcode.ADD:
                    alu.add();
                    break;
                case Opcode.SUB:
                    alu.sub();
                    break;
                case Opcode.MUL:
                    alu.mul();
                    break;
                case Opcode.DIV:
                    alu.div();
                    break;
                case Opcode.PRINT:
                    io.print();
                    break;
                case Opcode.JMP:
                    ip = program.get(ip++);
                    break;
                case Opcode.CMP:
                    int b = stack.pop();
                    int a = stack.pop();

                    zeroFlag = (a == b);
                    break;
                case Opcode.JZ:
                    if (zeroFlag) {
                        int addr = program.get(ip++);
                        ip = addr;
                    }
                    break;
                case Opcode.JNZ:

                    if (!zeroFlag) {
                        int addr = program.get(ip++);
                        ip = addr;
                    }
                    break;
            }
        }
    }
}