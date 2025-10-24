public class Power0f_Two {
    public boolean isPowerOfTwo(int n){
        if(n<1){
            return false;
        } else if (n==1) {
            return true;
        }else {
            while(n%2==0){
                n=n/2;
            }
            if(n==1){
                return true;
            }
            else{
                return false;
            }
        }

    }
    public static void main(String[] args){
        Power0f_Two powerOfTwo=new Power0f_Two();
        System.out.println(powerOfTwo.isPowerOfTwo(8));
    }
}
