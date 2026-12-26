class MyHashMap {
    int[] map;
    public MyHashMap() {
        map=new int[1000001];
        Arrays.fill(map,-1); //we are using the values of all the keys as -1 to show that they are empty, if we use 0, lets say we fill the index 2 with 0, all the elements will still be 0, we wont know if 2 was filled with 0 or if it is empty
        //we can also use any other number like -135378 etc, but it shud be lesser than 0 because the constraint says 0 <= key, value <= 10^6
    }
    
    public void put(int key, int value) {
        //map.put
        map[key]=value;
    }
    
    public int get(int key) {
       //map.get
       return map[key]; 
    }
    
    public void remove(int key) {
        //map.remove
        map[key]=-1; //makes the value of that key as -1 indicating it is empty again
    }
}

/**
 * Your MyHashMap object will be instantiated and called as such:
 * MyHashMap obj = new MyHashMap();
 * obj.put(key,value);
 * int param_2 = obj.get(key);
 * obj.remove(key);
 */