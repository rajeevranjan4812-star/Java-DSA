//public class Method {
//    //declaration or definition
//    static void print2katable(){
//        for(int i=1;i<=10;i++){
//            int ans=2*i;
//            System.out.println(ans);
//        }
//
//    }
//    static void main(){
//        System.out.println("HIII");
//        print2katable();
//        System.out.println("GOOD BYE");
//    }
//}

/* Void type */
//public class Method {
//    static void printsum(int a, int b){
//        System.out.println("sum:" +(a+b));
//    }
//    static void main(){
//            printsum(12,12);
//    }
//}


/* Non Void Return type */
//public class Method {
//    static int printmultiplication(int a, int b) {
//        int ans = a * b;
//        return ans;
//    }
//
//    public static void main() {
//        int result = printmultiplication(23, 56);
//        System.out.println(result);
//    }
//}


public class Method {
    static int add(int a, int b) {
        int ans = a + b;
        return ans;
    }
    static int add(int a, int b, int c){
        int ziddi=a+b+c;
        return ziddi;
    }

    static void main() {
        int ans1=add(2,3);
        int ans2=add(6,7,8);
        System.out.println(ans1);
        System.out.println(ans2);
    }
}

