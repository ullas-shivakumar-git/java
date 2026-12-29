public class runnerClass {
    public static void main(String[] args) { 
        Cache<Integer, String> cache = new Cache<>(3, EvictionPolicyEnums.LRU);
        cache.put(1, "One");
        cache.put(2, "Two");    
        Cache<Integer, String> cache2 = new Cache<>(2, EvictionPolicyEnums.LRU);
        cache2.put(1, "One-2");  
        cache2.put(2, "Two-2");
        cache.get(1); // Access key 1 to make it recently used
        cache.put(3, "Three"); 
        cache2.get(1); // Access key 1 to make it recently used
        cache.put(4, "Four"); // This should evict key 2 (LRU)
        cache2.put(3, "Three-2"); // This should evict key 2 (LRU)

        System.out.println("Cache 1 contents:");
        System.out.println("Key 1: " + cache.get(1)); // Should print "One"
        System.out.println("Key 2: " + cache.get(2)); // Should print null (evicted)
        System.out.println("Key 3: " + cache.get(3)); // Should print "Three"
        System.out.println("Key 4: " + cache.get(4)); // Should print "Four"                        

        System.out.println("\nCache 2 contents:");
        System.out.println("Key 1: " + cache2.get(1)); // Should    print "One-2"           
        System.out.println("Key 2: " + cache2.get(2)); // Should print null (evicted)
        System.out.println("Key 3: " + cache2.get(3)); // Should print "Three-2"

        Cache<Integer, String> cache3 = new Cache<>(2, EvictionPolicyEnums.LFU);
    }
    
}
