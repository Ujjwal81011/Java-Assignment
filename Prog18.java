import java.util.*;
public class Prog18 {
    public static void main(String[] args) {

        Map<String,Integer> m1 = new HashMap<>();
        m1.put("A",10);
        m1.put("B",20);

        Map<String,Integer> m2 = new HashMap<>();
        m2.put("A",5);
        m2.put("C",15);

        List<Map<String,Integer>> maps = Arrays.asList(m1,m2);

        Map<String,Integer> result = maps.stream()
                .reduce(new HashMap<>(), (a,b) -> {
                    b.forEach((k,v) -> a.merge(k,v,Integer::sum));
                    return a;
                });

        System.out.println(result);
    }
}