package array;
import java.util.Scanner;
public class array3 {
    static void main(){
        int[] arr=new int[5];
        Scanner sc=new Scanner(System.in);
        for(int i=0;i<arr.length;i++){
            System.out.println("请输入一个整数：");
            int num=sc.nextInt();
            arr[i]=num;
        }
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
    }
}
//数组的动态初始化

