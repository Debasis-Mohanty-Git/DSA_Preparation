public class Reverse_Words_IN_A_String {
    public static void main(String[] args) {
        String s="The Sky is blue";
        String result=reverseString(s);
        System.out.println("After reversing the string we will get :"+result);
    }

    private static String reverseString(String s) {
        String[] arr=s.split("\\s+");
        StringBuilder sb=new StringBuilder("");

        for (int i = arr.length-1; i >=0 ; i--) {
            sb.append(arr[i]+" ");
        }
        String ans=sb.toString();
        ans=ans.trim();

        return ans;
    }
}
