import java.util.ArrayList;

public class Task1 {
    public static ArrayList<String> mergeUnique(
            ArrayList<String> list1,
            ArrayList<String> list2
    ) {
        ArrayList<String> result = new ArrayList<>();

        for (String i : list1) {
            if (!result.contains(i)) {
                result.add(i);
            }
        }

        for (String i : list2) {
            if (!result.contains(i)) {
                result.add(i);
            }
        }

        return result;
    }
}
