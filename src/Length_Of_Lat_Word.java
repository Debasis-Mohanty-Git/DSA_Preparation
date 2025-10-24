public class Length_Of_Lat_Word {
    public static void main(String[] args) {
        String s="Debasis Mohanty";
        int result=lastWordLength(s);
        System.out.println("The length of the last word in the string is : "+result);
    }

    private static int lastWordLength(String s) {
        int count=0;
        for (int i = s.length()-1; i >0 ; i--) {
            char ch=s.charAt(i);
            if(ch!=' '){
                count++;
            }else if(count!=0){
                break;
            }
        }
        return count;
    }
}
