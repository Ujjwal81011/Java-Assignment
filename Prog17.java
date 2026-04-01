import java.util.*;
public class Prog17 {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,2,3,4);

        int sum = list.stream()
                .reduce(0, (a,b) -> a + (b*b));

        System.out.println("Sum of squares = " + sum);
    }
}