public class Average_Excluding_Maximum_Minimum {
    public static void main(String[] args) {
        double[] salary={4000,3000,1000,2000};
        double result=average(salary);
        System.out.println("The average salary excluding minimum and maximum :"+result);
    }

    private static double average(double[] salary) {

            double max=salary[0];
            double min=salary[0];
            double sum=salary[0];

        for (int i = 1; i <salary.length ; i++) {
            if(max<salary[i]){
                max=salary[i];
            }
            if(min>salary[i]){
                min=salary[i];
            }
            sum=sum+salary[i];
        }
        sum=sum-min-max;
        double ans=sum/(salary.length-2);
        return ans;
    }
}
