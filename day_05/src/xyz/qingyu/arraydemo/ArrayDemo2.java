package xyz.qingyu.arraydemo;

public class ArrayDemo2 {
    static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int number = arr[0];
        arr[1] = 100;
        System.out.println(number);
        System.out.println(arr[1]);
    }
}
