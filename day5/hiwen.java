package day5;

import java.util.Scanner;

public class hiwen {
    static void main(){
        Scanner sc=new Scanner(System.in);
        System.out.println("请输入一个四位整数");
        int number=sc.nextInt();
        int ge=number%10;
        int shi=number/10%10;
        int bai=number/100%10;
        int qian=number/1000;
        System.out.println(ge+" "+shi+" "+bai+" "+qian);
boolean result=ge==qian&&bai==shi;
System.out.println(result);
    }
}
