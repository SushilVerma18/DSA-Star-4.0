class Solution {
    public List<String> restoreIpAddresses(String s) {
        return backtrack(s,0,new ArrayList<>(),new ArrayList<>());
    }

    public List<String> backtrack(String str,int i ,List<String> part, List<String> res){
        if(part.size() == 4){
            if(i == str.length()){
                res.add(String.join(".", part));
            }

            return res;
        }

        for(int len = 1; len <=3;len++){
            if(i + len > str.length()) break;

            String seg  = str.substring(i,i+len);

            if(seg.length() > 1 && seg.charAt(0) == '0') break;

            if(Integer.parseInt(seg) > 255) break;

            part.add(seg);

            backtrack(str,i+len,part,res);

            //backtrack
            part.remove(part.size()-1);
        }

        return res;
    }
}