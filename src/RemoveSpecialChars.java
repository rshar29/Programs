public class RemoveSpecialChars {
    public static void main(String[] args) {

        String text = "Order#123@Delivered!";

        char[] arr = text.toCharArray();
        StringBuffer sb = new StringBuffer();

        for(int i=0;i<arr.length;i++){
            if(Character.isLetterOrDigit(arr[i])){  //if need to print chats with number -Order123Delivered
                //if(Character.isLetter(arr[i])){  //if need to print just chars- OrderDelivered
                 sb.append(arr[i]);

            }
        }
        System.out.println(sb.toString());
    }
}
