import java.util.*;

public class Prog7 {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,2,3,4,5,6);

        int sum = list.stream()
                .reduce(0, (a,b) -> (b%2==0)?a+b:a);

        System.out.println("Even Sum = " + sum);
    }
}