import java.util.ArrayList;

public class Task14 {
    public static void replace(ArrayList<String> words) {
        for (int i = 0; i < words.size(); i++) {
            words.set(i, words.get(i).replaceAll("[AEIOUaeiou]", "*"));
        }
    }
}
