import java.util.*;

public class Prog6 {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,2,3,4,5,6);

        int count = list.stream()
                .reduce(0, (a,b) -> (b%2==0)?a+1:a);

        System.out.println("Even Count = " + count);
    }
}