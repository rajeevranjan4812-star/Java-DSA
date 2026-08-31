



/*Add New Product Codes */

// public class arraylist {
//     public static ArrayList<Integer>updateproduct(ArrayList<Integer>product, int[] newproducts){
//         for(int codes: newproducts){
//             if(!product.contains(codes)){
//                 product.add(codes);
//             }
//         }
//         return product;
//     }
//     public static void main(String[] args) {
//         Scanner sc= new Scanner(System.in);
//         int n = sc.nextInt();
//         ArrayList<Integer>product= new ArrayList<>();
//         for(int i=0;i<n;i++){
//             product.add(sc.nextInt());
//         }
//         int m= sc.nextInt();
//         int[] newproducts= new int[m];
//         for(int i=0;i<m;i++){
//             newproducts[i]= sc.nextInt();
//         }
//         ArrayList<Integer> result= updateproduct(product, newproducts);
//         for(int value:result){
//             System.out.println(value+" ");
//         }
//     }
    
// }


/*Count Ocuurance */
// public class arraylist{
//     public static int countItem(ArrayList<Integer>items, int target){
//         int count=0;
//         for(int value:items){
//             if(value==target){
//                 count++;
//             }
//         }
//         return count == 0 ? -1 : count;
//     }
//     public static void main(String[] args) {
//         Scanner sc= new Scanner(System.in); 
//         int t= sc.nextInt();
//         while(t-->0){
//             int n= sc.nextInt();
//             ArrayList<Integer>items=new ArrayList<>();
//             for(int i=0; i<n;i++){
//                 items.add(sc.nextInt());
//             }
//             int target=sc.nextInt();
//             System.out.println(countItem(items,target));
//         }
//     }
// }



/* Select High-Priority Tasks */
// public class arraylist{
//     public static ArrayList<Integer>findhightpriority(ArrayList<Integer>priorities){
//         ArrayList<Integer> result= new ArrayList<>();
//         for(int priority: priorities){
//             if(priority>=7){
//                 result.add(priority);
//             }
//         }
//         return result;
//     }
//     public static void main(String[] args) {
//     Scanner sc = new Scanner(System.in);
//     int n = sc.nextInt();
//     ArrayList<Integer> priorities = new ArrayList<>();
//     for (int i = 0; i < n; i++) {
//         priorities.add(sc.nextInt());
//     }
//     ArrayList<Integer> result =findhightpriority(priorities);
//     for (int value : result) {
//         System.out.print(value + " ");
//         }
//     sc.close();
//     }
// }

/*Remove Cancelled IDs  */
//     public static ArrayList<Integer>removeCancelled(ArrayList<Integer>participants, int[]cancelled){
//         for(int id: cancelled){
//             participants.remove(Integer.valueOf(id));
//         }
//         return participants;
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int n= sc.nextInt();
//         ArrayList<Integer> participants= new ArrayList<>();
//         for(int i=0;i<n;i++){
//             participants.add(sc.nextInt());
//         }
//         int c= sc.nextInt();
//         int[]cancelled=new int[c];
//         for(int i=0;i<c;i++){
//             cancelled[i]=sc.nextInt();
//         }
//          ArrayList<Integer> result= removeCancelled(participants, cancelled);
//         for(int id:result){
//             System.out.println(id+" ");
//         }
//     }
// }



/* Maintain an Updated Queue
    some students withdraw;
    new students request admission.   */
// public class arraylist{
//     public static ArrayList<Integer>updateStudent(ArrayList<Integer>student, int[]withdraw,int[]newStudent){
//       for(int id:withdraw){
//         student.remove(Integer.valueOf(id));
//       }
//       for(int id:newStudent){
//         if(!student.contains(id)){
//             student.add(id);
//         }
//       }
//       return student;
//     }
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         int n= sc.nextInt();
//         ArrayList<Integer> student= new ArrayList<>();
//         for(int i=0;i<n;i++){
//             student.add(sc.nextInt());
//         }
//         int w= sc.nextInt();
//         int[]withdraw=new int[w];
//         for(int i=0;i<w;i++){
//             withdraw[i]=sc.nextInt();
//         }

