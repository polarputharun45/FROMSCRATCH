

import java.util.*;
public class FindDuplicateelements {
    public static void main(String[] args) {
        int arr[]={10,20,20,10,20,30};


        LinkedHashMap<Integer,Integer> map = new LinkedHashMap<>();



        for(int i =0; i<arr.length;i++){
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
           
        }
        for(int key :map.keySet()){
            if(map.get(key)>1){
                System.out.println(key);
            }
        }
    }
}
