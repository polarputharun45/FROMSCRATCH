package Day2;
import java.util.*;

public class FIndfreqofeachelement {
    public static void main(String[] args) {
        int arr[] = {10,20,30,10,20};

        LinkedHashMap<Integer,Integer> map = new LinkedHashMap<>();

        for(int i=0;i<arr.length;i++){
            map.put(arr[i],map.getOrDefault(arr[i], 0)+1);
        }

        for(int key : map.keySet()){
            

            
            System.out.println(key+" "+map.get(key));
            
            
        }
    }
}
