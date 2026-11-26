package ua.opnu;

import java.util.Arrays;
import java.util.function.Predicate;

public class Main {

    public static void main(String[] args) {
        int[] numbers = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9};

        System.out.println("Завдання 1: прості числа");
        LambdaTasks.forEachIf(numbers, LambdaTasks.IS_PRIME, System.out::println);

        Student[] students = {
            new Student("Шевченко", "Тарас", "АІ-231", new int[]{90, 85, 77}),
            new Student("Франко", "Іван", "АІ-231", new int[]{95, 55, 80}),
            new Student("Українка", "Леся", "АІ-232", new int[]{100, 98, 99}),
            new Student("Коцюбинський", "Михайло", "АІ-232", new int[]{40, 50, 70})
        };

        System.out.println("\nЗавдання 2: студенти без заборгованостей");
        Arrays.stream(LambdaTasks.filter(students, LambdaTasks.HAS_NO_DEBTS))
                .forEach(System.out::println);

        System.out.println("\nЗавдання 3: без заборгованостей і з групи АІ-231");
        Predicate<Student> fromGroup = student -> student.getGroup().equals("АІ-231");
        Arrays.stream(LambdaTasks.filter(students, LambdaTasks.HAS_NO_DEBTS, fromGroup))
                .forEach(System.out::println);

        System.out.println("\nЗавдання 4: прізвище та ім'я");
        LambdaTasks.forEach(students, LambdaTasks.PRINT_FULL_NAME);

        System.out.println("\nЗавдання 5: квадрати парних чисел");
        LambdaTasks.forEachIf(numbers, n -> n % 2 == 0, n -> System.out.println(n * n));

        System.out.println("\nЗавдання 6: степені двійки");
        System.out.println(Arrays.toString(
                LambdaTasks.processArray(numbers, LambdaTasks.POWER_OF_TWO)));

        System.out.println("\nЗавдання 7: назви цифр");
        System.out.println(Arrays.toString(
                LambdaTasks.stringify(numbers, LambdaTasks.DIGIT_NAME)));
    }
}
