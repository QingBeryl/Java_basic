package xyz.qingyu.homework;

public class HomeWork9 {
    static void main(String[] args) {
        //需求：定义一个方法copyOfRange(int[] arr,int from, int to)
        //功能：将数组arr中从索引from（包含from）开始，
        // 到索引to结束（不包含to）的元素复制到新数组中，并将新数组返回。

        //定义数组
        int[] arr = {1,2,3,4,5};

        int[] newArr = copyOfRange(arr,1,3);

        for (int i = 0; i < newArr.length; i++) {
            System.out.println(newArr[i]);
        }
    }

    //定义方法
    public static int[] copyOfRange(int[] arr, int from, int to) {
        //定义数组
        int[] newArr = new int[to - from];

        for (int i = from; i < to; i++) {
            newArr[i - from] = arr[i];
        }
        return newArr;
    }
}
