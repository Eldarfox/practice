import java.util.ArrayList;

public class Task15 {
    public static void split(ArrayList<Integer> nums) {
        ArrayList<Integer> even = new ArrayList<>();
        ArrayList<Integer> odd = new ArrayList<>();

        for (int n : nums) {
            if (n % 2 == 0) even.add(n);
            else odd.add(n);
        }

        System.out.println(even);
        System.out.println(odd);
    }
}
