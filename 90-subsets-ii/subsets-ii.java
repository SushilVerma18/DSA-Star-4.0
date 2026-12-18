class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {

        Arrays.sort(nums);

        List<Integer> currSub = new ArrayList<>();
        List<List<Integer>> res = new ArrayList<>();

        return findSubsets(nums, 0, currSub, res);
    }

    public List<List<Integer>> findSubsets(
        int[] arr, int i,
        List<Integer> currSub,
        List<List<Integer>> res) {

        if (i == arr.length) {
            List<Integer> temp = new ArrayList<>(currSub);

            if (!res.contains(temp)) {
                res.add(temp);
            }

            return res;
        }

        // Take
        currSub.add(arr[i]);
        findSubsets(arr, i + 1, currSub, res);

        // Skip
        currSub.remove(currSub.size() - 1);
        findSubsets(arr, i + 1, currSub, res);

        return res;
    }
}