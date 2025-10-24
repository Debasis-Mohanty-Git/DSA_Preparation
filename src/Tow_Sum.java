import java.util.Arrays;

public class Tow_Sum {
    public int[] twoSum(int[] num, int target){
        int[] ans = new int[2];
        int start = 0;
        int end = num.length - 1;

        while(start < end){
            int sum = num[start] + num[end];

            if(sum == target){
                ans[0] = start ;
                ans[1] = end ;
                return ans;
            } else if(sum > target){
                end--;
            } else {
                start++;
            }
        }
        return ans;
    }

    public static void main(String args[]){
        int[] num = {2, 7, 11, 15};
        Tow_Sum obj = new Tow_Sum();

        int[] result = obj.twoSum(num, 13);
        System.out.println(Arrays.toString(result));
    }
}
