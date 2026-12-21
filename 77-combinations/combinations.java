class Solution {
    public List<List<Integer>> combine(int n, int k) {
        int i =n;
        List<Integer> curr = new ArrayList<>();
        List<List<Integer>> res = new ArrayList<>();
        boolean[] vis = new boolean[n+1];
        return genComb(n,k,1,curr,res);
    }

    public List<List<Integer>> genComb(int n, int k,int start, List<Integer> curr, List<List<Integer>> res){
        if(curr.size() == k){
            res.add(new ArrayList<>(curr));
            return res;
        }

        for(int i = start;i<=n;i++){
            curr.add(i);
            genComb(n,k,i+1,curr,res);

            //backtracking
            curr.remove(curr.size()-1);
        }

        return res;
    }


    // public List<List<Integer>> genComb(int n, int k, List<Integer> curr, List<List<Integer>> res,boolean[] vis){
    //     if(curr.size() == k || n==0){
    //         if(curr.size() == k) res.add(new ArrayList<>(curr));

    //         return res;
    //     }

    //     if(vis[n]){
    //         genComb(n-1,k,curr,res,vis);
    //     }

    //     //take
    //     curr.add(n);
    //     vis[n] = true;
    //     genComb(n-1,k,curr,res,vis);

    //     //skip

    //     int i = n;
    //     while(i!=1){
    //         curr.remove(curr.size()-1);
    //         genComb(n-1,k,curr,res,vis);
    //         i--;
    //     }

    //     return res;
    // }
}