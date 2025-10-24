import java.util.Arrays;

public class Two_Sum {

    public int [] twoSum(int[] nums,int target){

        int[] ans=new int[2];
         for(int i=0;i<nums.length-1;i++){
             for(int j=i+1;j<=nums.length-1;j++){
                 if(nums[i]+nums[j]==target){
                     ans[0]=i;
                     ans[1]=j;
                     break;
                 }
             }
         }
        return ans;
    }
    public static void main(String[] args){
        Two_Sum obj = new Two_Sum();
        int[] nums = {2, 7, 11, 15};
        int target = 18;
        int[] result = obj.twoSum(nums, target);

        System.out.println("Indices: " + Arrays.toString(result));
    }
}
