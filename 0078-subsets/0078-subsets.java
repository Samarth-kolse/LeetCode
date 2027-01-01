class Solution {
    public void fun(int[] nums,int idx, List<List<Integer>> ans,List<Integer> current){
        if(idx == nums.length){
            ans.add(new ArrayList<>(current));
            return;
        }

        fun(nums, idx+1,ans,current);
        current.add(nums[idx]);
        fun(nums, idx+1,ans,current);
        current.remove(current.size()-1);
    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        fun(nums,0,ans, new ArrayList<>());
        return ans;

    }
}