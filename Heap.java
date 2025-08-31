import java.util.ArrayList;
import java.util.List;

public class Heap<K, V> implements PriorityQueue<K, V> {
    List<Entry<K, V>> BinTree = new ArrayList<>();

    public Heap() {
    }
    
    public Heap(ArrayList<Entry<K, V>> NormalArray){
        heaplify(NormalArray);
    }
    
    private void heaplify(ArrayList<Entry<K, V>> nodes) {
        BinTree = nodes;
        for (int i = size() / 2; i >= 0; i--) {
            downheap(i);
        }
    }

    private int parent(int j) {
        return (j - 1) / 2;
    }

    private int left(int j) {
        return 2 * j + 1;
    }
    private int right(int j) {
        return 2 * j + 2;
    }

    private boolean hasLeft(int j) {
        return left(j) < BinTree.size();
    }

    private boolean hasRight(int j) {
        return right(j) < BinTree.size();
    }

    private void swap(int i, int j){
        Entry<K, V> temp = BinTree.get(i);
        BinTree.set(i, BinTree.get(j));
        BinTree.set(j, temp);
    }

    @Override
    public int size() {
        return BinTree.size();
    }

    @Override
    public boolean isEmpty() {
        return BinTree.isEmpty();
    }

    @Override
    public void insert(K key, V value) {
        Entry<K, V> newNode = new Entry<K, V>(key, value);
        BinTree.add(newNode);
        upheap(BinTree.size() - 1);
    }

    @Override
    public Entry<K, V> min() {
        if (isEmpty()) {
            return null;
        }
        return new Entry<>(BinTree.get(0).getKey(), BinTree.get(0).getValue());
    }

    @Override
    public Entry<K, V> removeMin() {
        if (isEmpty()) {
            return null;
        }
        Entry<K, V> minEntry = new Entry<>(BinTree.get(0).getKey(), BinTree.get(0).getValue());
        if (size() == 1) {
            BinTree.remove(0);
        } else {
            BinTree.set(0, BinTree.remove(BinTree.size() - 1));
            downheap(0);
        }
        return minEntry;
    }

    private void upheap(int j) {
        while (j > 0) {
            int p = parent(j);
            if (((Comparable<K>) BinTree.get(j).getKey()).compareTo(BinTree.get(p).getKey()) >= 0) {
                break;
            }
            swap(j, p);
            j = p;
        }
    }

    private void downheap(int j) {
        while (hasLeft(j)) {
            int leftIndex = left(j);
            int smallChildIndex = leftIndex;
            if (hasRight(j)) {
                int rightIndex = right(j);
                if (((Comparable<K>) BinTree.get(rightIndex).getKey()).compareTo(BinTree.get(leftIndex).getKey()) < 0) {
                    smallChildIndex = rightIndex;
                }
            }
            if (((Comparable<K>) BinTree.get(smallChildIndex).getKey()).compareTo(BinTree.get(j).getKey()) >= 0) {
                break;
            }
            swap(j, smallChildIndex);
            j = smallChildIndex;
        }
    }
}
