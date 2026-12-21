class Solution {
    public List<List<String>> partition(String s) {
        List<String> curr = new ArrayList<>();
        List<List<String>> res = new ArrayList<>();
        return helper(s,0,curr,res);
    }

    public List<List<String>> helper(String s,int start, List<String> curr, List<List<String>> res){
        if(start == s.length()){
            res.add(new ArrayList<>(curr));
            return res;
        }

        for(int i = start;i<s.length();i++){

            String subS = s.substring(start,i+1);

            if(isPalindrome(subS)){
                curr.add(subS);
                helper(s,i+1,curr,res);

                curr.remove(curr.size()-1);
            }
        }

        return res;
    }

    public boolean isPalindrome(String str) {
        int left = 0;
        int right = str.length() - 1;

        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}