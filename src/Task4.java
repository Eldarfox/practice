import java.util.ArrayList;

public class Task4 {
    public static void removeBanana(ArrayList<String> fruits) {
        fruits.removeIf(fruit -> "Banana".equals(fruit));
    }
}
