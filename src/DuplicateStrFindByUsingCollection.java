import java.util.*;
public class DuplicateStrFindByUsingCollection {

    public static void main(String[] args) {
        String[] str = {"Apple", "Banana", "Apple", "Orange", "Banana", "Banana"};

        Map<String,Integer> map = new HashMap<>();

        for(String st:str){
            map.put(st,map.getOrDefault(st,0)+1);
        }
        for(Map.Entry<String,Integer>entry:map.entrySet()){
            if(entry.getValue()>1){
                System.out.println(entry.getKey());
            }
        }
    }

}
