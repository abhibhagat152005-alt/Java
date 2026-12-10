import java.util.*;

public class elseifstatement {
    public static void main(String agrs[]){
        //else if statement:- when if statement is true then else if statement will not check.
        int age = 13;
        if( age >= 18){
            System.out.println("adult");
        }
        else if (age >= 13 && age<18){
            System.out.println("teenager");
        }
        else{
            System.out.println("child");
        }
    }
    
}
