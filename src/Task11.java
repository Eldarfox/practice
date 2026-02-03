import java.util.ArrayList;

public class Task11 {
    public static ArrayList<String> find(ArrayList<String> a, ArrayList<String> b) {
        ArrayList<String> result = new ArrayList<>();
        for (String s : a) {
            if (b.contains(s) && !result.contains(s)) {
                result.add(s);
            }
        }
        return result;
    }
}
