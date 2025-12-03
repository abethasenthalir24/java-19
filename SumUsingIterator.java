import java.util.ArrayList;
import java.util.Iterator;

public class SumUsingIterator {
    public static void main(String[] args) {

        
        ArrayList<Integer> numbers = new ArrayList<>();

        
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);

       
        Iterator<Integer> itr = numbers.iterator();

        
        int sum = 0;

        
        while (itr.hasNext()) {
            int num = itr.next();
            sum += num;
        }

        
        System.out.println("Sum of elements in the list: " + sum);
    }
}

