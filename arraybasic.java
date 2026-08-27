/* Basics Array 
1.Print all elements of an array
2.Sum of all elements
3.Find maximum element
4.Find minimum element
5.Find max and min element then diffrenece = max-min
6.Find second largest element
7.Find second smallest element
8.Count even and odd numbers
9.Reverse an array
10.Copy one array into another
11.Check if an element exists (Linear Search)
12.Count frequency of an element
13.Find index of an element
14.Calculate average of array
15.Count positive, negative and zero elements
16.Left rotate array by one position
17.Check Duplicates

*/

// Ques.1
    // public static void main(String[] args){
    //     Scanner sc = new Scanner(System.in);
    //     // Take size of array
    //     System.out.print("give array size:");
    //     int num = sc.nextInt();
    //     // Create array
    //     int arr[] = new int[num];
    //     // Take input from user
    //     for (int i = 0; i < arr.length; i++){
    //         arr[i] = sc.nextInt();
    //     }
    //     // Print array elements
    //     for (int j = 0; j < arr.length; j++) {
    //         System.out.println("Array is: " + arr[j]);
    //     }
    // }


//Que.2
// public class arraybasic {
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         // Take size of array
//         System.out.print("enter array size:");
//         int k = sc.nextInt();
//         // Create array
//         int sum=0;
//         // Take input from user
//         for (int i = 0; i < k; i++){
//             //store all num input array in sum 
//             sum +=sc.nextInt();  
//         }
//         //now print sum
//         System.out.println("sum is:"+ sum);
//     }
// }

//Que.3
// public class arraybasic {
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         // Take size of array
//         System.out.print("enter array size:");
//         int n = sc.nextInt();
//         int arr[]= new int[n];
//         // Take input from user
//         for (int i = 0; i < arr.length; i++){
//             arr[i]=sc.nextInt();
//         }
//         int max= arr[0];

//         for (int i = 1; i < arr.length; i++){
//             if(arr[i]>max){
//                 max=arr[i];
//             }
//         }
//         System.out.println("Maximum element is: " + max);
//     }
// }


//Que.4
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("enter array size");
//         int n= sc.nextInt();
//         int arr[]=new int[n];
//         for(int i=0;i<arr.length;i++){
//             arr[i]=sc.nextInt();
//         }
//         int min= arr[0];
//         for(int i=1; i<arr.length;i++){
//             if(arr[i]<min){
//                 min=arr[i];
//             }
//         }
//         System.out.println("min is:"+min);
//     }
// }

//Que.5
// public class arraybasic{
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.print("enter array size");
//         int n= sc.nextInt();
//         int arr[]=new int[n];
//         for(int i=0;i<arr.length;i++){
            
//             arr[i]=sc.nextInt();
//         }
//         int min= arr[0];
//         int max= arr[0];
//         for(int i=1; i<arr.length;i++){
//             if(arr[i]<min){
//                 min=arr[i];
//             }
//         }
//          for(int i=1; i<arr.length;i++){
//             if(arr[i]>max){
//                 max=arr[i];
//             }
//         }
//         System.out.println("min is:"+min);
//         System.out.println("max is:"+max);

//         int diff= max-min;
//         System.out.println("Difference is:"+diff);
//     }
// }


//Que.6 Find second largest element
public static int secondLargest(int[]arr){
    int largest= Integer.MIN_VALUE;
    int second= Integer.MIN_VALUE;
    for(int i=0;i<arr.length;i++){
        if(arr[i]>largest){
            largest=second;
            largest=arr[i];
        }
        else if(arr[i]>second && arr[i] !=largest){
            second=arr[i];
        }
    }
    return second;
}
//Que.7 Find second smallest element

//Que.8 Count Even and Odd num
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int arr[] = new int[n];
//         int evenCount =0;
//         int oddCount =0;
        
//         for(int i=0;i<arr.length;i++){
//             arr[i] = sc.nextInt();
//             if(arr[i]%2==0){
//             evenCount++;
//             }
//             else{

//                 oddCount++;
//             }
//         }   
//         System.out.println("evencount is:"+ evenCount);
//         System.out.println("oddcount is:"+ oddCount); 
//         sc.close();
//     }
// }


//Que.9 Reverse an array

// import java.util.Scanner;

