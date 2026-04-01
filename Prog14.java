import java.util.*;
class Person {
    String name;
    int age;

    Person(String name, int age){
        this.name = name;
        this.age = age;
    }
}

public class Prog14 {
    public static void main(String[] args) {
        List<Person> list = Arrays.asList(
                new Person("A",25),
                new Person("B",40),
                new Person("C",30)
        );

        Person oldest = list.stream()
                .reduce((a,b) -> a.age > b.age ? a : b)
                .get();

        System.out.println("Oldest = " + oldest.name);
    }
}