package xyz.qingyu.test;

import java.util.Scanner;

public class Test3 {
    static void main(String[] args) {
        /*需求:键盘录入一个整数，表示身上的钱。
        如果大于等于100块，就是网红餐厅。
        否则，就吃经济实惠的沙县小吃。*/

        //键盘录入一个整数，表示身上的钱
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入身上的钱：");
        int money = sc.nextInt();

        //对钱进行判断
        if (money >= 100) {
            System.out.println("吃网红餐厅");
        } else {
            System.out.println("吃沙县小吃");
        }
    }
}
