public class Duplicate_Nuumber {
    public static void main(String[] args) {
        int[] nums={1,4,4,3,2};
        int result=findDuplicate(nums);
        System.out.println("The duplicate number in the array is :"+result);
    }

    private static int findDuplicate(int[] nums) {
        int ans=0;
        for (int i = 0; i <nums.length ; i++) {
            int ele=nums[i];
            ele=Math.abs(ele);

            if(nums[ele]>0){
                nums[ele]=-nums[ele];
            }else{
               ans=ele;
               break;
            }
        }
        return ans;
    }
}
