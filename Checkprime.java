package Day2;

public class Checkprime {
    public static void main(String[] args) {
        int n=7;
        int count=1;
        for(int i=1;i<n;i++){

            if(n%i==0){
                count++;
            }

        }
        if(count==2){
            System.out.println("primenumber");
        }
        else{
            System.out.println("not prime");
        }
    }
    
}
