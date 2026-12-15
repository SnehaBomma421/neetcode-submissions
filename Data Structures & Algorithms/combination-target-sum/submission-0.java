class Solution {

    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>>res=new ArrayList<>();   
        backtrack(0, target, nums, new ArrayList<>(), res);
        return res;
    }

    public static void backtrack(int idx, int rem, int[] nums, List<Integer>curr, List<List<Integer>> res){
        if(rem==0){
            res.add(new ArrayList<>(curr));
            return;
        }  
        if(idx==nums.length || rem<0){
            return;
        }
        curr.add(nums[idx]);
        backtrack(idx, rem-nums[idx], nums, curr, res);
        curr.remove(curr.size()-1);
        backtrack(idx+1, rem, nums, curr, res);
        
    }
}
