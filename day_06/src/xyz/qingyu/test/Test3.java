package xyz.qingyu.test;

public class Test3 {
    static void main(String[] args) {
        //需求:定义方法，比较两个长方形的面积。

        if (getArea(10, 20) > getArea(20, 13)) {
            System.out.println("第一个更大");
        } else {
            System.out.println("第二个更大");
        }
    }

    public static double getArea(double len, double width) {
        double Length = len * width;
        return Length;
    }
}
