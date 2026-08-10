package xyz.qingyu.test1;

public class PhoneTest {
    static void main(String[] args) {
        Phone p = new Phone();

        //给手机赋值
        p.bramd = "小米";
        p.price = 1999.98;

        //获取值
        System.out.println(p.bramd);
        System.out.println(p.price);

        //调运方法
        p.call();
        p.playGame();

        Phone p2 = new Phone();

        p2.price = 8000;
    }
}
