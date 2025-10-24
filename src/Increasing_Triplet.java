//O(n) time complexity
//public class Increasing_Triplet {
//    static boolean isTriplet(int[] nums) {
//        for (int i = 0; i < nums.length; i++) {
//            for (int j = i + 1; j < nums.length; j++) {
//                for (int k = j + 1; k < nums.length; k++) {
//                    if (nums[i] < nums[j] && nums[j] < nums[k]) {
//                        return true;
//                    }
//                }
//            }
//        }
//        return false;
//    }
//
//    public static void main(String[] args) {
//        int[] nums = {9, 8, 7, 6, 5};
//        System.out.println("Increasing Triplet: " + isTriplet(nums));
//    }
//}
//Time complexity O(n)
public class Increasing_Triplet {
    static boolean isTriplet(int[] nums) {
        int first=Integer.MAX_VALUE;
        int second=Integer.MAX_VALUE;
        int third=Integer.MAX_VALUE;

         for(int i=0;i<nums.length;i++){
             if(nums[i]<first){
                 first=nums[i];
             }else if(nums[i]<second){
                 second=nums[i];
             }else if(nums[i]<third){
                 third=nums[i];
                 return true;
             }
         }
         return false;
    }

    public static void main(String[] args) {
        int[] nums = {1,2,3,4,5};
        System.out.println("Increasing Triplet: " + isTriplet(nums));
    }
}

