import java.util.*;

public class Prog8 {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("Java","Programming","Hi");

        String longest = list.stream()
                .reduce("", (a,b) -> a.length()>b.length()?a:b);

        System.out.println("Longest = " + longest);
    }
}