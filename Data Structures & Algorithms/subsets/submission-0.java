class Solution {
    List<List<Integer>>ans=new ArrayList<>();
    public List<List<Integer>> subsets(int[] nums) {
        backtrack(nums,0,new ArrayList<>());
        return ans;
    }

    public void backtrack(int[] nums, int idx, List<Integer> temp){
         if(idx==nums.length){
            ans.add(new ArrayList<>(temp));
            return;
       }
       temp.add(nums[idx]);
       backtrack(nums,idx+1,temp);
       temp.remove(temp.size()-1);
       backtrack(nums,idx+1,temp);
    }
}
