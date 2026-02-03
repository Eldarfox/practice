import java.util.ArrayList;

public class Task12 {
    public static void remove(ArrayList<String> names) {
        names.removeIf(n -> n.length() % 2 == 0);
    }
}
