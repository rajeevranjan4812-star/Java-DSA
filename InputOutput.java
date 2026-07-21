import java.math.BigInteger;
import java.util.Scanner;

public class InputOutput {
    static void main(){
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the value firstNum:");
        int firstNum=sc.nextInt();
        System.out.println("enter the value SecNum:");
        int SecNum=sc.nextInt();
        int ans= firstNum + SecNum;
        System.out.println("Answer is:"+ans);

        BigInteger bg= sc.nextBigInteger();
        System.out.println("BigInteger: " + bg);

        System.out.println("enter the value of flag");
        boolean flag= sc.nextBoolean();
        System.out.println("enter the value of shortValue");
        short shortVal= sc.nextShort();
        System.out.println("enter the value of floatValue");
        float floatValue= sc.nextFloat();

        System.out.println("flag is:" + flag);
        System.out.println("shortValue is:" + shortVal);
        System.out.println("floatValue is:" + floatValue);
        sc.close();
    }
}
