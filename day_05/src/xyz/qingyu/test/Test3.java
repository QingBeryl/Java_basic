package xyz.qingyu.test;

import java.util.Scanner;

public class Test3 {
    static void main(String[] args) {
        //需求:键盘录入一个正整数x，判断该整数是否为一个质数。

        //键盘录入一个整数
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个整数：");
        int x = sc.nextInt();

        //定义一个变量定义状态
        boolean flag = true;

        for (int i = 2; i < x; i++) {
            if (x % i == 0) {
                flag = false;
                System.out.println(i);
            }
        }
        if (flag) {
            System.out.println("是质数");
        }else {
            System.out.println("不是质数");
        }
    }
}
