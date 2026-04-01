import java.util.*;
public class Prog19 {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,2,3,4);

        int result = customReduce(list, 0);

        System.out.println("Sum = " + result);
    }

    static int customReduce(List<Integer> list, int identity){
        int result = identity;
        for(int i : list){
            result = result + i; 
        }
        return result;
    }
}