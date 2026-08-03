package xyz.qingyu.homework;

public class HomeWork7 {
    static void main(String[] args) {
        //需求：定义一个方法fill(int[] arr,int fromIndex,int toIndex,int value)
        //功能：将数组arr中的元素从索引fromIndex开始到toIndex（不包含toIndex）对应的值改为value

        //定义数组
        int[] arr = {1,2,3,4,5};

        //调用方法
        fill(arr,2,5,6);

        //打印
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }

    //定义方法
    public static void fill(int[] arr,int fromIndex,int toIndex,int value){
        for (int i = fromIndex; i < toIndex; i++) {
            arr[i] = value;
        }
    }
}
