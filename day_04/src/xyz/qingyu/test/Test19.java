package xyz.qingyu.test;

public class Test19 {
    static void main(String[] args) {
        /*需求:给定两个整数，被除数和除数(都是正数，且不超过int的范围)。
        将两数相除，要求不使用乘法、除法和%运算符。
        得到商和余数。*/

        //定义被除数
        int dividend = 100;

        //定义除数
        int divisor = 10;

        //定义变量记录循环次数即商
        int num = 0;

        //while循环
        while (dividend >= divisor) {
            //被除数减除数
            dividend -= divisor;

            //统计变量自增一次
            num++;
        }

        //结果输出
        System.out.println("商为：" + num);
        System.out.println("余数为：" + dividend);

    }
}
