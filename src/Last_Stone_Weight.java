import java.util.Collection;
import java.util.Collections;
import java.util.PriorityQueue;

public class Last_Stone_Weight {
    public static void main(String[] args) {
        int[] nums={2,7,4,1,8,1};
        int result=lastStoneWeight(nums);
        System.out.println("The last stome weight is :"+result);
    }

    private static int lastStoneWeight(int[] nums) {
        PriorityQueue<Integer> queue=new PriorityQueue<>(Collections.reverseOrder());

        for(int ele:nums){
            queue.add(ele);
        }

        while(queue.size()>1){
            int max=queue.remove();
            int sMax=queue.remove();

            int nStone=max-sMax;

            if(nStone!=0){
                queue.add(nStone);
            }
        }
        if(queue.size()==0){
            return 0;
        }else{
            return queue.remove();
        }
    }
}
