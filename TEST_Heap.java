import java.util.List;

public class TEST_Heap {
    public static void main(String[] args) {
        test();
        int[] arr = {4, 1, 3, 2, 16, 9, 10, 14, 8, 7};
        heapsort(arr);
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
    public static void test() {
        Heap<Integer, String> heap = new Heap<>();

        heap.insert(10, "ten");
        heap.insert(20, "twenty");
        heap.insert(5, "five");
        heap.insert(15, "fifteen");
        heap.insert(25, "twenty-five");

        System.out.println("Heap size: " + heap.size());
        System.out.println("Heap is empty: " + heap.isEmpty());

        System.out.println("Min entry: " + heap.min().getKey() + " -> " + heap.min().getValue());

        while (!heap.isEmpty()) {
            Entry<Integer, String> entry = heap.removeMin();
            System.out.println("Removed: " + entry.getKey() + " -> " + entry.getValue());
        }

        System.out.println("Heap size after removals: " + heap.size());
        System.out.println("Heap is empty after removals: " + heap.isEmpty());
    }
    public static void heapsort(int[] arr) {
        Heap<Integer, Integer> heap = new Heap<>();

        for (int num : arr) {
            heap.insert(num, num);
        }
        for (int i = 0; i < arr.length; i++) {
            Entry<Integer, Integer> entry = heap.removeMin();
            arr[i] = entry.getKey();
        }
    }
}
