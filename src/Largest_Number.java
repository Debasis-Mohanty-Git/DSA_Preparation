import java.util.Arrays;

public class Largest_Number {
    public static void main(String[] args) {
        int[] nums={10,2};
        String result=largestNumber(nums);
        System.out.println("The largest number is the array in string format will be :"+result);
    }

    private static String largestNumber(int[] nums) {
        String[] arr=new String[nums.length];
        for (int i = 0; i < nums.length; i++) {
            arr[i]=nums[i]+" ";
        }
        Arrays.sort(arr,(s1,s2)->(s1+s2).compareTo(s2+s1));
        StringBuilder sb=new StringBuilder("");

        for (int i = arr.length-1; i >=0; i--) {
            sb.append(arr[i]);
        }
        return sb.toString();
    }
}
