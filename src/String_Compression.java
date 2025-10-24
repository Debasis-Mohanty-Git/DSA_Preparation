public class String_Compression {
    public static void main(String[] args) {
        char[] ch = {'a','a','b','b','c','c','c'};
        int result = compressString(ch);
        System.out.println("The length of the compressed string is: " + result);
        System.out.print("Compressed form: ");
        for (int i = 0; i < result; i++) {
            System.out.print(ch[i]);
        }
    }

    private static int compressString(char[] chars) {
        int index = 0;
        int i = 0;

        while (i < chars.length) {
            char currentChar = chars[i];
            int count = 0;


            while (i < chars.length && chars[i] == currentChar) {
                i++;
                count++;
            }

            chars[index++] = currentChar;
            if (count > 1) {
                String countStr = String.valueOf(count);
                for (char c : countStr.toCharArray()) {
                    chars[index++] = c;
                }
            }
        }
        return index;
    }
}
