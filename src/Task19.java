import java.util.ArrayList;

public class Task19 {
    public static ArrayList<Integer> convert(ArrayList<String> fruits) {
        ArrayList<Integer> result = new ArrayList<>();
        for (String f : fruits) {
            result.add(f.length());
        }
        return result;
    }
}
