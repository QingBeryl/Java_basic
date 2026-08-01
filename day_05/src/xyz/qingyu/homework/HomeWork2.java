package xyz.qingyu.homework;

public class HomeWork2 {
    static void main(String[] args) {
        //现有一个小数数组{12.9, 53.54, 75.0, 99.1, 3.14}。请编写代码，找出数组中的最小值并打印。

        //定义数组
        double[] arr = {12.9, 53.54, 75.0, 99.1, 3.14};

        //定义变量存储最小值
        double min = arr[0];

        //遍历数组
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }

        //输出结果
        System.out.println(min);

    }
}
