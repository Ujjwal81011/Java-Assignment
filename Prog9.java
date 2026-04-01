import java.util.*;
public class Prog9 {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("Java","Education","Stream");
        String result = list.stream()
                .reduce("", (a,b) -> countVowels(a)>countVowels(b)?a:b);

        System.out.println("Max Vowel String = " + result);
    }

    static int countVowels(String s){
        int count = 0;
        for(char c : s.toLowerCase().toCharArray()){
            if("aeiou".indexOf(c)!=-1){
                count++;
            }
        }
        return count;
    }
}