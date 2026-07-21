/* IF STATEMENT*/

//Taking Input method
//import java.util.Scanner;
//public class Conditional {
//    static void main(){
//        Scanner sc= new Scanner(System.in);
//        System.out.println("enter the value firstNum:");
//        int dailyPractice=sc.nextInt();
//        if(dailyPractice>=10){
//            System.out.println("good consistency");
//        }
//    }
//}

//Without input
//import java.util.Scanner;
//
//public class Conditional {
//    static void main(){
//        int dailyPractice=19;
//        if(dailyPractice>=10){
//            System.out.println("good consistency");
//        }
//    }
//}

/* ELSE STATEMENT */
//public class Conditional {
//    static void main(){
//        int age=19;
//        if(age>18){
//            System.out.println("eligible");
//        }else{
//            System.out.println("not eligible");
//        }
//    }
//}


/* if-else-if Ladder */
//import java.util.Scanner;
//public class Conditional {
//    static void main(){
//            Scanner sc= new Scanner(System.in);
//            System.out.println("enter the Num:");
//            int accuracy= sc.nextInt();
//            if (accuracy >= 90) {
//                System.out.println("Excellent");
//            }
//            else if (accuracy >= 75) {
//                System.out.println("Good");
//            }
//            else if (accuracy >= 60) {
//                System.out.println("Average");
//            }
//            else {
//                System.out.println("Needs Improvement");
//            }
//        sc.close();
//        }
//    }



/* nested if-else */
//public class Conditional {
//    static void main(){
//        boolean hassubscription = true;
//        int solvedprblm=200;
//        if(hassubscription){
//            if(solvedprblm>=200){
//                System.out.println("unlocked advnc sheet");
//            }else{
//                System.out.println("not unlocked");
//            }
//
//        }else{
//            System.out.println("upgrade to premium");
//        }
//    }
//}


//public class Conditional {
//    static void main(){
//        int age=12;
//        char gender ='F';
//        if(gender=='M'){
//            System.out.println("you are male");
//            if(age>18){
//                System.out.println("u r male and age>18");
//            }else{
//                System.out.println("u are male and age <=18");
//            }
//
//        }else{
//            System.out.println("u are not male");
//            if(age>18){
//                System.out.println("u r not male and age>18");
//            }else{
//                System.out.println("u are not male and age <=18");
//            }
//        }
//    }
//}


/* Ternary operator */
//public class Conditional {
//    static void main(){
//        int age=10;
//        int ans=(age>18)?22:12;
//        System.out.println("Ans:" + ans);
//    }
//}


import java.util.Scanner;

/* Switch Case */
public class Conditional{
    static void main(){
        System.out.println("ENTER THE DAY:");
        Scanner sc= new Scanner(System.in);
        int day=sc.nextInt();

        switch(day){
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("tuesday");
                break;
            case 3:
                System.out.println("wednesday");
                break;
            case 4:
                System.out.println("thursday");
                break;
            case 5:
                System.out.println("friday");
                break;
            case 6:
                System.out.println("saturday");
                break;
            case 7:
                System.out.println("sunday");
                break;
            default :
                System.out.println("invalid day");
        }
    }
}

