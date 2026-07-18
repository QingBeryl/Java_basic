package xyz.qingyu.homework;

public class Homework2 {
    static void main(String[] args) {
        /*红茶妹妹有21元钱，她攒了几天钱之后自己的钱比原来的两倍还多三块。
        绿茶妹妹有24元钱，她攒了几天钱之后自己的钱正好是原来的两倍。
        那么红茶和绿茶现在的钱一样多，请问对么？*/

        //定义红茶、绿茶变量
        int red = 21;
        int green = 24;

        //计算攒钱后结果
        int red_money = (red * 3) + 3;
        int green_money = green * 2;

        //进行比较
        String result = red_money == green_money ? "一样多":"不一样多";

        //结果输出
        System.out.println(result);
    }
}
