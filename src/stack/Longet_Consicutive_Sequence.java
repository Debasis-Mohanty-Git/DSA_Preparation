package stack;

import java.util.HashMap;

public class Longet_Consicutive_Sequence {
    public static void main(String[] args) {
        int[] nums={100,4,200,1,3,2,5};
        int result=longetConsicutive(nums);
        System.out.println("The longest consicutive no is :"+result);
    }

    private static int longetConsicutive(int[] nums) {
        HashMap<Integer,Boolean> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],false );
        }

        for(int key:map.keySet()){
            if(map.containsKey(key-1)==false){
                map.put(key,true);
            }
        }

        int max=0;
        for (int key :map.keySet()) {
            int k=1;
            if(map.get(key)==true){
                while(map.containsKey(key+k)==true){
                    k++;
                }
            }
            max=Math.max(max,k);
        }

        return max;
    }
}
