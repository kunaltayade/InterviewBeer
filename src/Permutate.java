import java.util.*;

public class Permutate {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        boolean[] marker = new boolean[nums.length];
        List<Integer> path = new ArrayList<>();

        dfs(nums, marker, path, result);
        return result;
    }

    private void dfs(int[] nums, boolean[] marker, List<Integer> path, List<List<Integer>> result) {
        if (path.size() == nums.length) {
            result.add(new ArrayList<>(path));
            return;
        }

        for (int i = 0; i < nums.length; i++) {
            if (!marker[i]) {
                marker[i] = true;
                path.add(nums[i]);

                dfs(nums, marker, path, result);

                // Backtrack
                path.remove(path.size() - 1);
                marker[i] = false;
            }
        }
    }

    // Test
    public static void main(String[] args) {
        Permutate sol = new Permutate();
        int[] nums = {1, 2, 3};
        List<List<Integer>> output = sol.permute(nums);

        for (List<Integer> list : output) {
            System.out.println(list);
        }
    }
}
