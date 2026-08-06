package xyz.qingyu.test;

import java.util.Random;
import java.util.Scanner;

public class Test8 {
    static void main(String[] args) {

        //获取中奖号码
        int[] winNumber = createWinNumber();

        //调用方法录入号码
        int[] guessNumber = createGuessNumber();

        //调用方法获取结果
        int redCount = checkRedCount(winNumber, guessNumber);
        boolean blueCoumt = checkBlueCount(winNumber, guessNumber);

        //输出获奖号码
        System.out.print("获奖号码为：");
        for (int i = 0; i < winNumber.length; i++) {
            System.out.print(winNumber[i] + " ");
        }

        //判断并输出结果
        switch (redCount) {
            case 0:
                if (blueCoumt){
                    System.out.println("恭喜获得5元奖金！");
                }else {
                    System.out.println("没有中奖！");
                }
                break;
            case 1,2:
                if (blueCoumt){
                    System.out.println("恭喜获得5元奖金！");
                }else {
                    System.out.println("没有中奖！");
                }
                break;
            case 3:
                if (blueCoumt){
                    System.out.println("恭喜获得10元奖金！");
                }else {
                    System.out.println("没有中奖！");
                }
                break;
            case 4:
                if (blueCoumt) {
                    System.out.println("恭喜获得200元奖金！");
                } else {
                    System.out.println("恭喜获得10元奖金！");
                }
                break;
            case 5:
                if (blueCoumt) {
                    System.out.println("恭喜获得3000元奖金！");
                } else {
                    System.out.println("恭喜获得200元奖金！");
                }
                break;
            case 6:
                if (blueCoumt) {
                    System.out.println("恭喜获得1000万元奖金！");
                } else {
                    System.out.println("恭喜获得500万元奖金！");
                }
                break;
            default:
                System.out.println("出错了！");
                break;
        }


    }

    //定义方法生成中奖号码
    public static int[] createWinNumber() {
        //创建随机数对象
        Random r = new Random();

        //创建数组存储号码
        int[] winNumber = new int[7];

        //遍历数组并存储随机数
        for (int i = 0; i < winNumber.length; i++) {
            if (i == winNumber.length - 1) {
                //生成蓝球号码
                winNumber[i] = r.nextInt(1, 17);
            } else {
                //生成红球号码
                int num = r.nextInt(1, 34);

                //判断是否重复
                while (findNumber(winNumber, num)) {
                    //重复则再次生成
                    num = r.nextInt(1, 34);
                }

                //添加进入数组
                winNumber[i] = num;
            }
        }
        //返回结果
        return winNumber;
    }

    //定义方法录入号码
    public static int[] createGuessNumber() {
        //定义数组存储购买的号码
        int[] guessNumber = new int[7];

        //创建键盘录入对象
        Scanner sc = new Scanner(System.in);

        for (int i = 1; i <= 7; i++) {
            //键盘录入号码
            System.out.println("请输入" + i + "号求的号码：");
            int num = sc.nextInt();

            if (i <= 6) {
                while (findNumber(guessNumber, num) || num < 1 || num > 33) {
                    //再次键盘录入号码
                    System.out.println("号码不合规，请重新输入" + i + "号求的号码：");
                    num = sc.nextInt();
                }
            } else {
                while (num < 1 || num > 16) {
                    //再次键盘录入号码
                    System.out.println("号码不合规，请重新输入" + i + "号求的号码：");
                    num = sc.nextInt();
                }
            }
            //将号码加入到数组中
            guessNumber[i - 1] = num;
        }
        return guessNumber;
    }


    //定义方法判断数组中是否存在该数字
    public static boolean findNumber(int[] arr, int num) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == num) {
                return true;
            }
        }
        return false;
    }

    //定义方法判断红球相同的个数
    public static int checkRedCount(int[] arr1, int[] arr2) {
        //定义变量记录相同元素个数
        int count = 0;

        for (int i = 0; i < arr1.length - 1; i++) {
            for (int j = 0; j < arr2.length - 1; j++) {
                if (arr1[i] == arr2[j]) {
                    count++;
                    //如果找到了，跳出内循环
                    break;
                }
            }
        }
        return count;
    }

    //定义方法判断蓝球是否相同
    public static boolean checkBlueCount(int[] arr1, int[] arr2) {
        if (arr1[arr1.length - 1] == arr2[arr2.length - 1]) {
            return true;
        } else {
            return false;
        }
    }
}