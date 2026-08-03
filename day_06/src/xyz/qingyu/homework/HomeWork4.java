package xyz.qingyu.homework;

import java.util.Scanner;

public class HomeWork4 {
    static void main(String[] args) {
        //键盘录入一个正整数,定义一个方法，
        // 该方法的功能是计算该数字是几位数字,并将位数返回，在main方法中打印该数字是几位数。

        //创建键盘录入对象
        Scanner sc = new Scanner(System.in);

        //键盘录入一个整数
        System.out.println("请输入一个整数：");
        int num = sc.nextInt();

        //输出结果
        System.out.println(getNumberDigits(num));
    }

    //定义方法
    public static int getNumberDigits(int num) {
        //定义变量记录位数
        int count = 0;

        //while循环除10，直到为零
        while (num != 0) {
            //num除10并再赋值给num
            num /= 10;

            //位数自增
            count++;
        }
        //返回数字位数
        return count;
    }
}
