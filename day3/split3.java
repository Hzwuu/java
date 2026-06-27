package day3;

import java.util.Scanner;

public class split3 {
    static void main(){
        Scanner sc =new Scanner(System.in);
        int  num = sc.nextInt();
        System.out.println("个位是"+num%10);
        System.out.println("百位是"+num/100);
        System.out.println("十位是"+num%100/10);
//字符串拼接
    }
}
