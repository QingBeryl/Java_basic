package xyz.qingyu.test;

public class Test5 {
    static void main(String[] args) {
        //定义一个数组，存储1,2,3,4,5
        //遍历数组得到每一个元素，求数组里面所有的数据和

        //定义数组
        int[] arr = {1,2,3,4,5};

        //定义变量存储求和
        int sum = 0;

        //遍历数组
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }

        //输出结果
        System.out.println(sum);
    }
}
