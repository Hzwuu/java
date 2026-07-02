package switch_demo;

import java.util.Scanner;

public class switch可以有关键字 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        String name = switch (number) {
            case 1, 4, 5 -> {
                yield "一";
            }
            case 2, 6, 9 -> {
                yield "二";
            }
            case 3 -> {
                yield "三";
            }
            default -> {
                yield "没有这个星期";
            }
        };
        System.out.println(name);
    }
}
