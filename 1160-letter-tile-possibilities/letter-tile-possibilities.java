class Solution {
    public int numTilePossibilities(String tiles) {
        int[] freq = new int[26];

        for(char ch : tiles.toCharArray()){
            freq[ch - 'A']++;
        }

        return backTrack(freq);
    }

    public int backTrack(int[] freq){
        int count = 0;

        for(int i =0;i<26;i++){
            if(freq[i]==0) continue;

            count++;
            freq[i]--;
            count+= backTrack(freq);

            //backtrack
            freq[i]++;
        }
        return count;
    }
}