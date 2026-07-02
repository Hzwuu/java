package if_demo;

import java.util.Scanner;

public class if_demo1 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        double temp = sc.nextDouble();
        if (temp >= 38) {
            System.out.println("警告");
        }
    }
}
