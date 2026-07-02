package switch_demo;

import java.util.Scanner;

//格式化代码 ctrl+alt+L
public class 箭头标签 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int number=sc.nextInt();
//        switch (number) {
//            case 1 -> {
//                System.out.println("一");
//            }
//            case 2 -> {
//                System.out.println("二");
//            }
//            case 3 -> {
//                System.out.println("三");
//            }
//            default -> {
//                System.out.println("没有这个星期");
//            }
//        }
        //如果单行的话，可以省略{}
        switch (number){
            case 1 -> System.out.println("一");
            case 2 -> System.out.println("二");
            case 3 -> System.out.println("三");
            default -> System.out.println("没有这个星期");
        }
    }
}
