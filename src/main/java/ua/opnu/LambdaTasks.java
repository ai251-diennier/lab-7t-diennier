package ua.opnu;

import java.util.Arrays;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class LambdaTasks {

    // Завдання 1: предикат для перевірки, чи є число простим
    public static final Predicate<Integer> IS_PRIME = n -> {
        if (n < 2) {
            return false;
        }
        for (int d = 2; d <= n / d; d++) {
            if (n % d == 0) {
                return false;
            }
        }
        return true;
    };

    // Завдання 2: студент не має заборгованостей (усі оцінки не менше 60)
    public static final Predicate<Student> HAS_NO_DEBTS =
            student -> Arrays.stream(student.getMarks()).allMatch(mark -> mark >= 60);

    // Завдання 4: вивід прізвища та імені студента
    public static final Consumer<Student> PRINT_FULL_NAME =
            student -> System.out.println(student.getSurname() + " " + student.getName());

    // Завдання 6: n -> 2^n (коректно для n від 0 до 30)
    public static final Function<Integer, Integer> POWER_OF_TWO = n -> 1 << n;

    // Завдання 7: цифра -> її назва
    public static final Function<Integer, String> DIGIT_NAME = n -> {
        String[] names = {"нуль", "один", "два", "три", "чотири",
                "п'ять", "шість", "сім", "вісім", "дев'ять"};
        return names[n];
    };

    // Завдання 2: фільтрація масиву студентів
    public static Student[] filter(Student[] input, Predicate<Student> predicate) {
        return Arrays.stream(input)
                .filter(predicate)
                .toArray(Student[]::new);
    }

    // Завдання 3: фільтрація за двома умовами
    public static Student[] filter(Student[] input, Predicate<Student> first,
                                   Predicate<Student> second) {
        return filter(input, first.and(second));
    }

    // Завдання 4: виконати дію для кожного студента
    public static void forEach(Student[] input, Consumer<Student> action) {
        for (Student student : input) {
            action.accept(student);
        }
    }

    // Завдання 5: дія виконується, тільки якщо умова істинна
    public static void forEachIf(int[] input, Predicate<Integer> predicate,
                                 Consumer<Integer> action) {
        for (int value : input) {
            if (predicate.test(value)) {
                action.accept(value);
            }
        }
    }

    // Завдання 6: застосувати функцію до кожного елемента
    public static int[] processArray(int[] input, Function<Integer, Integer> function) {
        int[] result = new int[input.length];
        for (int i = 0; i < input.length; i++) {
            result[i] = function.apply(input[i]);
        }
        return result;
    }

    // Завдання 7: перетворити цифри на рядки
    public static String[] stringify(int[] input, Function<Integer, String> function) {
        String[] result = new String[input.length];
        for (int i = 0; i < input.length; i++) {
            result[i] = function.apply(input[i]);
        }
        return result;
    }
}
