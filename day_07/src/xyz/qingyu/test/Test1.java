package xyz.qingyu.test;

import java.util.Scanner;

public class Test1 {
    static void main(String[] args) {
        //需求:
        //机票价格按照淡季旺季、头等舱和经济舱收费、输入机票原价、月份和头等舱或经济舱。
        //按照如下规则计算机票价格:旺季(5-10月)头等舱9折，经济舱8.5折，淡季(11月到来年4月)头等舱7
        //折，经济舱6.5折。

        //创建键盘录入对象
        Scanner sc = new Scanner(System.in);

        //键盘录入原价 月份 舱型
        System.out.println("请输入机票原价：");
        int priceOriginal = sc.nextInt();

        System.out.println("请输入月份：");
        int month = sc.nextInt();

        System.out.println("请输入舱型（头等舱/1  经济舱/2）：");
        int cabinType = sc.nextInt();

        //定义变量存储优惠价
        double priceSpecial = 0;

        if (cabinType == 1) {
            priceSpecial = getPrice(month, priceSpecial, priceOriginal, 0.9, 0.7);
        } else if (cabinType == 2) {
            priceSpecial = getPrice(month, priceSpecial, priceOriginal, 0.85, 0.65);
        } else {
            System.out.println("请输入正确的舱型！");
        }

        //输出结果
        System.out.println("优惠后价格未：" + priceSpecial);
    }

    //定义方法判断优惠后价格
    public static double getPrice(int month, double priceSpecial, int priceOriginal, double x, double x1) {
        switch (month) {
            //旺季
            case 5, 6, 7, 8, 9, 10:
                priceSpecial = priceOriginal * x;
                break;
            //淡季
            case 11, 12, 1, 2, 3, 4:
                priceSpecial = priceOriginal * x1;
                break;
            default:
                System.out.println("请输入正确的月份！");
        }
        return priceSpecial;
    }
}
