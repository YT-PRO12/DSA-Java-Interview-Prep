class MyHashSet {
    private final boolean[] present = new boolean[1_000_001];

    public void add(int key) {
        if (key >= 0 && key < present.length) present[key] = true;
    }

    public void remove(int key) {
        if (key >= 0 && key < present.length) present[key] = false;
    }

    public boolean contains(int key) {
        return key >= 0 && key < present.length && present[key];
    }
}
