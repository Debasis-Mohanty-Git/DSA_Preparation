public class Maximum_Ascending_SubArray {
    static int maxSumArray(int[] nums){
        int max=nums[0];
        int currentMax=nums[0];

        for(int i=1;i<nums.length;i++){
            if(nums[i-1]<nums[i]){
                currentMax+=nums[i];
            }else{
                max=Math.max(max,currentMax);
                currentMax=nums[i];
            }
        }
        max=Math.max(max,currentMax);
        return max;
    }
    public static void main(String[] args) {
        int[] nums={10,20,30,5,10,50};
        System.out.println("The sum of maximum subarray: "+maxSumArray(nums));
    }
}
