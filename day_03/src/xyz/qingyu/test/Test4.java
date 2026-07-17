package xyz.qingyu.test;

import java.util.Scanner;

public class Test4 {
    static void main(String[] args) {
        /*需求:动物园里有两只老虎，体重分别为通过键盘录入获得，
        请用程序实现判断两只老虎的体重是否相同。*/
        //导入包
        Scanner sc = new Scanner(System.in);

        //键盘录入第一只老虎体重
        System.out.println("请输入第一只老虎体重：");
        int tigerwight1 = sc.nextInt();

        //键盘录入第二只老虎体重
        System.out.println("请输入第二只老虎体重");
        int tigherwight2 = sc.nextInt();

        //进行比较
        String restult = tigerwight1 == tigherwight2 ? "两只老虎体重相同" : "两只老虎体重不同";

        //输出结果
        System.out.println(restult);
    }
}
