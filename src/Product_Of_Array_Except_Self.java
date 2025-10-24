public class Product_Of_Array_Except_Self {

    public int[] productOfArrayExceptSelf(int[] num, int element) {
        int n = num.length;
        int[] right = new int[n];
        int product = 1;


        for (int i = n - 1; i >= 0; i--) {
            product = product * num[i];
            right[i] = product;

        }

        int[] ans = new int[n];
        int left = 1;


        for (int i = 0; i < n - 1; i++) {
            ans[i] = left * right[i + 1];
            left = left * num[i];
        }
        ans[n - 1] = left;

        return ans;
    }

    public static void main(String args[]) {
        int[] num = {1, 2, 3, 4};
        Product_Of_Array_Except_Self obj = new Product_Of_Array_Except_Self();
        int[] res = obj.productOfArrayExceptSelf(num, 1);


        for (int val : res) {
            System.out.print(val + " ");
        }
    }
}
