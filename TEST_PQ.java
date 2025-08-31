public class TEST_PQ {
    public static void main(String[] args) {
        // Test UnsortedPQ
        System.out.println("Testing UnsortedPQ:");
        UnsortedPQ<Integer, String> unsortedPQ = new UnsortedPQ<>();
        unsortedPQ.insert(5, "Apple");
        unsortedPQ.insert(3, "Banana");
        unsortedPQ.insert(7, "Orange");
        unsortedPQ.insert(2, "Grape");

        System.out.println("Size: " + unsortedPQ.size());
        System.out.println("Min: " + unsortedPQ.min().getValue()); // Should be Grape
        System.out.println("Remove Min: " + unsortedPQ.removeMin().getValue()); // Should be Grape
        System.out.println("Size after remove: " + unsortedPQ.size());
        System.out.println("Min after remove: " + unsortedPQ.min().getValue()); // Should be Banana

        System.out.println("\nTesting SortedPQ:");
        SortedPQ<Integer, String> sortedPQ = new SortedPQ<>();
        sortedPQ.insert(5, "Apple");
        sortedPQ.insert(3, "Banana");
        sortedPQ.insert(7, "Orange");
        sortedPQ.insert(2, "Grape");

        System.out.println("Size: " + sortedPQ.size());
        System.out.println("Min: " + sortedPQ.min().getValue()); // Should be Grape
        System.out.println("Remove Min: " + sortedPQ.removeMin().getValue()); // Should be Grape
        System.out.println("Size after remove: " + sortedPQ.size());
        System.out.println("Min after remove: " + sortedPQ.min().getValue()); // Should be Banana
    }
  
}
