import java.util.ArrayList;
import java.util.List;

public class ArrList {
    public static void main(String[] args) {
        List<String> products=new ArrayList<>();
        products.add("headphones");
        products.add("mobile");
        products.add("tablet");
        products.add("football");

        System.out.println(products);

        System.out.println(products.size());
        System.out.println(products.get(0));
    }
}
