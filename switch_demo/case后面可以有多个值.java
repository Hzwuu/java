package switch_demo;
import java.util.Scanner;
public class case后面可以有多个值 {
    static void main(){
        Scanner sc=new Scanner(System.in);
        int number=sc.nextInt();
        switch (number){
            case 1,4,5 -> System.out.println("一");
            case 2,6,9 -> System.out.println("二");
            case 3 -> System.out.println("三");
            default -> System.out.println("没有这个星期");
        }
    }
}
