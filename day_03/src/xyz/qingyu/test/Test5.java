package xyz.qingyu.test;

public class Test5 {
    static void main(String[] args) {
        /*分别为150cm、210cm、165cm,请用程序实现获取这三个和尚的最高身高。
        需求:一座寺庙里住着三个和尚，已知他们的身高*/

        //定义变量
        int high1 = 150;
        int high2 = 210;
        int high3 = 165;

        //前两个比较
        int max1 = high1 > high2 ? high1 : high2;

        //结果与最后一个比较
        int max = max1 > high3 ? max1 : high3;

        //输出结果
        System.out.println("身高最高的为：");
        System.out.println(max);
    }
}
