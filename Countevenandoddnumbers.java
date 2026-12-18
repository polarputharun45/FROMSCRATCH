package Day2;

public class Countevenandoddnumbers {
    public static void main(String[] args) {
        
    
    int arr[] ={10,11,30,33,50};


    int even =0;
    int odd=0;
    for(int i =0; i<arr.length; i++){
        if(arr[i]%2==0){
            even=even+arr[i];
        }
        else{
            odd =odd+arr[i];
        }
    }
    System.out.println("even "+even);
    System.out.println("odd "+odd);
}
}
