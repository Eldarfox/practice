import java.util.ArrayList;

public class Task18 {
    public static String find(ArrayList<String> movies) {
        String first = "", second = "";

        for (String m : movies) {
            if (m.length() > first.length()) {
                second = first;
                first = m;
            } else if (m.length() > second.length() && !m.equals(first)) {
                second = m;
            }
        }
        return second;
    }
}
