public class RevStrByTemp {

    public void revStrByTemp() {
        String str = "popat";
        char[] arr = str.toCharArray();
        int start = 0, end = arr.length - 1;
        while (start < end) {
            char temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
        System.out.println("Original String: " + str);
        System.out.println("Reversed String: " + new String(arr));
    }

    public static void main(String[] args) {
        RevStrByTemp obj = new RevStrByTemp();
        obj.revStrByTemp();

    }
}
