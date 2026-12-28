package util;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.Map;
import java.util.Optional;

public class GenericRepository<T> {

    private List<T> items = new ArrayList<>();
    private Set<Integer> ids = new HashSet<>();
    private Map<Integer, T> itemMap = new HashMap<>();

    public boolean add(int id, T item) {

        if (ids.contains(id)) {
            return false;
        }

        items.add(item);
        ids.add(id);
        itemMap.put(id, item);

        return true;
    }

    public List<T> getAll() {
        return new ArrayList<>(items);
    }

    public Optional<T> findById(int id) {
        return Optional.ofNullable(itemMap.get(id));
    }

    public boolean remove(int id) {

        T item = itemMap.remove(id);

        if (item == null) {
            return false;
        }

        ids.remove(id);
        items.remove(item);

        return true;
    }

    public void clear() {
        items.clear();
        ids.clear();
        itemMap.clear();
    }
}