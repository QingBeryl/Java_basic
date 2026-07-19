package xyz.qingyu.test;

public class Test15 {
    static void main(String[] args) {
        //求1-100之间的偶数和

        //定义变量存储求和
        int sum = 0;

        //获取数字1-100
        for (int i = 1; i <= 100; i++) {
            if (i % 2 == 0) {
                sum += i;
            }
        }

        //输出结果
        System.out.println(sum);

    }
}
