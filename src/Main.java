import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("Task 1");
        List<Integer> nums = new ArrayList<>(List.of(1, 1, 2, 3, 4, 4, 5, 5, 6, 7));

        for (Integer num : nums) {

            if (num % 2 != 0 ) {
                System.out.print(num + " ");
            }
        }
        System.out.println();
        System.out.println("Task 2");

        Collections.sort(nums);
        int a = 0;
        for (Integer num : nums) {

            if (num % 2 == 0 && num != a ) {
                a = num;
                System.out.print(num + " ");
            }
        }
        System.out.println();
        System.out.println("Task 3");

        List<String> text = new ArrayList<>(List.of("Кирилл","Кирилл","Мама","Саша","Папа","Папа"));
        Set<String> uniqueText = new HashSet<>(text);
        System.out.println(uniqueText);

        System.out.println();
        System.out.println("Task 4");

        List<String> strings = new ArrayList<>(List.of("один", "два", "два", "три", "три", "три"));

        Map<String, Integer> wordCounts = new HashMap<>();

        for (String word : strings) {
            wordCounts.put(word, wordCounts.getOrDefault(word, 0) + 1);
        }

        for (int count : wordCounts.values()) {
            System.out.println(count);
        }
    }
}