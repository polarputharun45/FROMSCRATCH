public class SortArray {
    public static void main(String[] args) {
        int arr[] = {10,20,30,53,20,10};


        for(int i =0; i<arr.length;i++){
            for(int j=0; j<arr.length;j++){
                if(arr[j]>arr[i]){
                    int temp=arr[j];
                    arr[j]=arr[i];
                    arr[i]=temp;
                }
            }
        }
        for(int i =0; i<arr.length;i++){
            System.out.println(arr[i]);
        }
    }
}
