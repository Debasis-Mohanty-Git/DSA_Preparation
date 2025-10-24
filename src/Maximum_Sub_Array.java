public class Maximum_Sub_Array {
    public static void main(String[] args) {
        int[] nums={-2,-1,-3,4,-1,2,1,-5,4};
        int maxSub=maxSubArray(nums);
        System.out.println("The maximum Sum is :"+maxSub);
    }

    private static int maxSubArray(int[] nums) {
        int currentSum=nums[0];
        int max=nums[0];

        for(int i=1;i<nums.length;i++){
            if(currentSum+nums[i]>nums[i]){
                currentSum+=nums[i];
            }else{
                currentSum=nums[i];
            }
            max=Math.max(max,currentSum);
        }
        return max;
    }
}
