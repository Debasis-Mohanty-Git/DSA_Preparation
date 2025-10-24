public class Container_With_Maximum_Water {

    static int maxArea(int[] height){
        int maxCapacity=0;
        int start=0;
        int end=height.length-1;

        while(start<end){
            int h=Math.min(height[start],height[end]);
            int w=end-start;

            int currentCapacity=h*w;
            maxCapacity=Math.max(currentCapacity,maxCapacity);
            if(height[start]<height[end]){
                start++;
            }else{
                end--;
            }
        }
        return maxCapacity;
    }
    public static void main(String[] args) {
        int[] height={1,8,6,2,5,4,8,3,7};
        System.out.println("Maxmimum capacity: "+maxArea(height));
    }
}
