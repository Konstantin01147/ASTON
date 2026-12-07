package sorting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class HeapSortTest {
    public static void main(String[] args) {
        HeapSort<Integer> heapSort = new HeapSort<>(Integer::compareTo);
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
        List<Integer> result = heapSort.sort(input);
        List<Integer> looner = heapSort.sort(new ArrayList<>(
                Arrays.asList(5)
        ));

        List<Integer> empty = heapSort.sort(new ArrayList<>());
        repeatInput = heapSort.sort(repeatInput);
        HeapSort<Integer> sorter = new HeapSort<>(Integer::compareTo);

        System.out.println("Input: " + input);
        System.out.println("Expected: " + expected);
        System.out.println("Actual: " + result);
        System.out.println("Reflected: " + reflectedInput);
        System.out.println("Repeated: " + repeatInput);
        System.out.println("Sorting: " +
                (result.equals(expected) ? "PASSED" : "FAILED"));
        System.out.println("Same collection: " +
                (result == input ? "PASSED" : "FAILED"));
        result = heapSort.sort(reflectedInput);
        System.out.println("Reflected collection: " +
                (reflectedInput.equals(expected) ? "PASSED" : "FAILED"));
        System.out.println("Repeated collection: " +
                (repeatInput.equals(repeatExpected) ? "PASSED" : "FAILED"));
        System.out.println("Looner collection: " +
                (looner.size() == 1 && looner.get(0) == 5 ? "PASSED" : "FAILED"));
        System.out.println("Empty collection: " +
                (empty.size() == 0 ? "PASSED" : "FAILED"));
    }
}
