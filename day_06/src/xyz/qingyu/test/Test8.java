package xyz.qingyu.test;

public class Test8 {
    static void main(String[] args) {
        //定义一个方法copyOfRange(int[]arr,int from, int to)
        // 将数组arr中从索引from(包含from)开始到索引to结束(不包含to)的元素复制到新数组中
        //将新数组返回。

        //定义数组
        int[] arr = {1, 2, 3, 4, 5, 6, 7};

        int[] ints = copyOfRange(arr, 1, 4);

        for (int i = 0; i < ints.length; i++) {
            System.out.print(ints[i] + " ");
        }

    }

    public static int[] copyOfRange(int[] arr, int from, int to) {
        //定义新数组存储复制后的数组
        int[] arr2 = new int[to - from];

        for (int i = from; i < to; i++) {
            arr2[i - from] = arr[i];
        }
        return arr2;
    }
}
