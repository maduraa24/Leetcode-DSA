class MyHashSet {
    boolean set[];
    //hashset doesnt support duplicate entries
    public MyHashSet() {
      set = new boolean[1000001];  
    }
    
    public void add(int key) {
        set[key] = true; //here true means there exists a key
    }
    
    public void remove(int key) {
        set[key] =false; //false means there exists no key
    }
    
    public boolean contains(int key) {
        return set[key];
    }
}

/**
 * Your MyHashSet object will be instantiated and called as such:
 * MyHashSet obj = new MyHashSet();
 * obj.add(key);
 * obj.remove(key);
 * boolean param_3 = obj.contains(key);
 */