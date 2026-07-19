package xyz.qingyu.test;

import java.util.Scanner;

public class Test16 {
    static void main(String[] args) {
        /*需求:键盘录入两个数字，表示一个范围。
        统计这个范围中。
        既能被3整除，又能被5整除数字有多少个?*/

        //键盘录入两个整数
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入第一个数表示开始范围：");
        int start = sc.nextInt();
        System.out.println("请输入第二个数表示结束范围：");
        int end = sc.nextInt();

        //定义变量记录总数
        int sum = 0;

        //获取所有数字
        for (int i = start; i <= end; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                sum++;
            }
        }
        //输出结果
        System.out.println(sum);

    }
}
