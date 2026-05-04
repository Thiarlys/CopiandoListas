import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1,2,3,4);
        List<Double> doubleNumbers = Arrays.asList(2.0,5.3);
        List<Object> objects = new ArrayList<Object>();

        copy(numbers, objects);
        printList(objects);

        copy(doubleNumbers, objects);
        printList(objects);


    }

    public static void copy(List<? extends Number> source, List<? super Number> destiny) {
        destiny.addAll(source);
    }

    public static void printList(List<?> list) {
        for (Object obj : list) {
            System.out.print(obj + " ");
        }
        System.out.println();
    }
}
