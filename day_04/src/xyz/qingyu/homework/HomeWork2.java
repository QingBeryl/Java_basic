package xyz.qingyu.homework;

import java.util.Scanner;

public class HomeWork2 {
    static void main(String[] args) {
        /*让用户依次录入三个整数，求出三个数中的最小值，并打印到控制台。*/

        //录入三个整数
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入第一个数：");
        int num1 = sc.nextInt();
        System.out.println("请输入第二个数：");
        int num2 = sc.nextInt();
        System.out.println("请输入第三个数：");
        int num3 = sc.nextInt();

        //判断并输出
        if (num1 < num2 && num1 < num3) {
            System.out.println(num1);
        } else if (num2 < num1 && num2 < num3) {
            System.out.println(num2);
        } else {
            System.out.println(num3);
        }

    }
}
