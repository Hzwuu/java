package day2;

import java.util.Scanner;

public class 彩票 {
    public static void main(String[] args) {
        int num=(int)(Math.random()*10000000);
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入7位数的彩票号码");
        int input=sc.nextInt();
        if(input==num){
            System.out.println("恭喜你中了");
        }else{
            System.out.println("很遗憾，你没有中奖");
        }
    }
}
