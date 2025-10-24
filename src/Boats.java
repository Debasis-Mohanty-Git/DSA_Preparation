import java.util.Arrays;

public class Boats {
    public static void main(String[] args) {
        int[] nums={2,3,9,4,10,11,9,6};
        int limit=11;
        int result =boatSave(nums,limit);
        System.out.println("The maximum boats required to save the people :"+result);
    }

    private static int boatSave(int[] nums, int limit) {
        int start=0;
        int end=nums.length-1;
        int count =0;
        Arrays.sort(nums);
        while(start<=end){
            if(nums[start]+nums[end]<=limit){
                start++;
                end--;
            }else{
                end--;
            }
            count++;
        }
        return count;
    }
}
