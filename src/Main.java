import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

class List7 {
    static final Scanner scanner = new Scanner(System.in);
    static final Random random = new Random();
    static final int LIST_SIZE = 1_000_000;
    static final int OPS_COUNT = 10_000;

    static void main(String[] args) {
        System.out.println("Task 2a");
        runTask2a();

        System.out.println("Task 2b");
        runTask2b();

        System.out.println("Task 2c");
        runTask2c();

        System.out.println("Task 2d");
        testAccess();

        System.out.println("Task 2e");
        testInsertBeginning();

        System.out.println("Task 2f");
        testInsertRandom();

        System.out.println("Task 2g");
        testDeleteBeginning();

        System.out.println("Task 2h");
        System.out.println("ArrayList faster for random access.");
        System.out.println("LinkedList faster for beginning modifications.");

        System.out.println("Task 2i");
        System.out.println(countVowels("Hello World"));

        System.out.println("Task 2j");
        System.out.println(isPrime(7));

        System.out.println("Task 2k");
        int[] arr = {10, 5, 20, 8, 15};
        System.out.println(findSecondLargest(arr));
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

    static void testAccess() {
        List<Integer> arrayList = new ArrayList<>();
        List<Integer> linkedList = new LinkedList<>();
        populateList(arrayList, LIST_SIZE);
        populateList(linkedList, LIST_SIZE);

        long startArray = System.currentTimeMillis();
        for (int i = 0; i < OPS_COUNT; i++) {
            arrayList.get(random.nextInt(LIST_SIZE));
        }
        long endArray = System.currentTimeMillis();

        long startLinked = System.currentTimeMillis();
        for (int i = 0; i < OPS_COUNT; i++) {
            linkedList.get(random.nextInt(LIST_SIZE));
        }
        long endLinked = System.currentTimeMillis();

        System.out.println(endArray - startArray);
        System.out.println(endLinked - startLinked);
    }

    static void testInsertBeginning() {
        List<Integer> arrayList = new ArrayList<>();
        List<Integer> linkedList = new LinkedList<>();
        populateList(arrayList, LIST_SIZE);
        populateList(linkedList, LIST_SIZE);

        long startArray = System.currentTimeMillis();
        for (int i = 0; i < OPS_COUNT; i++) {
            arrayList.add(0, 100);
        }
        long endArray = System.currentTimeMillis();

        long startLinked = System.currentTimeMillis();
        for (int i = 0; i < OPS_COUNT; i++) {
            linkedList.add(0, 100);
        }
        long endLinked = System.currentTimeMillis();

        System.out.println(endArray - startArray);
        System.out.println(endLinked - startLinked);
    }

    static void testInsertRandom() {
        List<Integer> arrayList = new ArrayList<>();
        List<Integer> linkedList = new LinkedList<>();
        populateList(arrayList, LIST_SIZE);
        populateList(linkedList, LIST_SIZE);

        long startArray = System.currentTimeMillis();
        for (int i = 0; i < OPS_COUNT; i++) {
            arrayList.add(random.nextInt(arrayList.size()), 100);
        }
        long endArray = System.currentTimeMillis();

        long startLinked = System.currentTimeMillis();
        for (int i = 0; i < OPS_COUNT; i++) {
            linkedList.add(random.nextInt(linkedList.size()), 100);
        }
        long endLinked = System.currentTimeMillis();

        System.out.println(endArray - startArray);
        System.out.println(endLinked - startLinked);
    }

    static void testDeleteBeginning() {
        List<Integer> arrayList = new ArrayList<>();
        List<Integer> linkedList = new LinkedList<>();
        populateList(arrayList, LIST_SIZE);
        populateList(linkedList, LIST_SIZE);

        long startArray = System.currentTimeMillis();
        for (int i = 0; i < OPS_COUNT; i++) {
            arrayList.remove(0);
        }
        long endArray = System.currentTimeMillis();

        long startLinked = System.currentTimeMillis();
        for (int i = 0; i < OPS_COUNT; i++) {
            linkedList.remove(0);
        }
        long endLinked = System.currentTimeMillis();

        System.out.println(endArray - startArray);
        System.out.println(endLinked - startLinked);
    }

    static void populateList(List<Integer> list, int size) {
        for (int i = 0; i < size; i++) {
            list.add(i);
        }
    }

    static int countVowels(String input) {
        int count = 0;
        String lower = input.toLowerCase();
        for (char c : lower.toCharArray()) {
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                count++;
            }
        }
        return count;
    }

    static boolean isPrime(int number) {
        if (number <= 1) return false;
        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) return false;
        }
        return true;
    }

    static int findSecondLargest(int[] arr) {
        if (arr.length < 2) return Integer.MIN_VALUE;

        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int num : arr) {
            if (num > largest) {
                secondLargest = largest;
                largest = num;
            } else if (num > secondLargest && num != largest) {
                secondLargest = num;
            }
        }
        return secondLargest;
    }
}