package xyz.qingyu.test;

public class Test10 {
    static void main(String[] args) {
        /*需求:定义一个数组，存入1,2,3,4,5。按照要求交换索引对应的元素。
        交换前:1,2,4,5
        交换后:5,2,3,4,1*/

        //定义数组
        int[] arr = {1, 2, 3, 4, 5};

        //定义另一个数组
        int[] temparr = new int[5];

        //遍历数组
        for (int i = arr.length - 1; i >= 0; i--) {
            temparr[4 - i] = arr[i];
        }

        //输出结果
        for (int i = 0; i < temparr.length; i++) {
            System.out.print(temparr[i] + " ");
        }

    }
}
