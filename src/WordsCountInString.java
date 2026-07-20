import java.util.HashMap;
import java.util.Map;

public class WordsCountInString {
    public void m1(){
        String str="Good GOOD morning Hyderabad Hyderabad";
        String str2=str.toUpperCase();
        String[] str3= str2.split(" ");
        Map<String,Integer> map=new HashMap<>();

        for(String st:str3){
            if(map.containsKey(st)){
                map.put(st,map.get(st)+1);
            }else {
                map.put(st,1);
            }
        }
        System.out.print(map);
    }
    public static void main(String[] args) {
            WordsCountInString obj=new WordsCountInString();
            obj.m1();
    }
}
