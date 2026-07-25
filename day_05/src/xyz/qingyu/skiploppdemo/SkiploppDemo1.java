package xyz.qingyu.skiploppdemo;

public class SkiploppDemo1 {
    static void main(String[] args) {
        //小老虎吃包子，第三个包子有虫子，跳过。

        for (int i = 1; i <= 5; i++) {
            if (i == 3) {
                continue;
            }
            System.out.println("小老虎在吃第" + i + "个包子");
        }
    }
}
