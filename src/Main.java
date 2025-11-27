import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

class List7 {
    static final Scanner scanner = new Scanner(System.in);
    static final Random random = new Random();

    static void main(String[] args) {
        System.out.println("Task 2a");
        runTask2a();

        System.out.println("Task 2b");
        runTask2b();

        System.out.println("Task 2c");
        runTask2c();
    }

    static void runTask2a() {
        List<String> names = new ArrayList<>();
        names.add("Anna");
        names.add("Bartek");
        names.add("Kasia");
        names.add("Dawid");
        names.add("Ewa");

        while (!names.isEmpty()) {
            for (String name : names) {
                System.out.print(name + " ");
            }
            System.out.println();
            names.remove(0);
        }
    }

    static void runTask2b() {
        System.out.print("Enter n: ");
        int n = 0;
        if (scanner.hasNextInt()) {
            n = scanner.nextInt();
        } else {
            scanner.next();
        }

        List<Integer> numbers = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            numbers.add(random.nextInt(10) + 1);
        }

        System.out.println(numbers);

        int size = numbers.size();
        for (int i = 0; i < size / 2; i++) {
            int temp = numbers.get(i);
            numbers.set(i, numbers.get(size - 1 - i));
            numbers.set(size - 1 - i, temp);
        }

        System.out.println(numbers);
    }

    static void runTask2c() {
        List<String> words = new ArrayList<>();
        words.add("I");
        words.add("love");
        words.add("chocolate");
        words.add("ice");
        words.add("cream");

        StringBuilder sentence = new StringBuilder();
        for (int i = 0; i < words.size(); i++) {
            sentence.append(words.get(i));
            if (i < words.size() - 1) {
                sentence.append(" ");
            }
        }
        System.out.println(sentence.toString());
    }
}