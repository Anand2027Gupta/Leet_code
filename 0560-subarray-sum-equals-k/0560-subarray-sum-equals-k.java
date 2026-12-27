class Solution {
    public int subarraySum(int[] nums, int k) {
        int prefixSum=0;
        int count=0;

        HashMap<Integer,Integer> map=new HashMap<>();
map.put(0,1);


for(int num:nums){
    prefixSum += num;

    int required =prefixSum - k;

    count += map.getOrDefault(required,0);

    map.put(prefixSum,map.getOrDefault(prefixSum,0)+1);
}

return count;
    }
}