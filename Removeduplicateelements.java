public class Removeduplicateelements {
    public static void main(String[] args) {
        int arr[] = {10,10,20,10};


        for(int i=0;i<arr.length;i++){
            boolean b = false;
            for(int j=0;j<i;j++){
                if(arr[i]==arr[j]){
                    b =true;
                    break;
                }
            }
            if(!b){
            System.out.println(arr[i]);
        }
        }
        
    }
}
