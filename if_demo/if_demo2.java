package if_demo;

import java.util.Scanner;

public class if_demo2 {
    static void main() {
        int le = 200;
        System.out.println("请输入当前人物受到的伤害");
        Scanner sc = new Scanner(System.in);
        int att = sc.nextInt();
        if (le - att >= 0) {
            le = le - att;
        } else {
            le = 1;
        }
        System.out.println("当前人物血量为：" + le);
        System.out.println("请输入技能回复血量：");
        int add = sc.nextInt();
        if (le + add <= 200) {
            le = le + add;
        } else {
            le = 200;
        }
        System.out.println("当前人物的血量是：" + le);
    }
}
