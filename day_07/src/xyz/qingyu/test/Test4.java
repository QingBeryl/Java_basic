package xyz.qingyu.test;

public class Test4 {
    static void main(String[] args) {
        //需求:
        //把一个数组中的元素复制到另一个新数组中去。

        //定义数组
        int[] arr = {1,2,3,4,5,6};

        //定义一个新的数组
        int[] newArr = new int[arr.length];

        //遍历数组
        for (int i = 0; i < arr.length; i++) {
            newArr[i] = arr[i];
        }

        //输出结果
        for (int i = 0; i < newArr.length; i++) {
            System.out.println(newArr[i]);
        }
    }
}
