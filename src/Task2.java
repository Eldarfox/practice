import java.util.ArrayList;

public class Task2 {
    public static String findLongestTitle(ArrayList<String> movies) {
        String longest = movies.get(0);

        for (String movie : movies) {
            if (movie.length() > longest.length()) {
                longest = movie;
            }
        }

        return longest;
    }
}
