package sorting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class EvenOnlySortingTest {
    public static void main(String[] args) {
        EvenOnlySort<Integer> evenOnlySort = new EvenOnlySort<>(
                new HeapSort<>(Integer::compareTo),
                Integer::longValue
        );
        //Четные и нечетные вперемешку
        List<Integer> input = new ArrayList<>(
                Arrays.asList(5, 8, 3, 2, 7, 4, 1, 6)
        );
        List<Integer> expected = Arrays.asList(5, 2, 3, 4, 7, 6, 1, 8);
        //Все четные
        List<Integer> allEven = new ArrayList<>(
                Arrays.asList(8, 6, 4, 2)
        );
        List<Integer> allEvenExpected = Arrays.asList(2, 4, 6, 8);
        //Все нечетные
        List<Integer> allOdd = new ArrayList<>(
                Arrays.asList(7, 5, 3, 1)
        );
        //Повторяющиеся элементы
        List<Integer> repeated = new ArrayList<>(
                Arrays.asList(5, 8, 3, 2, 7, 4, 1, 2, 8)
        );
        List<Integer> repeatedExpected = Arrays.asList(5, 2, 3, 2, 7, 4, 1, 8, 8);
        //Тесты
        List<Integer> result = evenOnlySort.sort(input);
        List<Integer> evenResult = evenOnlySort.sort(allEven);
        List<Integer> oddResult = evenOnlySort.sort(allOdd);
        List<Integer> repeatedResult = evenOnlySort.sort(repeated);
        System.out.println("Repeated actual: "+repeatedResult);
        System.out.println("Repeated expected: "+repeatedExpected);
        //Вывод
        System.out.println("Mixed collection: " +
                (result.equals(expected) ? "PASSED" : "FAILED"));
        System.out.println("All even: " +
                (evenResult.equals(allEvenExpected) ? "PASSED" : "FAILED"));
        System.out.println("Repeated elements: " +
                (repeatedResult.equals(repeatedExpected) ? "PASSED" : "FAILED"));
        System.out.println("Same collection: " +
                (result == input ? "PASSED" : "FAILED"));
        System.out.println("Input: " + input);
        System.out.println("Actual: " + result);
        System.out.println("Expected: " + expected);
    }
}
