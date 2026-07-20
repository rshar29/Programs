public class MissingNumInArray {
    public static void main(String[] args) {

        int[] a={1,2,4,5,6};
        int n=6;
        int expectedSum=n*(n+1)/2;
        int actualSum=0;

        for(int i=0;i<a.length;i++){
            actualSum+=a[i];
        }
        int missingNum=expectedSum-actualSum;
        System.out.println("Missing number is: "+missingNum);


    }
}
