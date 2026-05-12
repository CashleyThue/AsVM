public class ALU {
    DataStack stack;

    public ALU(DataStack stack) {
        this.stack = stack;
    }

    public void add() {
        int val2 = stack.pop();
        int val1 = stack.pop();

        stack.push(val1 + val2);
    }

    public void sub() {
        int val2 = stack.pop();
        int val1 = stack.pop();

        stack.push(val1 - val2);
    }

    public void mul() {
        int val2 = stack.pop();
        int val1 = stack.pop();

        stack.push(val1 * val2);
    }

    public void div() {
        int val2 = stack.pop();
        int val1 = stack.pop();

        stack.push(val1 / val2);
    }
}
