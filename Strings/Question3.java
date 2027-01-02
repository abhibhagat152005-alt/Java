package Strings;
public class Question3 {
    public static void main(String[] args){
        String fruits[]={"apple","mango", "banana"};
        String largest=fruits[0];
        for(int i = 0; i<fruits.length; i++){
           if(largest.compareTo(fruits[i])<0){
            largest = fruits[i];
           }
        }
        System.out.println(largest);
    }
}

// time complexity = O(x * n)

// str1.compareTo(str2) -> In compareTo function capital letter and small letter of same letter are not equal. 
// example - 'a'!= 'A'

// str1.comparetoignoreCase(str2) -> In comparetoignoreCase function capital and small letter of same letter treate eually.
// example - 'a'='A'
