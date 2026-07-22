package xyz.qingyu.homework;

import java.util.Scanner;

public class HomeWork4 {
    static void main(String[] args) {
        /*某商场购物可以打折，具体规则如下：

            普通顾客购不满100元不打折，满100元打9折；

            会员购物不满200元打8折，满200元打7.5折；

            不同打折规则不累加计算。

        请根据此优惠计划进行购物结算，键盘录入顾客的类别（0表示普通顾客，1表示会员）
        和购物的折前金额（整数即可），输出应付金额（小数类型）。*/

        Scanner sc = new Scanner(System.in);

        //键盘录入顾客类别
        System.out.println("请输入顾客类别");
        int ranking = sc.nextInt();

        //键盘录入折前金额
        System.out.println("请输入折前金额");
        int money = sc.nextInt();

        //定义变量存储折后金额
        double result = 0;

        if (ranking == 0) {
            if (money > 0 && money < 100) {
                result = money;
            } else if (money > 100) {
                result = money * 0.9;
            } else {
                System.out.println("非法金额");
            }
        } else if (ranking == 1) {
            if (money > 0 && money < 200) {
                result = money * 0.8;
            } else if (money > 200) {
                result = money * 0.75;
            } else {
                System.out.println("非法金额");
            }
        } else {
            System.out.println("非法类别");
        }

        //输出结果
        System.out.println("应付金额为：" + result);
    }
}
