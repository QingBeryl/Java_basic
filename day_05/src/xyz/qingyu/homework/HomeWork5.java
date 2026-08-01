package xyz.qingyu.homework;

public class HomeWork5 {
    static void main(String[] args) {
        //定义一个数组来存储10个学生的成绩，例如：{72, 89, 65, 87, 91, 82, 71, 93, 76, 68}。计算并输出学生的平均成绩。

        //定义数组
        int[] arr = {72, 89, 65, 87, 91, 82, 71, 93, 76, 68};

        //定义变量存储和
        int sum = 0;

        //遍历数组
        for (int i = 0; i < arr.length; i++) {
            sum+=arr[i];
        }

        //计算平均数
        double avg = sum/arr.length;

        //输出结果
        System.out.println(avg);
    }
}
