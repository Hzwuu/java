package day3;

import java.util.Scanner;

public class BMI2 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        double height=sc.nextDouble();
        double weight=sc.nextDouble();
        System.out.println("BMI值为："+(weight/height/height));
    }
}
