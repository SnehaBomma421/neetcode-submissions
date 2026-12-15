class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>>res=new ArrayList<>();
        Arrays.sort(candidates);
        backtrack(0, target, candidates, new ArrayList<>(), res);
        return res;
        
    }

    public static void backtrack(int idx, int rem, int[] candidates, List<Integer> curr, List<List<Integer>>res){
        if(rem==0){
            res.add(new ArrayList<>(curr));
            return;
        }
        if(idx==candidates.length || rem<0){
            return;
        }
        curr.add(candidates[idx]);
        backtrack(idx+1, rem-candidates[idx], candidates, curr, res);
        curr.remove(curr.size()-1);
        
        while(idx+1 < candidates.length && candidates[idx] == candidates[idx+1]){
            idx++;
        }
        backtrack(idx+1, rem, candidates, curr, res);
    }
}