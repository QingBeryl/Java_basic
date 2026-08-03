package xyz.qingyu.homework;

public class HomeWork1 {
    static void main(String[] args) {
        //定义一个方法，该方法能够找出两个小数中的较小值并返回。在主方法中调用方法进行测试。
        double min = getMin(2, 1);
        System.out.println(min);
    }

    public static double getMin(double num1, double num2){
        if (num1<num2){
            return num1;
        }
        return num2;
    }
}
