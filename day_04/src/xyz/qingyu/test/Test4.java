package xyz.qingyu.test;

import java.util.Scanner;

public class Test4 {
    static void main(String[] args) {
        /*需求:
        假设，用户在超市实际购买，商品总价为:600元。
        键盘录入一个整数表示用户实际支付的钱。
        如果付款大于等于600，表示付款成功。否则付款失败。*/

        //键盘录入付款金额
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入付款金额：");
        int money = sc.nextInt();

        //对付款金额进行判断
        if (money >= 600) {
            System.out.println("付款成功");
        } else {
            System.out.println("付款失败");
        }
    }
}
