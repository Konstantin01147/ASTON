package sorting;

import java.util.ArrayList;
import java.util.List;
import java.util.function.ToLongFunction;

public class EvenOnlySort<T> implements SortStrategy<T> {
    private final SortStrategy<T> sortStrategy;
    private final ToLongFunction<T> numericField;

    public EvenOnlySort(SortStrategy<T> sortStrategy, ToLongFunction<T> numericField) {
        this.sortStrategy = sortStrategy;
        this.numericField = numericField;
    }

    @Override
    public List<T> sort(List<T> collection) {
        if (collection == null || collection.isEmpty()) {
            return collection;
        }
        List<T> evenElements = new ArrayList<>();
        List<Integer> positions = new ArrayList<>();
        for (int i = 0; i < collection.size(); i++) {
            if (numericField.applyAsLong(collection.get(i)) % 2 == 0) {
                evenElements.add(collection.get(i));//сохраняем четные элементы в отдельную колекцию и их индексы
                positions.add(i);
            }
        }
        sortStrategy.sort(evenElements);
        for(int i=0;i< positions.size();i++){
            collection.set(positions.get(i), evenElements.get(i));
        }
        return collection;
    }
}
