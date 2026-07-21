//public class Loop {
//    static void main(){
////        for(int i=1;i<=5;i++){
////            System.out.println("value is:" + i);
////        }
////        for(int i=2;i<=20;i=i+2){
////            System.out.println("value is:" + i);
////        }
//        for(int i=1;i<=20;i=i+2){
//            System.out.println("value is:" + i);
//        }
//    }
//}

/* NESTED LOOP */
//public class Loop {
//    static void main(){
//        for(int i=1;i<=10;i++){
//            System.out.println("Table of " + i);
//            for(int j=1;j<=10;j++){
//                System.out.println(i+"x"+j+"=" + (i * j));
//            }
//            System.out.println();
//        }
//    }
//}


//public class Loop {
//    static void main(){
//        for(int i=1; i<=10;i++){
//            if(i==5){
////                break;
//                continue; //for skip the iteration
//            }
//            System.out.println(i);
//        }
//    }
//}

/* While Loop */
//public class Loop{
//    static void main(){
//        int i=1;
//        while(i<=5){
//            System.out.println(i);
//            i++;
//        }
//    }
//}

/* Nested while loop */
public class Loop{
    static void main(){
        int i=1;
        while(i<=2){
            int j=1;
            while(j<=3){
                System.out.println("i="+i+",j="+j);
                j++;
            }
            i++;
        }
    }
}