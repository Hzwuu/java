package day3;

import java.util.Scanner;

public class sum {
    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.println("请输入第一个整数");
        int num1=sc.nextInt();
        System.out.println(num1);
        System.out.println("请输入第二个整数");
        int num2=sc.nextInt();
        System.out.println(num2);
        System.out.println("两个整数的和为："+(num1+num2));
    }
}
