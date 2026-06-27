package day3;

public class type_casting {
    static void main(){
//        byte b=100;
//        short s=200;
//        double d=20.3;
//        double result1=b+s+d;
//        System.out.println(result1);
        short s1=100;
        short s2=200;
        int result3=s1+s2;
        byte result2=(byte) (s1+s2);//二进制转换完之后取后面一个字节漏数
        System.out.println(result2+" "+result3);

    }
}
