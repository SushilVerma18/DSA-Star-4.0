import java.util.HashMap;
import java.util.Map;

class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> freqMap = new HashMap<>();

        // 1. Count the frequency of each string
        for (String str : arr) {
            freqMap.put(str, freqMap.getOrDefault(str, 0) + 1);
        }

        // 2. Iterate through the original array to preserve insertion order
        for (String str : arr) {
            if (freqMap.get(str) == 1) {
                k--;
                if (k == 0) {
                    return str;
                }
            }
        }

        return "";
    }
}
