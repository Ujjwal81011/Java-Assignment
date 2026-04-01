import java.util.*;
public class Prog20 {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("Java","Python","C++");

        String result = list.stream()
                .reduce((a,b) -> a + "," + b)
                .get();

        System.out.println(result);
    }
}