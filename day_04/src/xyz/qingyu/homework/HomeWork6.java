package xyz.qingyu.homework;

import java.util.Scanner;

public class HomeWork6 {
    static void main(String[] args) {
        //键盘录入两个数字number1和number2表示一个范围，求这个范围之内的数字和。

        //键盘录入两个整数
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入第一个数：");
        int num1 = sc.nextInt();
        System.out.println("请输入第二个数：");
        int num2 = sc.nextInt();

        //比较大小
        int max = num1 > num2 ? num1 : num2;
        int min = num1 < num2 ? num1 : num2;

        //定义变量存储求和
        int sum = 0;

        for (int i = min; i <= max; i++) {
//            System.out.println(i);
            sum += i;
        }

        //输出结果
        System.out.println(sum);
    }
}
