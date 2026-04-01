import java.util.*;
public class Prog3 {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(10,20,5,30,15);

        int max = list.stream().reduce(Integer.MIN_VALUE, (a,b) -> a>b?a:b);
        
        System.out.println("Max = " + max);
    }
}