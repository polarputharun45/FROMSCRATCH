public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);
    

    int []arr = {10,30,20,40};
    

    int large=arr[0];

    for(int i =1; i<arr.length;i++){
        if(large<arr[i]){
            large=arr[i];
        }


    }
    System.out.println(large);
    
}