import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class AddArrayFormOfInteger {

    public List<Integer> addToarrayForm(int[] num, int k) {
        List<Integer> ans = new ArrayList<>();
        int p = num.length - 1;
        int carry = 0;

        while (p >= 0 || k > 0 || carry > 0) {
            int numVal = (p >= 0) ? num[p] : 0;
            int d = k % 10;

            int sum = numVal + d + carry;
            ans.add(sum % 10);
            carry = sum / 10;

            p--;
            k = k / 10;
        }

        Collections.reverse(ans);
        return ans;
    }

    public static void main(String[] args) {
        AddArrayFormOfInteger obj = new AddArrayFormOfInteger();
        int[] num = {1, 2, 0, 0};
        int k = 34;

        List<Integer> result = obj.addToarrayForm(num, k);
        System.out.println("Result: " + result);
    }
}
