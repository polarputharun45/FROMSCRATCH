package Day2;

public class FindGcdOfTwoNumber {
    public static void main(String[] args) {
        int a =12;
        int b =18;

        int max=Integer.max(a,b);
        int min=Integer.min(a,b);


        while(min!=0){
            int temp=min;
            min=max%min;
            max=temp;
        }
        System.out.println(max);
    }
}
