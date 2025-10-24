public class Water_Bottle {

    public int numWaterBottle(int numBottles, int numExchange) {
        int ans = numBottles;

        while (numBottles >= numExchange) {
            int newBottles = numBottles / numExchange;
            int remaining = numBottles % numExchange;

            ans += newBottles;
            numBottles = newBottles + remaining;
        }

        return ans;
    }

    public static void main(String[] args) {
        Water_Bottle bot = new Water_Bottle();
        System.out.println(bot.numWaterBottle(9, 3));
    }
}
