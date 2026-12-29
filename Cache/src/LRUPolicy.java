import java.util.*;

public class LRUPolicy<K> implements EvictionPolicy<K> {
    private static class Node<K> {
        K key;
        Node<K> prev;
        Node<K> next;

        Node(K key) {
            this.key = key;
        }
    }

    private final Map<K, Node<K>> keyMap;
    private final Node<K> head;
    private final Node<K> tail;

    LRUPolicy() {
        this.keyMap = new HashMap<>();
        this.head = new Node<>(null);
        this.tail = new Node<>(null);
        this.head.next = this.tail;
        this.tail.prev = this.head;
    }

    private void validateKey(K key) {
        if (key == null) {
            throw new IllegalArgumentException("Key cannot be null");
        }
    }

    private void validateKeyMap() {
        if (keyMap == null) {
            throw new IllegalStateException("Key Map is not initialized");
        }
    }

    @Override
    public void keyAccessed(K key) {
        validateKey(key);
        validateKeyMap(); 
        if (keyMap.containsKey(key)) {
            Node<K> accessedNode = keyMap.get(key);
            moveNodeFront(accessedNode);
        } else {
            Node<K> newNode = new Node<>(key);
            addNewNode(newNode);
        }
    }

    @Override
    public K evictKey() {
        validateKeyMap();
        Node<K> lastNode = removeLastNode();
        return lastNode.key;
    }

    @Override
    public void removeKey(K key) {
        validateKey(key);
        validateKeyMap();
        if (keyMap.containsKey(key)) {
            Node<K> nodeToRemove = keyMap.get(key);
            nodeToRemove.prev.next = nodeToRemove.next;
            nodeToRemove.next.prev = nodeToRemove.prev;
            keyMap.remove(key);
            nodeToRemove.prev = null;
            nodeToRemove.next = null;
        }
    }

    private void moveNodeFront(Node<K> node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
        node.prev = head;
        node.next = head.next;
        head.next.prev = node;
        head.next = node;
    }

    private void addNewNode(Node<K> newNode) {
        newNode.prev = head;
        newNode.next = head.next;
        head.next.prev = newNode;
        head.next = newNode;
        keyMap.put(newNode.key, newNode);
    }

    private Node<K> removeLastNode() {
        Node<K> lastNode = tail.prev;
        lastNode.prev.next = tail;
        tail.prev = lastNode.prev;
        lastNode.prev = null;
        lastNode.next = null;
        keyMap.remove(lastNode.key);
        return lastNode;
    }
    
}
