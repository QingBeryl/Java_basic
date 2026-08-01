package xyz.qingyu.test;

import java.util.Random;

public class Test11 {
    static void main(String[] args) {
        //需求:定义一个数组，存入1~5。要求打乱数组中所有数据的顺序。

        //定义数组
        int[] arr = {1, 2, 3, 4, 5};

        //创建随机数对象
        Random r = new Random();

        //遍历数组
        for (int i = 0; i < arr.length; i++) {
            //获取随机数组索引
            int randomindex = r.nextInt(arr.length);

            //将随机索引与i交换
            int temp = arr[i];
            arr[i] = arr[randomindex];
            arr[randomindex] = temp;
        }

        //输出结果
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }

    }
}