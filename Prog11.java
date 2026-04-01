import java.util.*;
public class Prog11 {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,2,3,4);

        int result = list.stream()
                .reduce(1, (a,b) -> a * (b*b));

        System.out.println("Product of squares = " + result);
    }
}