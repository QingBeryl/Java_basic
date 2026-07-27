package xyz.qingyu.test;

public class Test7 {
    static void main(String[] args) {
        //定义一个数组，存储1,2,3,4,5,6,7,8,9,10
        //遍历数组得到每一个元素。
        //要求:
        //1，如果是奇数，则将当前数字扩大两倍2，如果是偶数，则将当前数字变成二分之一

        //定义数组
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        //遍历数组
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 1) {
                arr[i] *= 2;
            } else {
                arr[i] /= 2;
            }
        }

        //输出结果
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }
}
