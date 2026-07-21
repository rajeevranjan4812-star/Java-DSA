public class DataTypes {
    static void main(){
        byte num1=127;
        System.out.println(num1);

        int newNum=num1;  //implicit conversion by itself
        System.out.println(newNum);

        short num2=5000;
        System.out.println(num2);

        int num3=6000;
        System.out.println(num3);

        float num4=3.14f;
        System.out.println(num4);

        double num5=7.87664234;
        System.out.println(num5);

        int numChar=103;
        System.out.println("my firstchar is:" + (char)(numChar)); //explicit conversion of ascii value

        char addChar='a';
        System.out.println("my addchar is:" + (addChar+2));
    }
}
