import java.util.ArrayList;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        // ---------- Task1 ------
        ArrayList<String> books1 = new ArrayList<>(Arrays.asList(
                "Harry Potter", "Hobbit"
        ));
        ArrayList<String> books2 = new ArrayList<>(Arrays.asList(
                "Hobbit", "Dune"
        ));
        System.out.println("------------task1-------------");
        System.out.println(Task1.mergeUnique(books1, books2));

        // ------ Task2 ----------
        ArrayList<String> movies = new ArrayList<>(Arrays.asList(
                "Batman", "Men in Black", "Dexter"
        ));
        System.out.println("------------task2-------------");
        System.out.println(Task2.findLongestTitle(movies));

        // ---------- Task3 --------
        ArrayList<String> foods = new ArrayList<>(Arrays.asList(
                "Pizza", "Burger", "Pizza", "Pasta"
        ));
        System.out.println("------------task3-------------");
        System.out.println(Task3.countPizza(foods));

        // ------- Task4 ----------
        ArrayList<String> fruits = new ArrayList<>(Arrays.asList(
                "Apple", "Banana", "Orange", "Banana"
        ));
        Task4.removeBanana(fruits);
        System.out.println("------------task4-------------");
        System.out.println(fruits);

        // ----- Task5 ----------
        ArrayList<String> colors = new ArrayList<>(Arrays.asList(
                "Red", "Green", "Blue"
        ));
        Task5.replace(colors);
        System.out.println("------------task5-------------");
        System.out.println(colors);

        // ---- Task6 ----------
        ArrayList<String> sports = new ArrayList<>(Arrays.asList(
                "Football", "Tennis", "Basketball"
        ));
        System.out.println("------------task6-------------");
        System.out.println(Task6.containsSublist(sports));

        // ---------- Task7 -----
        ArrayList<String> flowers = new ArrayList<>(Arrays.asList(
                "Rose", "Tulip", "Rose", "Lily"
        ));
        System.out.println("------------task7-------------");
        Task7.findIndexes(flowers);

        // ------ Task8 ----------
        ArrayList<String> animals = new ArrayList<>(Arrays.asList(
                "Cat", "Dog", "Cat", "Horse"
        ));
        System.out.println("------------task8-------------");
        System.out.println(Task8.remove(animals));

        // --------- Task9 ---------
        ArrayList<String> cities = new ArrayList<>(Arrays.asList(
                "Paris", "London", "Rome"
        ));
        System.out.println("------------task9-------------");
        System.out.println(Arrays.toString(Task9.convert(cities)));

        // ------- Task10 ----------
        Integer[] numbers = {1, 2, 3, 4};
        System.out.println("------------task10-------------");
        System.out.println(Task10.convert(numbers));

        // -------- Task11 ----------
        ArrayList<String> c1 = new ArrayList<>(Arrays.asList(
                "USA", "Canada", "Mexico"
        ));
        ArrayList<String> c2 = new ArrayList<>(Arrays.asList(
                "Canada", "Brazil", "USA"
        ));
        System.out.println("------------task11-------------");
        System.out.println(Task11.find(c1, c2));

        // -------- Task12 ----------
        ArrayList<String> names = new ArrayList<>(Arrays.asList(
                "Asema", "Nurs", "Eldar", "Daud"
        ));
        Task12.remove(names);
        System.out.println("------------task12-------------");
        System.out.println(names);

        // -------- Task13 ----------
        ArrayList<String> songs = new ArrayList<>(Arrays.asList(
                "One", "Yesterday", "Hey"
        ));
        System.out.println("------------task13-------------");
        System.out.println(Task13.find(songs));

        // ---------- Task14 --------
        ArrayList<String> words = new ArrayList<>(Arrays.asList(
                "Apple", "Orange"
        ));
        Task14.replace(words);
        System.out.println("------------task14-------------");
        System.out.println(words);

        // ---------- Task15 --------
        ArrayList<Integer> nums = new ArrayList<>(Arrays.asList(
                1, 2, 3, 4, 5
        ));
        System.out.println("------------task15-------------");
        Task15.split(nums);

        // -------- Task16 ----------
        ArrayList<String> days = new ArrayList<>(Arrays.asList(
                "Mon", "Tue", "Wed", "Thu", "Fri"
        ));
        Task16.rotate(days);
        System.out.println("------------task16-------------");
        System.out.println(days);

        // -------- Task17 ----------
        ArrayList<String> students = new ArrayList<>(Arrays.asList(
                "Alex", null, "Bob", null
        ));
        Task17.remove(students);
        System.out.println("------------task17-------------");
        System.out.println(students);

        // -------- Task18 ----------
        ArrayList<String> films = new ArrayList<>(Arrays.asList(
                "Up", "Inception", "Interstellar"
        ));
        System.out.println("------------task18-------------");
        System.out.println(Task18.find(films));

        // --------- Task19 ----------
        ArrayList<String> fruits2 = new ArrayList<>(Arrays.asList(
                "Apple", "Banana"
        ));
        System.out.println("------------task19-------------");
        System.out.println(Task19.convert(fruits2));

        // --------- Task20 --------
        System.out.println("------------task20-------------");
        Task20.create();
    }
}
