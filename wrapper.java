
import java.util.ArrayList;



public class wrapper {
    public static void main(String[] args) {
        ArrayList<Integer> lst= new ArrayList<>();
        lst.add(10);
        lst.add(20);
        lst.add(30);
        lst.add(40);
        int sum = 0;
        for(Integer x: lst){
            sum += x;

        }
        System.out.println(sum);
    }
}
