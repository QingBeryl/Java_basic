package xyz.qingyu.homework;

import java.util.Scanner;

public class HomeWork7 {
    static void main(String[] args) {
        //需求：键盘录入两个数字，表示一个范围。
        //
        //           统计这个范围中。
        //
        //	    既能被3整除，又能被5整除数字有多少个？

        //键盘录入两个整数
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入第一个数：");
        int num1 = sc.nextInt();
        System.out.println("请输入第二个数：");
        int num2 = sc.nextInt();

        //比较大小
        int max = num1 > num2 ? num1 : num2;
        int min = num1 < num2 ? num1 : num2;

        //定义变量存储个数
        int sum = 0;

        for (int i = min; i <= max; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                sum++;
            }
        }

        //输出结果
        System.out.println(sum);
    }
}
