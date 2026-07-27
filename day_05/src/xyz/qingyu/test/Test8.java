package xyz.qingyu.test;

public class Test8 {
    static void main(String[] args) {
        //求最值

//        //定义数组
//        int[] arr = {1, 2, 3, 4, 5};
//
//        //定义变量记录最大值
//        int max = arr[0];
//
//        //遍历数组
//        for (int i = 1; i < arr.length; i++) {
//            if (arr[i] > max) {
//                max = arr[i];
//            }
//        }
//
//        //输出结果
//        System.out.println(max);








        //定义数组
        int[] arr = {1, 2, 3, 4, 5};

        //定义变量记录最大值
        int min = arr[0];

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
