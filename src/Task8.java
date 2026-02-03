import java.util.ArrayList;

public class Task8 {
    public static ArrayList<String> remove(ArrayList<String> animals) {
        ArrayList<String> result = new ArrayList<>();
        for (String a : animals) {
            if (!result.contains(a)) {
                result.add(a);
            }
        }
        return result;
    }
}
