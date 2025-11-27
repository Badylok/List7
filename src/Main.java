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
}