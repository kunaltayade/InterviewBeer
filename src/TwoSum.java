import java.util.HashMap;

public class TwoSum {

    public static int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>(); // value -> index

        for (int i = 0; i < nums.length; i++) {
            int remainder = target - nums[i];

            if (map.containsKey(remainder)) {
                return new int[] { map.get(remainder), i };
            }

            map.put(nums[i], i);
        }

        return new int[0]; // or throw exception if not found
    }

    public static void main(String[] args) {
        int[] nums = {3, 7, 11, 15, 2};
        int target = 9;

        int[] result = twoSum(nums, target);

        if (result.length == 2) {
            System.out.println("Indices: " + result[0] + ", " + result[1]);
        } else {
            System.out.println("No two sum solution found.");
        }
    }
}
