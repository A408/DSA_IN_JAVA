class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List temp = new ArrayList<>();
        solve(candidates,0,target,temp,ans);
        return ans;
   
    }
    public void solve(int [] nums, int i,int target,List<Integer>temp,List<List<Integer>>ans) {

        if (target==0){
            ans.add(new ArrayList<>(temp));
            return;
        }
        if(target< 0 || i>= nums.length){
            return;
        }

        temp.add(nums[i]);
        solve(nums,i,target-nums[i],temp,ans);
        temp.remove(temp.size()-1);
        solve(nums,i+1,target,temp,ans);
    }
}