import java.util.ArrayList;
import java.util.List;

public class target_Indices_After_Sort {
    public static void main(String[] args) {
        int[] nums = {1, 2, 5, 2, 3};
        int target = 2;
        List<Integer> result = targetIndicesAfterSorting(nums, target);
        System.out.println("The target indices After sorting are: " + result);
    }

    private static List<Integer> targetIndicesAfterSorting(int[] nums, int target) {
        int num = 0;
        int tCount = 0;

        for (int ele : nums) {
            if (ele == target) {
                tCount++;
            } else if (ele < target) {
                num++;
            }
        }

        List<Integer> ans = new ArrayList<>();
        while (tCount > 0) {
            ans.add(num);
            num++;
            tCount--;
        }
        return ans;
    }
}
