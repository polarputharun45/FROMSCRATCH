package Day2;

public class FindmissingNumber {
    public static void main(String[] args) {
        int arr[] = {10,20,30,50};
        int sum =0;
        int n =5;

        int d =10;
        int total=d*n*(n+1)/2;

        for(int i =0; i<arr.length; i++){
            sum=sum+arr[i];
        }

        int ans = total-sum;
        System.out.println(ans);

    }
    
}
