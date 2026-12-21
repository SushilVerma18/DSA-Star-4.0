class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<Integer> curr = new ArrayList<>();
        List<List<Integer>> res = new ArrayList<>();
        return helper(candidates,0,target,curr,res);
    }

    public List<List<Integer>> helper(int[] arr,int start,int target,List<Integer> curr,List<List<Integer>> res){
        if(target == 0){

            res.add(new ArrayList<>(curr));
            return res;
        }

        for(int i = start;i<arr.length;i++){

            if(i > start && arr[i] == arr[i-1]) {
                continue;
            }

            if(arr[i] > target) break;

            curr.add(arr[i]);
            helper(arr,i+1,target-arr[i],curr,res);

            //backtracking
            curr.remove(curr.size()-1);
            
            
        }

        return res; 
    }
}