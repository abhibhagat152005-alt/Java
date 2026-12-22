import java.util.*;
public class function {
    public static void printHelloworld(){ //if at the place of void is int then at the end apply "return"
        System.out.println("Hello world");
        //return;
    }

    public static int calculateSum(int num1, int num2){ //parameters or formal parameter
        int sum = num1 + num2;
        return sum;


    }
    public static void swap(int a, int b){
        //swap
        int temp = a;
        a = b;
        b = temp;
    }
    public static int multiply(int a , int b){
        int product = a * b;
        return product;
    }
    public static int factorial(int n){
        int f = 1;

        for(int i=1; i<=n; i++){
            f = f*i;
        }
        return f;//factorial of n
    }
    public static int binCoeff(int n, int r){
        int fact_n = factorial(n);
        int fact_r = factorial(r);
        int fact_nmr = factorial(n-r);

        int binCoeff = fact_n /(fact_r * fact_nmr);
        return binCoeff;
    } 
    //function to calc sum of 2 nums
    //public static int sum(int a,int b){
      //  return a + b;
    //}
    //function to calc sum of 3 nums
    public static int sum(int a ,int b ,int c){
        return a + b + c;
    }
    //fun to cal int sum
    public static int sum(int a,int b){
        return a+b;
    }
    //fun to cal float sum 
    public static float sum(float a,float b){
        return a+b;
    }
    //check if a number is prime or not
    //corner cases
    //2
    public static boolean isPrime(int n){
        for(int i =2; i<=Math.sqrt(n);i++){
            if(n%i==0){
                return false;

            }
        }
        return true;
    }

    public static void primesInRange(int n){
        for(int i=2; i<=n;i++){
            if (isPrime(i)){
                System.out.print(i+" ");
            }
        }
        System.out.println();
    }
    //Binary to DEcimal
    public static void binToDec(int binNum){
        int myNum = binNum;
        int pow = 0;
        int decNum = 0;

        while(binNum>0){
            int lastDigit=binNum%10;
            decNum = decNum + (lastDigit*(int)Math.pow(2,pow));
            pow++;
            binNum= binNum/10;
        }
        System.out.println("decimal of " + myNum + " = " + decNum);
    }
    //Deccimal to binary
    public static void decToBin(int n){
        int myNum = n;
        int pow = 0;
        int binNum = 0;

        while(n>0){
            int rem = n%2;
            binNum = binNum + (rem * (int)Math.pow(10,pow));
            pow++;
            n = n/2;
        }
        System.out.println("binary from of " + myNum + " = " + binNum);
    }
        public static void main(String args[]){
       // printHelloworld();//function call
        //Scanner sc = new Scanner(System.in);
        //int a = sc.nextInt();
        //int b = sc.nextInt();
        //int sum = calculateSum(a,b);//arguments or actual parameter
        //System.out.println("sum is : " + sum);

        //make a function and take input a and b.find it's sum

        // int a = 3;
        //int b = 5;
        //int prod=multiply(a,b);
        //System.out.println("a*b="+prod);


        //factorial of a number  
        //System.out.println(factorial(4));   

        //binomial coefficient
        //System.out.println(binCoeff(5 ,2));

        //System.out.println(sum(3,5));
      //System.out.println(sum(3.2f,4.8f));


        //binToDec(10101);
        //decToBin(7);
        
        int s = 45;//block scope
        
        System.out.println(s);

        }
    }

