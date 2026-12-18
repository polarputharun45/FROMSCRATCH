package Day2;

public class LCMofTwoNumbers {
    public static void main(String[] args) {
        int a =10;
        int b =12;

        int max= Integer.max(a,b);
        int min =Integer.min(a,b);

        while(min!=0){
            int temp=min;
            min=max%min;
            max=temp;
        }
        int gcd=max;

        int lcm =a*b/gcd;
        System.out.println(lcm);
    }
}
