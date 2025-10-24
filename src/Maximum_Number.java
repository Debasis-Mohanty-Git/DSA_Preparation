public class Maximum_Number {
    public static void main(String[] args) {
        int[] nums = {-2, -1, -1, 1, 2,3,4};
        int result = findMaximum(nums);
        System.out.println("The maximum count between positive integer and negative integer is : " + result);
    }
//  This is order of n
//    private static int findMaximum(int[] nums) {
//        int nCount = 0;
//        int pCount = 0;
//        for (int ele : nums) {
//            if (ele > 0) {
//                pCount++;
//            } else if (ele < 0) {
//                nCount++;
//            }
//        }
//
//        return Math.max(nCount, pCount);
//
//    }

//  This is order of log(n)
    private static int findMaximum(int[] nums) {
        int lastNegIndex=lastNegative(nums)+1;
        int firstPosIndex=nums.length-firstPositive(nums);
        return Math.max(lastNegIndex,firstPosIndex);
    }

    public static int lastNegative(int[] nums){
        int start=0;
        int end=nums.length-1;
        int ans=-1;

        while(start<end){
            int mid=(start+end)/2;

            if(nums[mid]<0){
                ans=mid;
                start=mid+1;
            }else{
                end=mid-1;
            }
        }
        return ans;
    }

    public static int firstPositive(int[] nums){
        int start=0;
        int end=nums.length-1;
        int ans=10;

        while(start<end){
            int mid=(start+end)/2;

            if(nums[mid]>0){
                ans=mid;
                end=mid-1;
            }else{
                start=mid+1;
            }
        }
        return ans;
    }
}
