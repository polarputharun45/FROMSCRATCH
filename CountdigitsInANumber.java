package Day2;

public class CountdigitsInANumber {
    public static void main(String[] args) {
        int n =10121;

        int count=0;

        while(n>0){
            int d=n%10;
            count++;
            n=n/10;
        }
        System.out.println("count "+count);
    }
}
