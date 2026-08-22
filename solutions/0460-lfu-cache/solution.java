class LFUCache {
    // key -> Node
    HashMap<Integer, Node> map = new HashMap<>();
    // frequency -> DLL
    HashMap<Integer, DLL> freqMap = new HashMap<>();

    int capacity;
    int minFreq;

    public LFUCache(int capacity) {
        this.capacity = capacity;
    }

    public int get(int key) {
        if (!map.containsKey(key)) {
            return -1;
        }
        Node node = map.get(key);
        // Remove from old frequency list
        removeNode(node);

        // If this was the last node of minFreq,
        // increase minFreq
        if (node.freq == minFreq &&
            freqMap.get(node.freq).isEmpty()) {
            minFreq++;
        }

        node.freq++;
        addNode(node);

        return node.value;
    }

    public void put(int key, int value) {
        if (capacity == 0) {
            return;
        }

        // Case 1: key already exists
        if (map.containsKey(key)) {
            Node node = map.get(key);
            node.value = value;
            removeNode(node);

            if (node.freq == minFreq &&
                freqMap.get(node.freq).isEmpty()) {
                minFreq++;
            }

            node.freq++;
            addNode(node);
            return;
        }
        // Case 2: new key and cache is full
        if (map.size() == capacity) {
            // Get the LRU node from minFreq list
            DLL list = freqMap.get(minFreq);
            Node nodeToRemove = list.removeLast();
            map.remove(nodeToRemove.key);
        }

        // Create new node
        Node newNode = new Node(key, value);
        // New node starts with frequency 1
        newNode.freq = 1;
        map.put(key, newNode);
        // Add to frequency 1 list
        addNode(newNode);
        // New node has frequency 1
        minFreq = 1;
    }

    // Add node to the front of its frequency list
    public void addNode(Node node) {
        int freq = node.freq;
        if (!freqMap.containsKey(freq)) {
            freqMap.put(freq, new DLL());
        }
        freqMap.get(freq).addFirst(node);
    }

    // Remove node from its frequency list
    public void removeNode(Node node) {
        DLL list = freqMap.get(node.freq);
        list.remove(node);
    }
}


class Node {
    int key;
    int value;
    int freq;

    Node prev;
    Node next;

    public Node(int key, int value) {
        this.key = key;
        this.value = value;
        this.freq = 1;
    }
}


class DLL {
    Node head;
    Node tail;

    public DLL() {
        head = new Node(-1, -1);
        tail = new Node(-1, -1);

        head.next = tail;
        tail.prev = head;
    }

    // Most recently used
    public void addFirst(Node node) {
        Node first = head.next;

        head.next = node;
        node.prev = head;

        node.next = first;
        first.prev = node;
    }

    public void remove(Node node) {
        Node prev = node.prev;
        Node next = node.next;

        prev.next = next;
        next.prev = prev;

        node.prev = null;
        node.next = null;
    }

    // Least recently used
    public Node removeLast() {
        Node lru = tail.prev;
        remove(lru);
        return lru;
    }

    public boolean isEmpty() {
        return head.next == tail;
    }
}

/**
 * Your LFUCache object will be instantiated and called as such:
 * LFUCache obj = new LFUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */
