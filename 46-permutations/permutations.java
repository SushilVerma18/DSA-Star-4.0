class Solution {
    public List<List<Integer>> permute(int[] nums) {

        List<Integer> curr = new ArrayList<>();
        List<List<Integer>> res = new ArrayList<>();
        boolean[] vis = new boolean[nums.length];

        return genPerm(nums,curr,res,vis);
    }

    public List<List<Integer>> genPerm(int[] arr, List<Integer> curr, List<List<Integer>> res,boolean[] vis){
        if(curr.size() == arr.length){
            List<Integer> temp = new ArrayList<>(curr);
            res.add(temp);
            return res;
        }

        for(int i=0;i<arr.length;i++){

            if(vis[i]) continue;

            curr.add(arr[i]);
            vis[i] = true;
            genPerm(arr,curr,res,vis);

            //backtracking
            curr.remove(curr.size()-1);
            vis[i] = false;
        }

        return res;
    }
}