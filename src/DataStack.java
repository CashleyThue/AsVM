import java.util.Stack;

public class DataStack {
    private Stack<Integer> stack = new Stack<Integer>();
    public int[] regs = {0,0,0};

    public void push(int input) {
        stack.push(input);
    }

    public int pop() {
        return stack.pop();
    }

    public int peek() {
        return stack.peek();
    }

    public void dupe(int targetType, int num, int targetType2, int num2) {
        int value = 0;

        switch (targetType) {
            case Opcode.REG:
                value = regs[num];
                break;
        
            case Opcode.STK:
                value = stack.peek();
                break;

            case Opcode.IMM:
                value = num;
                break;
        }

        switch (targetType2) {
            case Opcode.REG:
                regs[num2] = value;
                break;
        }
    }

    public void debug() {
        System.out.println("Stack:");

        for (int num : stack) {
            System.out.println(num);
        }

        System.out.println("Regs:");

        for (int num : regs) {
            System.out.print(num + ", ");
        }
        System.out.println();
    }
}
