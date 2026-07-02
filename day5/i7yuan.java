package day5;

import java.util.Scanner;

public class i7yuan {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int ge = num % 10;
        int shi = num / 10;
        System.out.println(ge == 7 || shi == 7 || num % 7 == 0);

    }
}
