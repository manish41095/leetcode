class Solution {
    public int subarraySum(int[] nums, int k) {
       int prefixSum = 0;
       Map<Integer, Integer> map = new HashMap<>();
       int count = 0;
       map.put(0,1);
       for(int num : nums){
        prefixSum += num;

        if(map.containsKey(prefixSum - k)){
            count += map.get(prefixSum - k) ;
            //map.put(prefixSum - k,  map.get(prefixSum - k)+1);
            map.put(prefixSum , map.getOrDefault(prefixSum,0) + 1);
        }
        else{
            map.put(prefixSum , map.getOrDefault(prefixSum,0) + 1);
        }
       }

       return count;
    }
}