//         int m=sc.nextInt();
//         int[]newStudent=new int[m];
//         for(int i=0;i<m;i++){
//             newStudent[i]=sc.nextInt();
//         }
//         ArrayList<Integer> result= updateStudent(student, withdraw, newStudent);
//         for(int id:result){
//             System.out.println(id + " ");
//         }
//     }
// }


/* Detect Increasing Temperatures */
// public class arraylist{
//     public static LinkedList<Integer>findIncrease(LinkedList<Integer> temperature){
//         LinkedList<Integer>result= new LinkedList<>();
//         for(int i=1;i<temperature.size();i++){
//             if(temperature.get(i)>temperature.get(i-1)){
//                 result.add(temperature.get(i));
//             }
//         }
//         return result;
//     }
//     public static void main(String[] args) {
//         Scanner sc= new Scanner(System.in);
//         int n= sc.nextInt();
//         LinkedList<Integer> temperature= new LinkedList<>();
//         for (int i = 0; i < n; i++) {
//             temperature.add(sc.nextInt());
//         }
//         LinkedList<Integer> result= findIncrease(temperature);
//         for(int val:result){
//             System.out.println(val +" ");
//         }
//     }
// }

/* Find Increasing Score */
// public class arraylist{
//     public static LinkedList<Integer> findImprovedScore(LinkedList<Integer> scores){
//         LinkedList<Integer> result= new LinkedList<>();
//         for(int i=0;i<scores.size();i++){
//             int current= scores.get(i);
//             int previous= scores.get(i-1);
//             if(current>previous){
//                 result.add(current);
//             }
//         }
//         return result;
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         LinkedList<Integer> scores = new LinkedList<>();
//         for (int i = 0; i < n; i++) {
//             scores.add(sc.nextInt());
//         }
//         LinkedList<Integer> result = findImprovedScore(scores);
//         for (int score : result) {
//             System.out.print(score + " ");
//         }
//     }
// }

/*  Find Repeated Visit IDs */
// public class arraylist{
//     public static LinkedList<Integer> 
// }


/* HashSet (Remove Duplicate Employee IDs) */
// import java.util.HashSet;
// import java.util.Scanner;
// public class arraylist{
//     public static void main(String[] args) {
//         Scanner sc= new Scanner(System.in);
//         int n= sc.nextInt();
//         HashSet<Integer> employees= new HashSet<>();   
//         for(int i=0;i<n;i++){
//             employees.add(sc.nextInt());
//         }
//         for(int id:employees){
//             System.out.println(id + " ");
//         }
//     }
// }

/*  Find Common Product Codes */
// import java.util.HashSet;
// import java.util.Scanner;
// public class arraylist{
//     public static void main(String[] args) {
//         Scanner sc= new Scanner(System.in);
//         int n= sc.nextInt();
//         HashSet<Integer> warehouseA= new HashSet<>();
//         for(int i=0;i<n;i++){
//             warehouseA.add(sc.nextInt());
//         }
//         int m= sc.nextInt();
//         HashSet<Integer> common= new HashSet<>();
//         for(int i=0;i<m;i++){
//             int id= sc.nextInt();
//             if(warehouseA.contains(id)){
//                 common.add(id);
//             }
//         }
//         for(int id:common){
//             System.out.println(id +" ");
//         }
//     }
// }
/*  Find the Second Distinct Lowest Value */
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Scanner;
public class arraylist{
    public static int secondMin(int[]arr){
        HashSet<Integer> unique= new HashSet<>();
        for(int value: arr){
            unique.add(value);
        }
        if(unique.size()<2){
            return 0;
        }
        ArrayList<Integer> values= new ArrayList<>(unique);
        Collections.sort(values);
        return values.get(1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int t= sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            int arr[]=new int [n];
            for(int i=0;i<n;i++){
                arr[i]=sc.nextInt();
            }
            System.out.println(secondMin(arr));
        }
    }
}
