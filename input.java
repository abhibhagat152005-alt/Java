import java.util.*;

public class input {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
       // String input = sc.next();  // next function only operate till first space
       // System.out.println(input);

        String name = sc.nextLine(); //sc.nextLine also operate after space
        System.out.println(name);

        //for integer
        int number = sc.nextInt();
        System.out.println(number);

        //for float
        float price = sc.nextFloat();
        System.out.println(price);
    }
}
