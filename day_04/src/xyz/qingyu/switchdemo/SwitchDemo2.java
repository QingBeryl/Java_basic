package xyz.qingyu.switchdemo;

public class SwitchDemo2 {
    static void main(String[] args) {
        //default的位置和省略

        //1.省略
        int number = 100;
        switch (number) {
            case 1:
                System.out.println("number为1");
                break;
            case 10:
                System.out.println("number为10");
                break;
            case 20:
                System.out.println("number为20");
                break;
            default:
                System.out.println("number的不是1,10或者20");
                break;
        }
    }
}
