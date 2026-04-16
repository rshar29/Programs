import static java.lang.StringUTF16.indexOf;

public class FirstAndLastOccurenceOfString {
    public static void main(String[] args) {
        String str="amazonaanazz";

        for(char c:str.toCharArray()){
            if(c=='a'){
                System.out.println("first occurence of a: "+str.indexOf(c));
                System.out.println("last occurence of a: "+str.lastIndexOf(c));
                break;
            }
        }
    }
}
