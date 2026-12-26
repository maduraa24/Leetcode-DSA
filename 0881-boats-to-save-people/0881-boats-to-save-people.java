class Solution {
    public int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people);

        int boats=0;

        //use 2 pointers to find the heaviest n the lighest person
        int left=0, right=people.length-1;

        while(left<=right){

            //if heaviest and lighest can fit in the same boat
            if(people[left]+people[right]<=limit){
                left++;
            }

            //if only the heaviest person can fit in the boat
            right--;

            //increment the numer of boats
            boats++;
        }
        return boats;
    }
}