import java.util.*;

public class ArraysCC {
    public static void update(int marks[],int nonchangable){
        nonchangable = 10;
        for(int i = 0; i<marks.length; i++){
            marks[i]=marks[i]+1;

        }
    }
    //linear search
    public static int linearSearch(int numbers[],int key){

        for(int i=0; i<numbers.length; i++){
            if(numbers[i] == key){
                return i;
            }
        }
        return -1;

    }
    //Largest Number in Array
    public static int getLargest(int numbers[]){
        int largest = Integer.MIN_VALUE; // -infinity
        int smallest = Integer.MAX_VALUE;

        for(int i=0; i<numbers.length; i++){
            if(largest < numbers[i]){
                largest = numbers[i];
            }
            if(smallest > numbers[i]){
                smallest = numbers[i];
            }
        }
        System.out.println("smallest value is : "+smallest);
        return largest;
    }

    //Binary Search
    public static int binarySearch(int numbers[], int key){
        int start = 0, end = numbers.length-1;

        while(start <= end){
            int mid = (start + end)/2; 

            //comparisons
            if(numbers[mid] == key){
                return mid;
            }
            if(numbers[mid]<key){
                start = mid+1;
            } else{
                end = mid-1;
            }
        }
        return -1;
    }
    public static void reverse(int numbers[]){
        int first =0, last=numbers.length-1;

        while(first < last){
            //swap
            int temp = numbers[last];
            numbers[last] = numbers[first];
            numbers[first] = temp;

            first++;
            last--;
        }
    }
    //pair ia an array
    public static void printPairs(int numbers[]){
        int tp = 0;
        for(int i = 0; i<numbers.length; i++){
            int curr = numbers[i];//2,4,6,8,10
            for(int j=i+1;j<numbers.length; j++){
                System.out.print("("+ curr +","+ numbers[j]+")");
                tp++;

            }
            System.out.println();
        }
        System.out.println("Total pairs = "+tp); 
    }

    //print subarray
    public static void printSubarray(int numbers[]){
        int ts = 0;
        for(int i=0; i<numbers.length; i++){
            int start = i;
            for(int j=i; j<numbers.length; j++){
                int end=j;
                for(int k = start; k<=end; k++){//print
                    System.out.print(numbers[k]+" ");//psubarray
                }
                ts++;
                System.out.println();
            }
            System.out.println();
        }
        System.out.println("Total subarrays = "+ ts);
    }
    //MAX subarray sum
    public static void maxSubarraySum(int numbers[]){
        int currSum = 0;
        int maxSum = Integer.MIN_VALUE;
        int prefix[] = new int[numbers.length];
        prefix[0]= numbers[0];
        //calculate prefix array
        for(int i = 1; i<prefix.length; i++){
            prefix[i]= prefix[i-1]+ numbers[i];

        }

        for(int i = 0; i<numbers.length; i++){
            int start = i;
            for(int j=i; j<numbers.length; j++){
                int end=j;

                currSum = start == 0 ? prefix[end] : prefix[end] - prefix[start-1];

                //currSum = 0;
                // for(int k = start; k<=end; k++){
                //     currSum += numbers[k];
                // }
                //System.out.println(currSum);
                if(maxSum < currSum){
                    maxSum = currSum;
                }
            }
        }
        System.out.println("max sum = " + maxSum);
    }
    //kadane's algorithm for max subarray sum

    public static void kadanes(int numbers[]){
        int ms= Integer.MIN_VALUE;
        int cs= 0;

        for(int i=0; i<numbers.length;i++){
            cs = cs + numbers[i];
            if(cs<0){
                cs=0;
            }
            ms = Math.max(cs,ms);
        }
        System.out.println("our max subarray sum is : " + ms);

    }
    //Trapping Rainwater

    public static int trappedRainwater(int height[]){
        int n  = height.length;
        //calculate left max boundary- array
        int leftMax[] = new int[n];
        leftMax[0] = height[0];
        for(int i = 1; i<n; i++){
            leftMax[i] = Math.max(height[i], leftMax[i-1]);
        }
        //calculate right max boundary- array
        int rightMax[] = new int[n];
        rightMax[n-1] = height[n-1];
        for(int i = n-2; i>=0; i--){
            rightMax[i] = Math.max(height[i], rightMax[i+1]);
        }

        int trappedWater = 0;
        //loop
        for(int i=0; i<n; i++ ){
            //waterLevel = min(leftmax bound, rightmax bound)
           int waterLevel=Math.min(leftMax[i],rightMax[i]);  
           //trapped water = waterlevel - height[i]
            trappedWater += waterLevel-height[i]; 
        }
        return trappedWater;
        
    }

    // best time to buy & sell stock
    public static int buyAndSellStock(int prices[]){
        int buyPrice = Integer.MAX_VALUE;
        int maxProfit = 0;

        for(int i = 0; i<prices.length; i++){
            if(buyPrice < prices[i]){
                int profit = prices[i]-buyPrice;
                maxProfit = Math.max(maxProfit,profit);
            } else {
                buyPrice = prices[i];
            }
        }
        return maxProfit;
    }
    public static void main(String args[]){

        // int marks[] ={97,98,99};
        // int nonchangable = 5;
        // update(marks,nonchangable);

        // //print our marks
        // for(int i=0; i<marks.length; i++){
        //     System.out.print(marks[i]+" ");
        // }
        // System.out.println();

       // Scanner sc = new Scanner(System.in);
    //     marks[0] = sc.nextInt();//physic
    //     marks[1] = sc.nextInt();//chemistry
    //     marks[2] = sc.nextInt();//math
     //System.out.println("Length of array = " + marks.length);

    //     System.out.println("physic "+ marks[0] );
    //     System.out.println("chemistry "+ marks[1] );
    //     System.out.println("Math "+ marks[2] );

    //     int percentage = (marks[0]+marks[1]+marks[2])/3;
    //     System.out.println("Percentage = " + percentage + "%");

    //     //update
    //     //marks[2]=100;
    //      //System.out.println("Math"+ marks[2] );

    //      //changes
    //      //marks[2]= marks[2]+1;
    //       //System.out.println("Math"+ marks[2] );



    //for linear search

    // largest value

    //int numbers[]= { 1,2,6,3,5};
    //System.out.println("largest value is : "+getLargest(numbers));
    
    //Binary Search
    //int numbers[]={2,4,6,8,10,12,14};
    //int key = 10;
    //System.out.println("index for key is :" + binarySearch(numbers,key));
    
//reverse an array

    //    int numbers[]={2,4,6,8,10};
    //    reverse(numbers);

    //    for(int i=0;i<numbers.length; i++){
    //     System.out.print(numbers[i]+" ");
    //     }
    //     System.out.println();

//pairs in an array
    //int numbers[]={2,4,6,8,10};
    //printPairs(numbers);
 
//print subarray  
     // int numbers[]={2,4,6,8,10};  
     // printSubarray(numbers); 

//max subarray sum   
    //int numbers[]={2,4,6,8,10};
      //maxSubarraySum(numbers);


//kadanes algorithm
        //int numbers[]= {-2,-3,4,-1,-2,1,5,-3};
        //kadanes(numbers);

//trappedRainwater
    //int height[]= {4,2,0,6,3,2,5};
    //System.out.println(trappedRainwater(height));

//best time to buy and sell stock
     int prices[]= {7,1,5,3,6,4};//O(n)
     System.out.println(buyAndSellStock(prices));    

     }
    
}
