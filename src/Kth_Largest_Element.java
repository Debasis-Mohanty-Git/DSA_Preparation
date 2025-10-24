import java.util.Arrays;
import java.util.PriorityQueue;

public class Kth_Largest_Element {
    public static void main(String[] args) {
        int[] nums={3,2,5,6,4};
        int k=2;

        int result=kthLargestElement(nums,k);
        System.out.println("the kth largest element is :"+result);
    }

    private static int kthLargestElement(int[] nums, int k) {

        PriorityQueue<Integer> queue=new PriorityQueue<>();

        for(int i=0;i<nums.length-1;i++){
            if(queue.size()<k){
                queue.add(nums[i]);
            } else if (queue.peek()<nums[i]) {
                queue.remove();
                queue.add(nums[i]);
            }
        }
        return queue.peek();
    }
}
