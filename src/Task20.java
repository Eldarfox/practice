import java.util.ArrayList;

public class Task20 {
    public static void create() {
        ArrayList<ArrayList<String>> departments = new ArrayList<>();

        ArrayList<String> it = new ArrayList<>();
        it.add("Alice");
        it.add("Bob");

        ArrayList<String> hr = new ArrayList<>();
        hr.add("Eve");

        departments.add(it);
        departments.add(hr);

        System.out.println(departments);
    }
}
