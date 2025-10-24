import java.util.ArrayList;
import java.util.List;

public class Remove_Element {
    public int removeElement(int[] nums,int val)
    {
        int ptr=0;
        List<Integer> array=new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            if(nums[i]!=val){
                nums[ptr]=nums[i];
                array.add(nums[ptr]);
                System.out.println(array);
                ptr++;
            }
        }
        return ptr;
    }

    public static void main(String[] args){
        int[] nums={2,6,2,1,3,4};
        int val=2;
        Remove_Element obj=new Remove_Element();
        System.out.println(obj.removeElement(nums,val));

    }
}
