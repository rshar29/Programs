import java.util.Arrays;

public class ReverseStringWithoutReversingWords {

    public static void main(String[] args) {
        String str = "AI Proctoring System";
        String finalStr="";

        String[] words=str.split(" ");
        System.out.println(Arrays.toString(words));

        for(int i=words.length-1;i>=0;i--){
            finalStr=finalStr+words[i]+" ";
        }
        System.out.println(finalStr);
    }
}
