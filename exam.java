// import java.util.Scanner;

// public class exam {
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         int r= sc.nextInt();
//         int c= sc.nextInt();
//         int[][] arr= new int[r][c];
//         int sum =0;
//         for(int i =0; i<r;i++){
//             for(int j=0;j<c;j++){
//                 arr[i][j]= sc.nextInt();
//                 sum += arr[i][j];
//             }
//         }
//         System.out.println(sum);
//     }
// }

// import java.util.Scanner;

// public class exam {
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         int n= sc.nextInt();
//         int[][] arr= new int[n][n];
//         int sum =0;
//         for(int i =0; i<n;i++){
//             for(int j=0;j<n;j++){
//                 arr[i][j]= sc.nextInt();
//             }
//             if(i>=j){
//                 sum +=arr[i][j];
//             }
//         }
//         System.out.println(sum);
//     }
// }


// import java.util.Scanner;

// public class exam {
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         String r= sc.nextLine();
//         String s= sc.nextLine();
//         System.out.println(r+s);
//     }
// }


/* Row Wise Sum */
// import java.util.Scanner;

// public class exam {
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         int r= sc.nextInt();
//         int c= sc.nextInt();
//         int[][] arr= new int[r][c];
//         for(int i =0; i<r;i++){
//             int sum =0;
//             for(int j=0;j<c;j++){
//                 arr[i][j]= sc.nextInt();
//                 sum += arr[i][j];
//             }
//             System.out.println(sum);
//         }
//     }
// }


/* colum wise sum */
// import java.util.Scanner;

// public class exam {
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         int r= sc.nextInt();
//         int c= sc.nextInt();
//         int[][] arr= new int[r][c];
//         for(int i =0; i<r;i++){
//             for(int j=0;j<c;j++){
//                 arr[i][j]= sc.nextInt();
//             }
//             for(int j=0;j<c;j++){
//                 int sum=0;
//                 for(int i=0; i<r;i++){
//                     sum += arr[i][j];
//                 }
//             }
//             System.out.println(sum);
//         }
//     }
// }


/* largest element in array */
// import java.util.Scanner;

// public class exam {
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         int r= sc.nextInt();
//         int c= sc.nextInt();
//         int max= Integer.MIN_VALUE;

//         for(int i=0;i<r;i++){
//             for(int j=0;j<c;j++){
//                 int x= sc.nextInt();
//                 if(x>max){
//                     max=x;
//                 }
//             }
//             System.out.println(max);
//         }
//     }
// }

// import java.util.Scanner;

// public class exam {
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         int r= sc.nextInt();
//         int c= sc.nextInt();
//         int min= Integer.MAX_VALUE;

//         for(int i=0;i<r;i++){
//             for(int j=0;j<c;j++){
//                 int x= sc.nextInt();
//                 if(x<min){
//                     min=x;
//                 }
//             }
//             System.out.println(min);
//         }
//     }
// }

import java.util.Scanner;

public class exam {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[][] a = new int[n][n];

        // Input
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        int majorSum = 0;
        int minorSum = 0;

        // Using if conditions
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                // Major diagonal
                if (i == j) {
                    majorSum += a[i][j];
                }

                // Minor diagonal
                if (i + j == n - 1) {
                    minorSum += a[i][j];
                }
            }
        }

        System.out.println("Major Sum = " + majorSum);
        System.out.println("Minor Sum = " + minorSum);

        sc.close();
    }
}