package xyz.qingyu.test;

public class Test7 {
    static void main(String[] args) {
        //定义一个方法判断数组中的某一个数是否存在，将结果返回给调用处

        //定义数组
        int[] arr = {1, 2, 3, 4, 5, 6, 7};

        boolean contains = contains2(arr, 7);
        System.out.println(contains);
    }

    //定义方法
    public static boolean contains(int[] arr, int num) {
        //定义变量存储状态
        boolean result = false;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == num) {
                result = true;
            }
        }
        return result;
    }

    public static boolean contains2(int[] arr, int num){
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == num){
                return true;
            }
        }
        return false;
    }
}
