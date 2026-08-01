package xyz.qingyu.homework;

import java.util.Random;

public class HomeWork3 {
    static void main(String[] args) {
        //创建一个长度为6的整数数组。
        // 请编写代码，随机生成六个0（包含）-100（不包含）之间的整数存放到数组中，然后计算出数组中所有元素的和并打印。

        //定义数组
        int[] arr = new int[6];

        //创建随机数对象
        Random r = new Random();

        //遍历数组
        for (int i = 0; i < arr.length; i++) {
            arr[i] = r.nextInt(100);
        }

        //定义变量存储和
        int sum = 0;

        //遍历数组
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }

        //输出结果
        System.out.println(sum);
    }
}
