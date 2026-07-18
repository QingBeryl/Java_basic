package xyz.qingyu.homework;

public class Homework3 {
    static void main(String[] args) {
        /*某小伙想定一份外卖，商家的优惠方式如下：鱼香肉丝单点24元，油炸花生米单点8元，米饭单点3元。
        订单满30元8折优惠。鱼香肉丝优惠价16元，但是优惠价和折扣不能同时使用。
        那么这个小伙要点这三样东西，最少要花多少钱？*/

        //定义变量
        double money1 = (24 + 8 + 3) * 0.8;
        double money2 = (16 + 8 + 3) ;

        //比较两种方式
        double result = money1 > money2 ? money2:money1;

        //输出结果
        System.out.println("最少花费：" + result + "元");
    }
}
