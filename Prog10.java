import java.util.*;
public class Prog10 {
    public static void main(String[] args) {
        String str = "hello";
        String reversed = Arrays.stream(str.split(""))
                .reduce("", (a,b) -> b+a);

        System.out.println("Reversed = " + reversed);
    }
}