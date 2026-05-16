public class InSentenceWordsCount {
    public static void main(String[] args) {
        String str="welcome to java programming";
        int count=0;

        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);

            if(ch==' '){
                count++;
            }
        }
        System.out.println("number of words: "+(count+1));
    }
}
