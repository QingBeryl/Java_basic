package xyz.qingyu.test;

public class Test17 {
    static void main(String[] args) {
        /*需求:世界最高山峰是珠穆朗玛峰(8844.43米=8844430毫米)，假如我
        有一张足够大的纸，它的厚度是0.1毫米。
        请问，我折叠多少次，可以折成珠穆朗玛峰的高度?*/

        //初始化
        double i = 0.1;

        //定义变量存储次数
        int sum = 0;

        while (i < 8844430) {
            sum++;
            i *= 2;
            System.out.println(i);
        }

        //输出结果
        System.out.println(sum);
    }
}
