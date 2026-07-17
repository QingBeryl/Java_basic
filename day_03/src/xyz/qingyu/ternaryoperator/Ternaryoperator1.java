package xyz.qingyu.ternaryoperator;

public class Ternaryoperator1 {
    static void main(String[] args) {
        //定义两个变量
        int num1 = 20;
        int num2 = 30;

        //进行比较
        int nax = num1 > num2 ? num1:num2;

        //输出结果
        System.out.println(nax);

        //直接输出
        System.out.println(num1 < num2 ? num1:num2);
    }
}
