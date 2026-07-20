public class DuplicateChar {
    public static void main(String[] args) {
        String str="Good";
        String str2=str.toUpperCase();
        char[] ch=str2.toCharArray();

        for(int i=0;i<ch.length;i++){
            for(int j=i+1;j<ch.length;j++){
                if(ch[i]==ch[j] && ch[i]!=' '){
                    System.out.print(ch[i]+ " ");
                    break;
                }
            }
        }
    }
}
