public class Trapping_Rain_Water {
    public static void main(String[] args) {
        int[] nums = {4, 2, 0, 3, 2, 5};
        int result = trappingWater(nums);
        System.out.println("The total amount of water trapped is: " + result);
    }

    private static int trappingWater(int[] nums) {
        int n = nums.length;
        int[] leftMax = new int[n];
        int[] rightMax = new int[n];

        leftMax[0] = nums[0];
        for (int i = 1; i < n; i++) {
            leftMax[i] = Math.max(leftMax[i - 1], nums[i]);
        }

        rightMax[n - 1] = nums[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            rightMax[i] = Math.max(rightMax[i + 1], nums[i]);
        }

        int trapped = 0;
        for (int i = 0; i < n; i++) {
            trapped += Math.min(leftMax[i], rightMax[i]) - nums[i];
        }

        return trapped;
    }
}
