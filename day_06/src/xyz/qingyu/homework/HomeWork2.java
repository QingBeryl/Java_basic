package xyz.qingyu.homework;

public class HomeWork2 {
    static void main(String[] args) {
        //在主方法中通过键盘录入三个整数。
        // 定义一个方法，方法接收三个整数变量，在方法中从大到小依次打印三个变量。执行效果如下：

        getRank(1,4,2);
    }


    public static int getMin(int num1, int num2, int num3) {
        int temp = num1 < num2 ? num1 : num2;
        int min = temp < num3 ? temp : num3;
        return min;
    }

    public static int getMax(int num1, int num2, int num3) {
        int temp = num1 > num2 ? num1 : num2;
        int max = temp > num3 ? temp : num3;
        return max;
    }

    public static void getRank(int num1, int num2, int num3) {
        int max = getMax(num1, num2, num3);
        int min = getMin(num1, num2, num3);
        int medium = num1+num2+num3-(max+min);
        System.out.println(max);
        System.out.println(medium);
        System.out.println(min);
    }


}
