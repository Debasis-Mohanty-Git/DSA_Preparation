import java.util.Arrays;

public class Square_Of_Sorted_Array {

    public int[] squareOfSortedArray(int[] nums) {
        int[] ans = new int[nums.length];
        int start = 0;
        int end = nums.length - 1;
        int ptr = ans.length - 1;

        while (start <= end) {
            int startSquare = nums[start] * nums[start];
            int endSquare = nums[end] * nums[end];

            if (startSquare > endSquare) {
                ans[ptr] = startSquare;
                start++;
            } else {
                ans[ptr] = endSquare;
                end--;
            }
            ptr--;
        }

        return ans;
    }

    public static void main(String[] args) {
        int[] nums = { -4, -1, 0, 3, 10 };
        Square_Of_Sorted_Array obj = new Square_Of_Sorted_Array();
        System.out.println(Arrays.toString(obj.squareOfSortedArray(nums)));
    }
}
