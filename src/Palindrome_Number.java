public class Palindrome_Number {
    public boolean isPalendrome(int x){
      if(x<0){
          return false;
      }
      int original=x;
      int reversed=0;
      while(x>0){
         int lastDigit=x%10;
          reversed=reversed*10+lastDigit;
          x=x/10;
        }
      if(original==reversed){
          return true;
      }else{
          return false;
      }
    }
    public static void main(String[] args){
        Palindrome_Number obj=new Palindrome_Number();
        System.out.println(obj.isPalendrome(10));
    }
}
