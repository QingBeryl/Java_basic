package xyz.qingyu.test;

import java.util.Random;

public class Test9 {
    static void main(String[] args) {
        /*需求:生成10个1~100之间的随机数存入数组。
        1)求出所有数据的和
        2)求所有数据的平均数
        3)统计有多少个数据比平均值小*/

        //定义数组
        int[] arr = new int[10];

        //创建random对象
        Random r = new Random();

        //存入十个随机数
        for (int i = 0; i < arr.length; i++) {
            arr[i] = r.nextInt(1, 101);
        }

        //定义变量存储求和
        int sum = 0;

        //定义变量存储平均数
//        double avg = sum / arr.length;

        //定义变量存储比平均值小的个数
        int num = 0;

        //遍历数组求和
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }

        //遍历数组求个数
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < (sum / arr.length)) {
                num++;
            }
        }

        //输出结果
        System.out.println("和为：" + sum);
        System.out.println("平均值为：" + sum / arr.length);
        System.out.println("比平均值小的数据个数为：" + num);

    }
}
