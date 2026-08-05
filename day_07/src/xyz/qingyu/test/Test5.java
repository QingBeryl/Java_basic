package xyz.qingyu.test;

import java.util.Scanner;

public class Test5 {
    static void main(String[] args) {
        //需求：
        //在唱歌比赛中，有6名评委给选手打分，分数范围是[0-100]之间的整数。选手的最后得分为:去掉最
        //高分、最低分后的4个评委的平均分，请完成上述过程并计算出选手的得分。

        //调用方法获取分数数组
        int[] scoresArr = getScores();

        //调用方法获取数组和
        int sum = getSum(scoresArr);

        //调用方法获取数组最大值
        int max = getMax(scoresArr);

        //调用方法获取数组最小值
        int min = getMin(scoresArr);

        //去掉最大值与最小值并求结果
        double result = (sum - max - min) / (double) (scoresArr.length - 2);

        //输出结果
        System.out.println("最终得分为：" + result);
    }

    //定义方法获取分数数组
    public static int[] getScores() {
        //定义数组存储分数
        int[] scoreArr = new int[6];

        //创建键盘录入对象
        Scanner sc = new Scanner(System.in);

        //遍历数组
        for (int i = 0; i < scoreArr.length; ) {
            System.out.println("请输入评委分数：");
            int score = sc.nextInt();
            if (score >= 0 && score <= 100) {
                scoreArr[i] = score;
                i++;
            } else {
                System.out.println("分数无效！");
            }
        }
        //返回分数数组
        return scoreArr;
    }

    //定义变量求数组和
    public static int getSum(int[] arr) {
        //定义变量存储求和
        int sum = 0;

        //遍历数组
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        //返回结果
        return sum;
    }

    //定义方法获取数组最大值
    public static int getMax(int[] arr) {
        //定义变量存储最大值并以0索引1为初始值
        int max = arr[0];

        //遍历数组
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        //返回最大值
        return max;
    }

    //定义方法获取数组最小值
    public static int getMin(int[] arr) {
        //定义变量存储最大值并以0索引1为初始值
        int min = arr[0];

        //遍历数组
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        //返回最大值
        return min;
    }
}
