import java.util.*;
public class Prog4 {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(10,20,5,30,15);

        int min = list.stream().reduce(Integer.MAX_VALUE, (a,b) -> a<b?a:b);

        System.out.println("Min = " + min);
    }
}