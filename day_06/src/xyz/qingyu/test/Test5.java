package xyz.qingyu.test;

public class Test5 {
    static void main(String[] args) {
        //需求:设计一个方法用于数组遍历，要求遍历的结果是在一行上的。例如:[11,22,33,44,55]

        //定义数组
        int[] arr = {11, 22, 33, 44, 55};

        printArr(arr);


    }

    //定义方法用来遍历数组
    public static void printArr(int[] arr) {
        System.out.print('[');
        for (int i = 0; i < arr.length; i++) {
            if (i == arr.length-1){
                System.out.print(arr[i]);
            }else {
                System.out.print(arr[i] + ",");
            }
        }
        System.out.print(']');
    }

    public static void printArr(byte[] arr) {
        System.out.print('[');
        for (int i = 0; i < arr.length; i++) {
            if (i == arr.length-1){
                System.out.print(arr[i]);
            }else {
                System.out.print(arr[i] + ",");
            }
        }
        System.out.print(']');
    }

    public static void printArr(short[] arr) {
        System.out.print('[');
        for (int i = 0; i < arr.length; i++) {
            if (i == arr.length-1){
                System.out.print(arr[i]);
            }else {
                System.out.print(arr[i] + ",");
            }
        }
        System.out.print(']');
    }

    public static void printArr(long[] arr) {
        System.out.print('[');
        for (int i = 0; i < arr.length; i++) {
            if (i == arr.length-1){
                System.out.print(arr[i]);
            }else {
                System.out.print(arr[i] + ",");
            }
        }
        System.out.print(']');
    }

    public static void printArr(float[] arr) {
        System.out.print('[');
        for (int i = 0; i < arr.length; i++) {
            if (i == arr.length-1){
                System.out.print(arr[i]);
            }else {
                System.out.print(arr[i] + ",");
            }
        }
        System.out.print(']');
    }

    public static void printArr(double[] arr) {
        System.out.print('[');
        for (int i = 0; i < arr.length; i++) {
            if (i == arr.length-1){
                System.out.print(arr[i]);
            }else {
                System.out.print(arr[i] + ",");
            }
        }
        System.out.print(']');
    }

    public static void printArr(char[] arr) {
        System.out.print('[');
        for (int i = 0; i < arr.length; i++) {
            if (i == arr.length-1){
                System.out.print(arr[i]);
            }else {
                System.out.print(arr[i] + ",");
            }
        }
        System.out.print(']');
    }

    public static void printArr(boolean[] arr) {
        System.out.print('[');
        for (int i = 0; i < arr.length; i++) {
            if (i == arr.length-1){
                System.out.print(arr[i]);
            }else {
                System.out.print(arr[i] + ",");
            }
        }
        System.out.print(']');
    }

    public static void printArr(String[] arr) {
        System.out.print('[');
        for (int i = 0; i < arr.length; i++) {
            if (i == arr.length-1){
                System.out.print(arr[i]);
            }else {
                System.out.print(arr[i] + ",");
            }
        }
        System.out.print(']');
    }


}
