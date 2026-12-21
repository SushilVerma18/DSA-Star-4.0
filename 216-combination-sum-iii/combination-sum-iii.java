class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<Integer> curr = new ArrayList<>();
        List<List<Integer>> res = new ArrayList<>();
        return genComb(n,k,1,curr,res);
    }

    public List<List<Integer>> genComb(int n, int k,int start, List<Integer> curr, List<List<Integer>> res){
        if( curr.size()==k){
            if(n==0){
                res.add(new ArrayList<>(curr));
            }
            return res;
        }

        for(int i = start;i<=9;i++){
            
            if(i > n) break;

           curr.add(i);
           genComb(n-i,k,i+1,curr,res);

           //backtracking
           curr.remove(curr.size()-1);
        }

        return res;
    }
}