import java.util.ArrayList;

public class Task6 {
    public static boolean containsSublist(ArrayList<String> sports) {
        ArrayList<String> sub = new ArrayList<>();
        sub.add("Football");
        sub.add("Tennis");
        return sports.containsAll(sub);
    }
}
