public class VowelConsonent {
    public static void main(String[] args) {
        String str="apple";


        for(int i=0;i<str.length(); i++){

            char ch=str.charAt(i);

            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
                System.out.println("Characters vowel: "+ ch);
            }else{
                System.out.println("Characters consonent: "+ ch);
            }

        }

    }

}
