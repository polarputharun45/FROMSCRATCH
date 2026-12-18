package Day2;

public class FindLargestOfThreeNumbers {
    public static void main(String[] args) {
        int a=10;
        int b=4;
        int c=10;

        if(a<b && b>c){
            System.out.println(b);

        }
        else if(b<c && c>a ){
            System.out.println(c);
        }
        else{
            System.out.println(a);
        }
    }
}
