import java.util.*;

public class Cache <K, V> {
    private int size;
    private Map<K, V> cacheMap;
    private EvictionPolicy<K> evictionPolicy;

    public Cache(int size, EvictionPolicyEnums policyType) {
        if (size <= 0) {
            throw new IllegalArgumentException("Cache size must be greater than 0");
        }
        this.size = size;
        this.cacheMap = new HashMap<>(size);
        this.evictionPolicy = policyType.create();
    }

    private void validations(K key) {
        if (key == null) {
            throw new IllegalArgumentException("Key cannot be null");
        }
        if (cacheMap == null) {
            throw new IllegalStateException("Cache is not initialized");
        }
    }

    public V get(K key) {
        validations(key);
        if (cacheMap.containsKey(key)) {
            evictionPolicy.keyAccessed(key);
            return cacheMap.get(key);
        } 
        return null; 
    }

    public void put(K key, V value) { 
        validations(key);
        if (cacheMap.containsKey(key)) {
            cacheMap.put(key, value);
            evictionPolicy.keyAccessed(key);
            return;
        }
        if (cacheMap.size() >= size) {
            K evictedKey = evictionPolicy.evictKey();
            cacheMap.remove(evictedKey);
        }
        cacheMap.put(key, value);
        evictionPolicy.keyAccessed(key);
    }

    public void delete(K key) {
        validations(key);
        cacheMap.remove(key);
        evictionPolicy.removeKey(key);
    }
}

