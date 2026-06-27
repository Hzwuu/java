package day3;

import java.util.Scanner;

public class compare_heights {
    static void main(){
        Scanner sc=new Scanner(System.in);
        System.out.println("输入我的身高：");
        double myHeight=sc.nextDouble();
        System.out.println("输入我儿子的身高：");
        double friendHeight=sc.nextDouble();
        boolean result=myHeight>=friendHeight;
        System.out.println(result);

    }
}
