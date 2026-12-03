
import java.util.*;

class Solution {

    List<List<Integer>> ans = new ArrayList<>();

    public List<List<Integer>> combinationSum(int[] arr, int target) {
        solve(arr, target, 0, new ArrayList<>());
        return ans;
    }

    void solve(int[] arr, int target, int i, List<Integer> list) {

        if (target == 0) {
            ans.add(new ArrayList<>(list));
            return;
        }

        if (i == arr.length || target < 0) {
            return;
        }

        // Pick
        list.add(arr[i]);
        solve(arr, target - arr[i], i, list);

        // Remove
        list.remove(list.size() - 1);

        // Not Pick
        solve(arr, target, i + 1, list);
    }
}
