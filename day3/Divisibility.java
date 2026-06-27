package day3;

import java.util.Scanner;

public class Divisibility {
    static void main(){
        Scanner sc=new Scanner(System.in);
        System.out.println("请输入一个三位数" );
        int num=sc.nextInt();
        int num1=num%10;
        int num2=num%100/10;
        int num3=num/100;
        int sum=num1+num2+num3;
        boolean result=sum%3==0;
        System.out.println(result);
    }
}
