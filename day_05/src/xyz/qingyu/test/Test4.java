package xyz.qingyu.test;

import java.util.Random;
import java.util.Scanner;

public class Test4 {
    static void main(String[] args) {

        //创建对象
        Random r = new Random();
        Scanner sc = new Scanner(System.in);

        //生成随机数
        int num = r.nextInt(1,101);

        //定义变量存储猜的数
        int guess = 0;

        //添加计数变量
        int count = 0;

        //开始提示
        System.out.println("猜数游戏开始！");

        //循环
        while (true){
            //计数加一
            count++;

            //键盘录入猜的数
            guess = sc.nextInt();

            //进行判断
            if (count==5){
                System.out.println("五次了，告诉你答案吧："+num);
                break;
            }else {
                if(guess == num){
                    System.out.println("猜对了！");
                    break;
                } else if (guess>num) {
                    System.out.println("猜大了！再试一次吧：");
                }else {
                    System.out.println("猜小了！再试一次吧：");
                }
            }
        }
    }
}
