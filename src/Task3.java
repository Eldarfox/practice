import java.util.ArrayList;

public class Task3 {
    public static int countPizza(ArrayList<String> foods) {
        int count = 0;
        for (String food : foods) {
            if ("Pizza".equals(food)) {
                count++;
            }
        }
        return count;
    }
}
