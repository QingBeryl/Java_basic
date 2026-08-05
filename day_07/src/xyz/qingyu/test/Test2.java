package xyz.qingyu.test;

public class Test2 {
    static void main(String[] args) {
        //判断101-200之间有多少个素数，并输出所有素数。

        //定义变量存储质数个数
        int count = 0;

        //循环判断
        for (int i = 101; i <= 200; i++) {
            if (getNumberPrime(i)) {
                System.out.println(i + "是质数");
                count++;
            }
        }

        //输出结果
        System.out.println("质数有：" + count + "个");

    }

    //定义方法求一个数是否未质数
    public static boolean getNumberPrime(int num) {
        for (int i = 2; i < num; i++) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }
}
