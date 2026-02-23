package Streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Streamexm {
    static void main() {
        List<Integer> nums= Arrays.asList(1,2,3,10,6,8,7,4,9,4,66,56,30,72,96);
        nums.stream().filter(n->n%2==0).mapToInt(Integer::intValue).forEach(System.out::println);

        int sum = nums.stream().reduce(0, (a, b) -> a + b);
        System.out.println("Sum = " + sum);
        nums.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);


    }
}
