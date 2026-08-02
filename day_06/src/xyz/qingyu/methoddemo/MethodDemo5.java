package xyz.qingyu.methoddemo;

public class MethodDemo5 {
    static void main(String[] args) {
        //需求:定义一个方法，求一家商场每个季度的营业额。
        //根据方法结果再计算出全年营业额。

//        getSum(1, 2, 3);
//
//        int result = getSum(4, 5, 6);
//
//        System.out.println(getSum(7, 8, 9));

    //计算各个季度的

    int sum1 = getSum(1,2,3);
    int sum2 = getSum(1,2,3);
    int sum3 = getSum(1,2,3);
    int sum4 = getSum(1,2,3);

    //计算总营业额
    int sum = sum1 + sum2 + sum3 + sum4;

    //输出结果
    System.out.println(sum);

    }


    public static int getSum(int num1, int num2, int num3) {
        int reult = num1 + num2 + num3;
        return reult;
    }
}