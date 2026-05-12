import java.util.HashMap;
import java.util.Map;

public class Compiler {
    public static void compile(
        String input,
        BytecodeProgram program
    ) {
        Map<String, Integer> labels = new HashMap<>();
        String[] lines = input.split("\n");

        int ip = 0;

        for (String line : lines) {
            line = line.trim();

            if (line.isEmpty()) {
                continue;
            }

            String[] tokens = line.trim().split("\\s+");
            String opcode = tokens[0];

            switch (opcode) {
                case "LABEL":
                    labels.put(tokens[1], ip);
                    break;

                case "PUSH":
                    ip += 3;
                    break;

                case "POP", "ADD", "SUB", "MUL", "DIV", "PRINT", "DUP", "CMP":
                    ip += 1;
                    break;

                case "COPY":
                    ip += 5;
                    break;

                case "JMP", "JNZ", "JZ":
                    ip += 2;
                    break;
                default:
                    throw new RuntimeException(
                            "Unknown opcode: " + opcode
                    );
            }
        }

        for (String line : lines) {
            line = line.trim();

            if (line.isEmpty()) {
                continue;
            }

            String[] tokens = line.trim().split("\\s+");
            String opcode = tokens[0];

            switch(opcode) {
                case "PUSH":
                    program.emit(Opcode.PUSH);

                    emitOperand(tokens[1], program);
                    break;
                case "POP":
                    program.emit(Opcode.POP);
                    break;
                case "COPY":
                    program.emit(Opcode.COPY);

                    emitOperand(tokens[1], program);
                    emitOperand(tokens[2], program);
                    break;
                case "DUP":
                    program.emit(Opcode.DUP);
                    break;
                case "ADD":
                    program.emit(Opcode.ADD);
                    break;
                case "SUB":
                    program.emit(Opcode.SUB);
                    break;
                case "MUL":
                    program.emit(Opcode.MUL);
                    break;
                case "DIV":
                    program.emit(Opcode.DIV);
                    break;
                case "PRINT":
                    program.emit(Opcode.PRINT);
                    break;
                case "JMP":
                    program.emit(Opcode.JMP);
                    program.emit(labels.get(tokens[1]));
                    break;
                case "CMP":
                    program.emit(Opcode.CMP);
                    break;
                case "JZ":
                    program.emit(Opcode.JZ);
                    program.emit(labels.get(tokens[1]));
                    break;
                case "JNZ":
                    program.emit(Opcode.JNZ);
                    program.emit(labels.get(tokens[1]));
                    break;
                case "LABEL":
                    continue;
                default:
                    throw new RuntimeException(
                            "Unknown opcode: " + opcode
                    );
            }
        }
    }

    private static void emitOperand(
            String token,
            BytecodeProgram program
    ) {
        if (token.startsWith("R")) {
            program.emit(Opcode.REG);
            program.emit(Integer.parseInt(token.substring(1)));
        } else if (token.equals("STK")) {
            program.emit(Opcode.STK);
            program.emit(0);
        } else {
            program.emit(Opcode.IMM);
            program.emit(Integer.parseInt(token));
        }
    }
}
