package day3;

import java.util.Scanner;

public class hour_minute_second {
    static void main(){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int hour=num/3600;
        //System.out.println(hour);
        //“+”是用于拼接文字和数字的，只有一个变量的时候可以不写
        int minute=num%3600/60;
        //System.out.println(+minute);
        int second=num%3600%60;
        //System.out.println(+second);
        System.out.println(hour+"小时"+minute+"分"+second+"秒");
    }
}
