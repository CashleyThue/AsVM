import java.util.ArrayList;
import java.util.List;

public class BytecodeProgram {

    private final List<Integer> code =
            new ArrayList<>();

    public void emit(int value) {
        code.add(value);
    }

    public int get(int index) {
        return code.get(index);
    }

    public int size() {
        return code.size();
    }

    public List<Integer> getCode() {
        return code;
    }

    @Override
    public String toString() {
        return code.toString();
    }
}