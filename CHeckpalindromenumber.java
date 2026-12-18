package Day2;

public class CHeckpalindromenumber {
    public static void main(String[] args) {
        int n =121;

        int org=n;
        int rev=0;
        while(n>0){
            int d= n%10;
            rev=rev*10+d;
            n=n/10;

        }
        if(org==rev){
            System.out.println("palindrome");
        }
        else{
            System.out.println("not palindrome");
        }
    }
    
}
