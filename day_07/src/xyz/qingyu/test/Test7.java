package xyz.qingyu.test;

import java.util.Scanner;

public class Test7 {
    static void main(String[] args) {

        //创建键盘录入对象
        Scanner sc = new Scanner(System.in);

        //键盘录入一个整数
        System.out.println("请输入一个正整数：");
        int num = sc.nextInt();

        //调用方法进行解密密
        int result = arrToNum(decrypt1(decrypt2(decrypt3(numToArr(num)))));

        //输出结果
        System.out.println("解密密结果为：" + result);
    }

    //定义函数将数字每一位添加到数组中
    public static int[] numToArr(int num) {
        //定义变量记录位数
        int digit = 0;

        //定义变量原来获取每位数字
        int num2 = num;

        //循环获取数字位数
        while (num != 0) {
            num /= 10;
            digit++;
        }

        //定义数组存储每位数字
        int[] numArr = new int[digit];

        //定义数组索引
        int i = 1;

        //循环获取数字的每一位
        while (num2 != 0) {
            numArr[numArr.length - i] = num2 % 10;
            num2 /= 10;
            i++;
        }
        //返回结果
        return numArr;
    }

    //定义函数进行第三道解密
    public static int[] decrypt3(int[] arr) {
        //遍历数组并反转
        for (int i = 0, j = arr.length - 1; i < j; ) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
        //返回数组
        return arr;
    }

    //定义函数进行第二道解密
    public static int[] decrypt2(int[] arr) {
        //遍历数组并每位反模10
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 5) {
                arr[i] = arr[i] + 10;
            }
        }
        //返回数组
        return arr;
    }

    //定义函数进行第一道解密
    public static int[] decrypt1(int[] arr) {
        //遍历数组并每位加5
        for (int i = 0; i < arr.length; i++) {
            arr[i] -= 5;
        }
        //返回数组
        return arr;
    }


    //定义函数将数组转换为数字
    public static int arrToNum(int[] arr) {
        //定义变量存储结果
        int result = 0;

        //遍历数组
        for (int i = 0; i < arr.length; i++) {
            result = result * 10 + arr[i];
        }
        //返回结果
        return result;
    }
}





















