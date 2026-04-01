import java.util.*;
public class Prog16 {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(10,20,30,40,50);

        int secondMax = list.stream()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .get();

        System.out.println("Second Largest = " + secondMax);
    }
}