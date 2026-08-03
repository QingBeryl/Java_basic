package xyz.qingyu.homework;

public class HomeWork8 {
    static void main(String[] args) {
        //需求：定义一个方法copyOf(int[] arr, int newLength)
        //功能：将数组arr中的newLength个元素拷贝到新数组中，并将新数组返回，从索引为0开始

        //定义数组
        int[] arr = {1,2,3,4,5};

        //调用方法
        int[] copied = copyOf(arr, 4);

        //遍历数组
        for (int i = 0; i < copied.length; i++) {
            System.out.println(copied[i]);
        }
    }

    //定义方法
    public static int[] copyOf(int[] arr, int newLength){
        //定义新数组
        int[] newArr = new int[newLength];

        //遍历数组
        for (int i = 0; i < newLength; i++) {
            newArr[i] = arr[i];
        }
        return newArr;
    }
}
