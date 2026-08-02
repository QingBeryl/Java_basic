package xyz.qingyu.test;

public class Test1 {
    static void main(String[] args) {
        //需求:定义一个方法，求长方形的周长，将结果在方法中进行打印。
        getLength(10, 29);
    }

    public static void getLength(double len, double width) {
        double Length = (len + width) * 2;
        System.out.println(Length);
    }

}
