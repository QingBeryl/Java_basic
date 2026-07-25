package xyz.qingyu.skiploppdemo;

public class SkiploppDemo2 {
    static void main(String[] args) {
        //SkiploppDemo1

        for (int i = 1; i <= 5; i++) {
            System.out.println("小老虎在吃第" + i + "个包子");
            if (i == 3) {
                break;
            }
        }
    }
}
