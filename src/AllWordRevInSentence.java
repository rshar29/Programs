import java.util.Arrays;

public class AllWordRevInSentence {
    public static void main(String[] args) {

        String sentence = "Hello World its a war time";
        String[] words = sentence.split(" ");

//        String lastword=words[words.length-1];
//        words[words.length-1]=lastword;
//
//        String RevLast=new StringBuffer(lastword).reverse().toString();
//        words[words.length-1]=RevLast;
//
//        String result=String.join(" ", words);
//        System.out.println(result);

        for (int i = 0; i < words.length; i++) {
            words[i]=new StringBuffer(words[i]).reverse().toString();
        }
        String result=String.join(" ", words);
        System.out.println(result);




    }
}
