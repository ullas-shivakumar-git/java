public class LFUPolicy<K> implements EvictionPolicy<K> {
    private static class Node<K> {
        K key;
        Node<K> prev;
        Node<K> next;
        FrequencyNode<K> frequencyNode;
    }

    private static class FrequencyNode<K>{
        int frequency;
        Node<K> prev;
        Node<K> next;
    }

    private final Map<K, Node<K>> keyMap;
    private final FrequencyNode<K> head;
    private final FrequencyNode<K> tail;

    LFUPolicy() {
        this.keyMap = new HashMap<>();
        this.head = new FrequencyNode<>();
        this.tail = new FrequencyNode<>();
        this.head.next = this.tail;
        this.tail.prev = this.head;
    }
}
