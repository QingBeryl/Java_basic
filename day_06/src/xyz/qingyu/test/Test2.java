package xyz.qingyu.test;

public class Test2 {
    static void main(String[] args) {
        //需求:定义一个方法，求圆的面积，将结果在方法中进行打印。
        getArea(2);
    }

    public static void getArea(double r){
        double area = r*r*3.1415926;
        System.out.println(area);
    }
}
