package xyz.qingyu.homework;

import java.util.Scanner;

public class Homework4 {
    static void main(String[] args) {
        /*键盘录入一个三位数，求这个三位数每一位的数字和。*/

        //键盘录入一个三位整数
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个三位整数：");
        int number = sc.nextInt();

        //获取个位数字
        int ge = number % 10;

        //获取时位数字
        int shi = number / 10 % 10;

        //获取百位数字
        int bai = number /100 % 10;

        //计算和
        int result = ge+shi+bai;

        //输出结果
        System.out.println(result);
    }
}
