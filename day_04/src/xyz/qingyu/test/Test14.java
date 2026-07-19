package xyz.qingyu.test;

public class Test14 {
    static void main(String[] args) {
        /*需求:在实际开发中，如果要获取一个范围中的每一个数据时，也会用到循环。
        比如:求1-5之间的和*/

        //定义变量存储求和
        int sum = 0;

        //循环5次，获取1-5数字
        for (int i = 1; i <= 5; i++) {
            sum += i;
        }

        //输出结果
        System.out.println(sum);
    }
}
