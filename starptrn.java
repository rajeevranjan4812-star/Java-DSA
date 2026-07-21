/* Solid star pattern */

//public class starptrn {
//    static void main(){
//        int n=4;
//        for(int row=1; row<=n;row++){
//            for(int col=1;col<=n;col++){
//                System.out.print("* ");
//            }
//            System.out.println();
//        }
//    }
//}


/*

 * * * * *
 * * * * *
 * * * * *

 */

//public class starptrn {
//    static void main(){
//        int n=3;
//        for(int row=1;row<=n;row++){
//            for(int col=1;col<=5;col++){
//                System.out.print("* ");
//            }
//            System.out.println();
//        }
//    }
//}


/*
 *
 * *
 * * *
 * * * *
 * * * * *
 */
//public class starptrn {
//    static void main(){
//        int n=5;
//        for(int row=1;row<=n;row++){
//            for(int col=1;col<=row;col++){
//                System.out.print("* ");
//            }
//            System.out.println();
//        }
//    }
//}



/*
 * * * *
 * * *
 * *
 *
 */
//public class starptrn {
//    static void main(){
//        int n=5;
//        for(int row=1;row<=n;row++){
//            for(int col=1;col<=n-row;col++){
//                System.out.print("* ");
//            }
//            System.out.println();
//        }
//    }
//}

/*
Rhombus pattern
 */
//public class starptrn {
//    static void main(){
//        int n=5;
//        for(int row=1;row<=n;row++){
//            for(int col=1;col<=n-row;col++){
//                System.out.print(" ");
//            }
//            for(int col=1;col<=n;col++){
//                System.out.print("* ");
//            }
//            System.out.println();
//        }
//    }
//}


/*Pyramid*/
//public class starptrn {
//    static void main(){
//        int n=5;
//        for(int row=1;row<=n;row++){
//            for(int col=1;col<=n-row;col++){
//                System.out.print(" ");
//            }
//            for(int col=1;col<=2*row-1;col++){
//                System.out.print("*  ");
//            }
//            System.out.println();
//        }
//    }
//}

/*inverted pyramid*/
//public class starptrn {
//    static void main(){
//        int n=4;
//        for(int row=1;row<=n;row++){
//            //for each row ->vari cols->
//            //spaces
//            for(int col=1;col<=row-1;col++){
//                System.out.print(" ");
//            }
//            //stars
//            for(int col=1;col<=2*n-2*row+1;col++){
//                System.out.print("*  ");
//            }
//            //move to next row
//            System.out.println();
//        }
//    }
//}

public class starptrn{
    static void main(){
        int n=4;
        for(int row=1;row<=n;row++){
            for(int col=1;col<=6;col++){
                if(row==1|| row==n){
                    System.out.print("* ");
                }
                else{
                    //middle row
                    if(col==1){
                        System.out.print("* ");
                    } else if (col==6) {
                        System.out.print("* ");

                    }
                    else {
                        //middle col
                        System.out.println(" ");
                    }
                }
            }
            //move to next row
            System.out.println();
        }
    }
}