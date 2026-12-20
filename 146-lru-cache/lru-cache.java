class LRUCache {
    private class Node {
        int key;
        int value;
        Node prev;
        Node next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }

    }

    private int capacity;
    private Map<Integer, Node> cache = new HashMap<>();
    private ReentrantLock lock = new ReentrantLock();

    private Node head = new Node(0,0);
    private Node tail = new Node(0,0);

    public LRUCache(int capacity) {
        this.capacity = capacity;
        head.next = tail;
        tail.prev = head;

    }

    public int get(int key) {
     lock.lock();
     try{
        Node node = cache.get(key);
        if(node == null)
            return -1;
        remove(node);
        addFirst(node);

        return node.value;    
     } finally {
        lock.unlock();
     }
    }

    public void put(int key, int value) {
     lock.lock();
     try{
        Node node = cache.get(key);

        if(node != null){
            node.value = value;
            remove(node);
            addFirst(node);
            return;
        }
        if(cache.size() == capacity){
            Node lru = tail.prev;
            remove(lru);
            cache.remove(lru.key);
        }

        Node newNode = new Node(key, value);
        cache.put(key, newNode);
        addFirst(newNode);
     } finally{
        lock.unlock();
     }

    }

    private void remove(Node node){
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }
    private void addFirst(Node node){
        node.next = head.next;
        node.prev = head;
        head.next.prev = node;
        head.next = node;
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */