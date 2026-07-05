package array;

import java.util.Scanner;

public class array4 {
    /*数组常见问题
         索引越界
    */
    static void main() {
        //int[] arr = {10, 20, 30, 40, 50};
        //System.out.println(arr[10]);【访问越界】
        int[] arr = {33, 5, 22, 44, 55, 33};
        Scanner sc=new Scanner(System.in);
        System.out.println("请输入一个整数");
        int number=sc.nextInt();
        boolean flag=false;//法一
        for(int i=0;i<arr.length;i++){
            if (number==arr[i]) {
                System.out.println(i);
                flag=true;
                break;//找到后直接退出循环
            }
        }
        if(!flag)System.out.println("该数据不存在");
    }
}
/*法二：定义count=0;当找到是count++,若count=0,则该数不存在;*/