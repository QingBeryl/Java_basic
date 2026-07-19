package xyz.qingyu.test;

import java.util.Scanner;

public class Test7 {
    static void main(String[] args) {
        /*在实际开发中，多种情况判断时，会用到if的第三种格式:
        需求:
        商场都会有VIP的会员制，根据不同的会员会有不同的折扣。
        假设商品总价为1000。
        键盘录入会员级别，并计算出实际支付的钱。
        会员1级:打9折。
        会员2级:打8折。
        会员3级:打7折。
        非会员:不打折，要打也是打骨折。*/

        //定义变量记录总价
        int price = 1000;

        //键盘录入会员级别
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入会员级别：");
        int ranking = sc.nextInt();

        //判断支付价格
        if (ranking == 1) {
            price *= 0.9;
            System.out.println("支付价格为：" + price);
        } else if (ranking == 2) {
            price *= 0.8;
            System.out.println("支付价格为：" + price);
            System.out.println("支付价格为：" + price);
        } else if (ranking == 3) {
            price *= 0.7;
            System.out.println("支付价格为：" + price);
        } else {
            System.out.println("支付价格为：" + price);
        }
    }
}
