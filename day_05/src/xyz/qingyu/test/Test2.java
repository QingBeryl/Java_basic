package xyz.qingyu.test;

import java.util.Scanner;

public class Test2 {
    static void main(String[] args) {
        //需求:键盘录入一个大于等于2的整数x，计算并返回x的平方根。
        //结果只保留整数部分，小数部分将被舍去。


        //键盘录入一个大于2的整数
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个大于等于2的整数：");
        int x = sc.nextInt();

        //循环
        int i = 1;
        while (true) {
            i++;
            if (i * i > x) {
                System.out.println(x + "的平方根为：" + (i - 1));
                break;
            }
        }
    }
}
