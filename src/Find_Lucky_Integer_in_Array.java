import java.util.HashMap;

public class Find_Lucky_Integer_in_Array {
    static int luckyInteger(int[] nums){
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i=0;i<nums.length;i++){
            int element = nums[i];
            if(map.containsKey(element)){
                map.put(element, map.get(element) + 1);
            } else {
                map.put(element, 1);
            }
        }

        int ans = -1;
        for(int key: map.keySet()){
            if(map.get(key) == key){
                ans = Math.max(ans, key);
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int nums[] = {2, 2, 3, 4};
        System.out.println("The lucky Integer in array is: " + luckyInteger(nums));
    }
}
