package xyz.qingyu.homework;

public class HomeWork6 {
    static void main(String[] args) {
        //需求：定义一个方法fill(int[] arr,int value)
        //功能：将数组arr中的所有元素的值改为value

        //定义数组
        int[] arr = {1,2,3,4,5};

        //调用方法
        fill(arr,12);

        //打印数组
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }

    //定义方法
    public static void fill(int[] arr,int value){
        for (int i = 0; i < arr.length; i++) {
            arr[i] = value;
        }
    }
}
