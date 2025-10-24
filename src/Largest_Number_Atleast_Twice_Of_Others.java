public class Largest_Number_Atleast_Twice_Of_Others {
    public int largestNumber(int[] num) {
        int max = -1;
        int sMax = -1;
        int maxIndex = -1;

        for (int i = 0; i < num.length; i++) {
            if (max <= num[i]) {
                sMax = max;
                max = num[i];
                maxIndex = i;
            } else if (sMax <= num[i]) {
                sMax = num[i];
            }
        }

        if (sMax * 2 <= max) {
            return maxIndex;
        } else {
            return -1;
        }
    }

    public static void main(String[] args) {
        int[] num = {3, 6, 1, 0};
        Largest_Number_Atleast_Twice_Of_Others obj = new Largest_Number_Atleast_Twice_Of_Others();
        System.out.println(obj.largestNumber(num));
    }
}
