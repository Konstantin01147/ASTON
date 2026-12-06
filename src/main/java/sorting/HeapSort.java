package sorting;

import java.lang.reflect.Array;
import java.util.Comparator;
import java.util.List;

import model.Student;

public class HeapSort<T> implements SortStrategy<T> {
    private final Comparator<T> comparator;

    private void buildMaxHeap(List<T> list) {
        //Построение максимальной кучи
        for (int lastParent = list.size() / 2 - 1; lastParent >= 0; lastParent--) {
            heapify(list, list.size(), lastParent);
        }
    }

    private void heapify(List<T> list, int size, int root) {
        //процедура восстановления свойств бинарной кучи для определенного узла
        //при условии что его поддеревья уже являются корректными кучами
        //здесь нужно сравнить родительский элемент (под индексом 0) с левым и правым потомком
        T buf;
        int left = 2 * root + 1, right = 2 * root + 2, largest = root;
        if (left < size)
            if (comparator.compare(list.get(root), list.get(left)) < 0) {
                largest = left;
            }
        if (right < size)
            if (comparator.compare(list.get(largest), list.get(right)) < 0) {
                largest = right;
            }
        if (largest != root) {
            buf = list.get(root);
            list.set(root, list.get(largest));
            list.set(largest, buf);
            heapify(list, size, largest);
        }
    }

    public HeapSort(Comparator<T> comparator) {
        this.comparator = comparator;
    }

    @Override
    public List<T> sort(List<T> collection) {

        T buff;
        if (collection != null && !collection.isEmpty()) {
            return collection;
        }
        buildMaxHeap(collection);
        for (int i = collection.size(); i > 1; i--) {
            buff = collection.get(i - 1);
            collection.set(i - 1, collection.get(0));
            collection.set(0, buff);
            heapify(collection, i - 1, 0);
        }

        return collection;
    }

}
