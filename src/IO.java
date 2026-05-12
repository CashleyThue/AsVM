public class IO {
    DataStack stack;

    public IO(DataStack stack) {
        this.stack = stack;
    }

    public void print() {
        System.out.println(stack.pop());
    }
}
