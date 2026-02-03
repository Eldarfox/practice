import java.util.ArrayList;

public class Task13 {
    public static String find(ArrayList<String> songs) {
        String min = songs.get(0);
        for (String s : songs) {
            if (s.length() < min.length()) {
                min = s;
            }
        }
        return min;
    }
}
