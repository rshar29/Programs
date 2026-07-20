import java.util.Arrays;

public class ArraysElementsRev {

    public static void main(String[] args) {
        int[] arr={10,20,30,40,50};
        //int arr2[]={50,40,30,20,10};

        int left=0;
        int right=arr.length-1;

        while(left<right)
        {
            int temp=arr[left];
            arr[left]=arr[right];
            arr[right]=temp;
            left++;
            right--;
        }

        System.out.println(Arrays.toString(arr));
    }
}
