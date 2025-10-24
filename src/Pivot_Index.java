public class Pivot_Index {
    public static void main(String[] args) {
        int[] nums={1,7,3,6,5,6};
        int result=pivotElement(nums);
        System.out.println("The pivot element is :"+result);
    }

    private static int pivotElement(int[] nums) {
        int rightSum=0;
        for (int ele:nums) {
            rightSum+=ele;
        }

        int leftSum=0;
        for(int i=0;i<nums.length;i++){
            rightSum-=nums[i];

            if(rightSum==leftSum){
                return i;
            }
            leftSum+=nums[i];
        }
        return -1;
    }
}
