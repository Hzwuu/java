package switch_demo;
import java.util.Scanner;
public class 模拟计算机 {
    static void main(){
        Scanner sc=new Scanner(System.in);
        System.out.println("请输入整数");
        int a=sc.nextInt(),b=sc.nextInt();
        String operator=sc.next();
        System.out.println("请输入运算符");
        int result=switch(operator){
            case "+"->a+b;
            case "-"->a-b;
            case "*"->a*b;
            case "/"->a/b;
            default->0;
        };
        System.out.println(result);

    }
}
