package xyz.qingyuweb.test;

import java.util.Scanner;

public class Test1 {
    public static void main(String[] args) {

        //需求键盘录入一个三位数，分别获取其个位、十位、百位数字
        Scanner sc = new Scanner(System.in);

        //输入一个三位数
        System.out.println("请输入一个三位整数数：");
        int num = sc.nextInt();

        //计算个位数
        int ge = num % 10;

        //计算十位数
        int shi = num / 10 % 10;

        //计算百位数
        int bai = num / 100 % 10;

        //输出结果
        System.out.println("个位数字为：" + ge);
        System.out.println("十位数字为：" + shi);
        System.out.println("百位数字为：" + bai);
    }
}
