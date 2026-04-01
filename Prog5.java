import java.util.*;

public class Prog5 {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("Java","Stream","API");

        String result = list.stream().reduce("", (a,b) -> a + " " + b);

        System.out.println("Result = " + result);
    }
}