package Day2;

public class AmstrongNuumber {
    public static void main(String[] args) {
        int n =153;

        int org =n;
        int count=0;

        while(n>0){
            int d =n%10;
            count++;
            n=n/10;
            
        }

        int temp=org;
        int ans=0;

        while(temp>0){
            int m =temp%10;
            ans+=Math.pow(m,count);
            temp=temp/10;

        }

        if(org==ans){
            System.out.println("Ams");
        }
        else{
            System.out.println("not ams");
        }
    }
}
