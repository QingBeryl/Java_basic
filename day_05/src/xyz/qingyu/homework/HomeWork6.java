package xyz.qingyu.homework;

import java.util.Scanner;

public class HomeWork6 {
    static void main(String[] args) {
        //有一个数组，其中有十个元素从小到大依次排列 {12,14,23,45,66,68,70,77,90,91}。再通过键盘录入一个整数数字。
        // 要求：把数字放入数组序列中，生成一个新的数组，并且数组的元素依旧是从小到大排列的。执行效果如下：

        //创建键盘录入对象
        Scanner sc = new Scanner(System.in);

        //键盘录入一个整数
        System.out.println("请输入一个整数：");
        int num = sc.nextInt();

        //定义数组
        int[] arr = {12, 14, 23, 45, 66, 68, 70, 77, 90, 91};

        //定义新数组
        int[] arr2 = new int[arr.length + 1];

        //遍历数组
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > num) {
                arr2[i] = num;
                num = arr[i];
            } else {
                arr2[i] = arr[i];
            }
        }

        //将最后一个元素添加到arr2中
        arr2[arr2.length - 1] = num;

        //输出结果
        for (int i = 0; i < arr2.length; i++) {
            System.out.print(arr2[i] + " ");
        }
    }
}
