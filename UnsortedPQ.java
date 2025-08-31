import java.util.Iterator;

public class UnsortedPQ<K, V> implements PriorityQueue<K, V> {
    private DoublyLinkedList<Entry<K, V>> list = new DoublyLinkedList<>();
    private java.util.Comparator<K> comparator;

    public UnsortedPQ() {
        this.comparator = (k1, k2) -> ((Comparable<K>) k1).compareTo(k2);
    }

    public UnsortedPQ(java.util.Comparator<K> comp) {
        this.comparator = comp;
    }

    @Override
    public int size() {
        return list.size();
    }

    @Override
    public boolean isEmpty() {
        return list.isEmpty();
    }

    @Override
    public void insert(K key, V value) throws IllegalArgumentException {
        if (!checkKey(key)) {
            throw new IllegalArgumentException("Invalid key");
        }
        Entry<K, V> newEntry = new Entry<>(key, value);
        list.addLast(newEntry);
    }

    @Override
    public Entry<K, V> min() {
        if (list.isEmpty()) {
            return null;
        }
        Iterator<Entry<K, V>> iterator = list.iterator();
        Entry<K, V> minEntry = iterator.next();
        while (iterator.hasNext()) {
            Entry<K, V> currentEntry = iterator.next();
            if(comparator.compare(currentEntry.getKey(), minEntry.getKey()) < 0 ){
                minEntry = currentEntry;
            }
        }
        return minEntry;
    }

    @Override
    public Entry<K, V> removeMin() {
        if (list.isEmpty()) {
            return null;
        }
        Iterator<Entry<K, V>> iterator = list.iterator();
        Entry<K, V> minEntry = iterator.next();
        while (iterator.hasNext()) {
            Entry<K, V> currentEntry = iterator.next();
            if(comparator.compare(currentEntry.getKey(), minEntry.getKey()) < 0 ){
                minEntry = currentEntry;
            }
        }
        iterator.remove();
        return minEntry;
    }

    private boolean checkKey(K key) throws IllegalArgumentException {
        try {
            return (comparator.compare(key, key) == 0);
        } catch (ClassCastException e) {
            throw new IllegalArgumentException("Incompatible key");
        }
    }
}
