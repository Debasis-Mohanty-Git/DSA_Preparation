public class Bulb_Switcher {
    public int bulbSwitcher(int n){

        int count=0;
        int i=1;
        while(i*i<=n){
            count ++;
            i++;
        }
        return count;
    }
    public static void main(String[] args) {
        int n=15;
        Bulb_Switcher obj=new Bulb_Switcher();
        System.out.println(obj.bulbSwitcher(n));
    }
}
