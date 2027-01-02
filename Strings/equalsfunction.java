package Strings;
public class equalsfunction {
    public static void main(String[] args) {
        String s1 = "tony";
        String s3 = new String("tony");

        if(s1.equals(s3)){
            System.out.println("s1 and s3 String are equal");
        }else{
            System.out.println("Strings are not equal.");
        }

    }
}
