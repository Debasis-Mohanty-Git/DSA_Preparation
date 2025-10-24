public class MaximumProductOfTwoElementsInAnArray {

    public int maxProduct(int[] num){
        int max=-1;
        int sMax=-1;

        for(int i=0;i<num.length;i++){
            if(max<num[i]){
                sMax=max;
                max=num[i];
            }else if(sMax<num[i]){
                sMax=num[i];
            }
        }
        int ans=(max)*(sMax);
        return ans;
    }
    public static void main(String[] args){
        MaximumProductOfTwoElementsInAnArray obj=new MaximumProductOfTwoElementsInAnArray();
        int[] num={2,4,1,7,9};
        int result=obj.maxProduct(num);

        System.out.println("Result: "+result);
    }
}
