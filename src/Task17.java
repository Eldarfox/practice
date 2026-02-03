import java.util.ArrayList;

public class Task17 {
    public static void remove(ArrayList<String> names) {
        names.removeIf(n -> n == null);
    }
}
