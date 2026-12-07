package sorting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class BubbleSortTest {
    public static void main(String[] args) {
        BubbleSort<Integer> bubbleSort = new BubbleSort<>(Integer::compareTo);
        List<Integer> input = new ArrayList<>(
                Arrays.asList(5, 2, 8, 1, 3)
        );
        List<Integer> reflectedInput = new ArrayList<>(
                Arrays.asList(8, 5, 3, 2, 1)
        );
        List<Integer> repeatInput = new ArrayList<>(
                Arrays.asList(3, 1, 3, 2, 1)
        );
        List<Integer> repeatExpected = Arrays.asList(1, 1, 2, 3, 3);
        List<Integer> expected = Arrays.asList(1, 2, 3, 5, 8);
        List<Integer> result = bubbleSort.sort(input);
        List<Integer> looner = bubbleSort.sort(new ArrayList<>(
                Arrays.asList(5)
        ));

        List<Integer> empty = bubbleSort.sort(new ArrayList<>());
        repeatInput = bubbleSort.sort(repeatInput);
        System.out.println("Input: " + input);
        System.out.println("Expected: " + expected);
        System.out.println("Actual: " + result);
        System.out.println("Sorting: " +
                (result.equals(expected) ? "PASSED" : "FAILED"));
        System.out.println("Same collection: " +
                (result == input ? "PASSED" : "FAILED"));
        result = bubbleSort.sort(reflectedInput);
        System.out.println("Reflected collection: " +
                (reflectedInput.equals(expected) ? "PASSED" : "FAILED"));
        System.out.println("Repeated collection: "+
                (repeatInput.equals(repeatExpected) ? "PASSED":"FAILED"));
        System.out.println("Looner collection: " +
                (looner.size() == 1 && looner.get(0) == 5 ? "PASSED" : "FAILED"));
        System.out.println("Empty collection: " +
                (empty.size() == 0 ? "PASSED" : "FAILED"));
    }
}
