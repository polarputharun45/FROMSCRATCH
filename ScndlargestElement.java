

public class ScndlargestElement {
    public static void main(String[] args) {

        int [] arr ={10,20,40,30,20};

        int large=Integer.MIN_VALUE;
        int second=Integer.MIN_VALUE;

        for(int i =0; i<arr.length;i++){
            if(large<arr[i]){
                large=arr[i];
            }
            else if(second<arr[i]  && arr[i]<large ){
                second=arr[i];
            }
        }
        System.out.println(second);
        
    }
    
}
