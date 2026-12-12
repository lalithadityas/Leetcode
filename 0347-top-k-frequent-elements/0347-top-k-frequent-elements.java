class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int n = nums.length;
        HashMap<Integer, Integer> mp = new HashMap<>();
        for(int num : nums){
            mp.put(num, mp.getOrDefault(num, 0) + 1);
        }
        ArrayList<Integer> arr = new ArrayList<>(mp.keySet());
        arr.sort((a, b) -> mp.get(b) - mp.get(a));

        int[] ans = new int[k];
        for(int i=0;i<k;i++){
            ans[i] = arr.get(i);
        }

        return ans;
    }
}