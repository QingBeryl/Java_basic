package xyz.qingyu.test;

import java.util.Scanner;

public class Test2 {
    static void main(String[] args) {
        /*需求：您和您的约会对象在餐厅里面正在约会。
        键盘录入两个整数，表示你和你约会对象衣服的时髦度。(手动录入0~10之间的整数，不能录其他)
        如果你的时髦程度大于你对象的时髦程度，相亲就成功，输出true。
        否则输出false。*/

        Scanner sc = new Scanner(System.in);

        //录入自己的时髦度
        System.out.println("请输入你衣服的时髦度(0~10)：");
        int me = sc.nextInt();

        //录入对象的时髦度
        System.out.println("请输入你的约会对象的时髦度(0~10)：");
        int n = sc.nextInt();

        //比较
        boolean result = me > n;

        //输出结果
        System.out.println("你们的相亲结果为：");
        System.out.println(result);

    }
}
