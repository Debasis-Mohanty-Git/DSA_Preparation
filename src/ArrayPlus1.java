import java.util.Arrays;

public class ArrayPlus1 {
    public static void main(String[] args) {
        int[] nums = {9, 9,9};
        int[] result = plusOne(nums);
        System.out.println("After Plus one the array will be: " + Arrays.toString(result));
    }

    private static int[] plusOne(int[] nums) {
        int n = nums.length;

        for (int i = n - 1; i >= 0; i--) {
            if (nums[i] < 9) {
                nums[i] += 1;
                return nums;
            }
            nums[i] = 0;
        }

        int[] newArr = new int[n + 1];
        newArr[0] = 1;
        return newArr;
    }
}
