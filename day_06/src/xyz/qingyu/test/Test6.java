package xyz.qingyu.test;

public class Test6 {
    static void main(String[] args) {
        //定义数组
        int[] arr = {1, 2, 3, 4, 5};

        System.out.println(getMax(arr));
        getMax(arr);


    }

    public static int getMax(int[] arr){
        //定义变量存储最大值
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max){
                max = arr[i];
            }
        }
        return max;
    }
}
