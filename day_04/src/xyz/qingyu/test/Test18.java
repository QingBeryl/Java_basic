package xyz.qingyu.test;

import java.util.Scanner;

public class Test18 {
    static void main(String[] args) {
        /*需求:给你一个整数x。
        如果x是一个回文整数，打印true，否则，返回false。
        解释:回文数是指正序(从左向右)和倒序(从右向左)读都是一样的整数。
        例如，121是回文，而123不是。*/

        //定义两个变量存储数字和原始值
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("请输入一个整数：");
            int x = sc.nextInt();
            int tep = x;

            //定义一个变量存储倒后结果
            int sum = 0;

            while (x != 0) {
                //获取个位数
                int ge = x % 10;

                //对原有数字进行处理
                x = x / 10;

                //添加倒后结果
                sum = sum * 10 + ge;
            }

            //输出结果
            System.out.println(sum == tep);
        }
    }
}
