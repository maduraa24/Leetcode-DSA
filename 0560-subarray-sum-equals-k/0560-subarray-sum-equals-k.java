class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();

        map.put(0, 1); //initially we have a sum of 0 occuring once ie we have a sum of 0 one time by not selecting any element

        int currentSum = 0, totalCount = 0;

        for (int num : nums) {
            currentSum += num;

            if (map.containsKey(currentSum - k)) {
                totalCount += map.get(currentSum - k); //gives the count of the sum, if sum exists in the hashmap
            }
            map.put(currentSum, map.getOrDefault(currentSum, 0) + 1); //if sum doesnt exist,we put it in the hashmap, if it exists we update it by 1
            //map.getOrDefault(currentSum, 0)+1), it tries to get the count of currentSum, if currentSum doesnt exist, it gives the count as 0 and when we do +1, it adds the currentSum with count as 1 to the hashmap

            // for example,
            // iteration1: currentSum=0+2=2;
            // map.put(2,map.getOrDefault(2,0)+1);
            // 2 doesnt exist in the hashmap yet so it gives 0, then +1 becomes 0+1=1
            // so map.put(2,1) adds the sum 2 with its corresponding count as 1 into the hashmap
        }
        return totalCount;
    }
}