// public class arraybasic{
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int arr[]= new int[n];
//         for (int i=0; i<arr.length;i++){
//             arr[i]= sc.nextInt();
//         }
//         int left=0;
//         int right = arr.length-1;
//         while(left<right){
//             int temp = arr[left];
//             arr[left]=arr[right];
//             arr[right]=temp;
//             left++;
//             right--;
//         }
//         System.out.print("Reverse array is: ");
//         for(int i=0;i<arr.length;i++){
//             System.err.print(arr[i] + " ");
//         }
//         sc.close();
//     }
// }


//10.Copy one array into another

// import java.util.Scanner;

// public class arraybasic{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int originalarray[] = new int[n];
//         int copyarray[] = new int[n];
        
//         for(int i=0;i<originalarray.length;i++){
//             originalarray[i]=sc.nextInt();
//         }
//         for(int i=0;i<copyarray.length;i++){
//             copyarray[i]=originalarray[i];
//         }
//         for(int i=0;i<copyarray.length;i++){
//             System.out.print(copyarray[i]+" ");
//         }
//         sc.close();
//     }
// }

/*17.Check Duplicates using method*/
public static boolean checkDuplicates(int[] arr){
   for(int i=0; i<arr.length;i++){
       for(int j=i+1; j<arr.length;j++){
           if(arr[i]==arr[j]){              
              return true;
           }
       }
   }
   return false;
}

// import java.util.*;

// public class arraybasic {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);

//         int r1 = sc.nextInt(), c1 = sc.nextInt();
//         int r2 = sc.nextInt(), c2 = sc.nextInt();

//         int[][] a = new int[r1][c1];
//         int[][] b = new int[r2][c2];

//         for(int i=0;i<r1;i++)
//             for(int j=0;j<c1;j++)
//                 a[i][j] = sc.nextInt();

//         for(int i=0;i<r2;i++)
//             for(int j=0;j<c2;j++)
//                 b[i][j] = sc.nextInt();

//         int[][] c = new int[r1][c2];

//         for(int i=0;i<r1;i++)
//             for(int j=0;j<c2;j++)
//                 for(int k=0;k<c1;k++)
//                     c[i][j] += a[i][k] * b[k][j];

//         for(int i=0;i<r1;i++) {
//             for(int j=0;j<c2;j++)
//                 System.out.print(c[i][j] + " ");
//             System.out.println();
//         }
//     }
// }


/* 
ARRAY:
1.Sum of all the elements of an Array
2.Maximum element in an Array
3.Copy elements of an Array
4.Matrix Multiplication
5.Rotate a 2-D array by 90 degrees
6.Find max and min element then diffrenece = max-min
7.Copy one array into another
8.Count positive, negative and zero elements
9.Check Duplicates
10.Reverse an array
11.Count even and odd numbers
12.Search a element
13.Find second largest element
14.Find second smallest element
15.Insert an element into a sorted array maintaining order
16.Count number of negative elements in an array
17.Search an element in an array and count its occurrences
18.Count even and odd numbers in an array
19.Move all negative numbers to end of array keeping order (stable partition)
STRING AND STRING BUILDER:
String
⭐ Reverse a String
⭐ Check Palindrome
⭐ Count vowels and consonants
⭐ Count digits, alphabets and special characters
⭐ Count frequency of each character
⭐ Find duplicate characters
⭐ Remove duplicate characters
⭐ Find first non-repeating character
⭐ Check Anagram
⭐ Count words
⭐ Find longest word
⭐ Reverse each word
⭐ Reverse order of words
⭐ Remove spaces
⭐ Count occurrence of a character
⭐ Check String contains only digits
⭐ Check String contains only alphabets
⭐ Compress a string using character counts (run-length encoding)
⭐ Find maximum-frequency character
⭐ Count number of lowercase letters in a string
⭐Convert uppercase string to lowercase without using built-in function
⭐Convert lowercase string to uppercase without using built-in function
⭐Count number of digits in a string
StringBuilder
⭐ Reverse String using StringBuilder
⭐ Palindrome using StringBuilder
⭐ append()
⭐ insert()
⭐ delete()
⭐ deleteCharAt()
⭐ setCharAt()
⭐ reverse()
⭐ length() vs capacity()
⭐ String ↔ StringBuilder conversion

*/
