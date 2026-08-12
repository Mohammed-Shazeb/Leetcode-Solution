class MyHashSet {
    private int numBuckets;
    private List<Integer>[] buckets;

    private int getHashValue(int key) {
        return key % numBuckets;
    }

    public MyHashSet() {
        numBuckets = 15000;
        buckets = new ArrayList[numBuckets];

        for (int i = 0; i < numBuckets; i++) {
            buckets[i] = new ArrayList<>();
        }
    }

    public void add(int key) {
        int index = getHashValue(key);

        if (!buckets[index].contains(key)) {
            buckets[index].add(key);
        }
    }

    public void remove(int key) {
        int index = getHashValue(key);

        buckets[index].remove(Integer.valueOf(key));
    }

    public boolean contains(int key) {
        int index = getHashValue(key);

        return buckets[index].contains(key);
    }
}
