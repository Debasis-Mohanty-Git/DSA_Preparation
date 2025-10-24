public class Missing_number {

    public int missingNumber (int[] num){

        int range=num.length;
        int actualSum=range*(range+1)/2;

        int currentSum=0;
        for(int i=0;i<num.length;i++){
            currentSum=currentSum+num[i];
        }

        int ans=actualSum-currentSum;
        return ans;
    }

    public static void main(String[] args){
        int[] num={0,1,3};
        Missing_number mn=new Missing_number();
        int missingNumber=mn.missingNumber(num);
        System.out.println(missingNumber);

    }
}
