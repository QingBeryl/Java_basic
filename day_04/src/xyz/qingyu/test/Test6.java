package xyz.qingyu.test;

import java.util.Scanner;

public class Test6 {
    static void main(String[] args) {
        /*根据不同的分数送不同的礼物。
        如果是95~100分，送自行车一辆
        如果是90~94分，游乐场玩一天
        如果是80~89分，送变形金刚一个。
        如果是80分，揍一顿。*/

        //键盘录入分数
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入考试分数：");
        int grades = sc.nextInt();

        //判断奖励
        if (grades >= 0 && grades <= 100) {
            if (grades >= 95) {
                System.out.println("送自行车一辆");
            } else if (grades >= 90) {
                System.out.println("游乐场玩一天");
            } else if (grades >= 80) {
                System.out.println("送变形金刚一个");
            } else {
                System.out.println("揍一顿");
            }
        } else {
            System.out.println("成绩无效！！！");
        }
    }
}
