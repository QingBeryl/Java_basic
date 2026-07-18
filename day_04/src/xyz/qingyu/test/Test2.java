package xyz.qingyu.test;

public class Test2 {
    static void main(String[] args) {
        //汽车无人驾驶会涉及到大量的判断
        //当汽车行驶的时候遇到了红绿灯，就会进行判断
        //如果红灯亮，就停止
        //如果黄灯亮，就减速
        //如果绿灯亮，就行驶

        //定义三个变量
        boolean isnightGreen = false;
        boolean isnightYellow = true;
        boolean isnightRed = false;

        //判断并输出结果
        if (isnightGreen) {
            System.out.println("gogogo!!!");
        }
        if (isnightYellow) {
            System.out.println("slow!!!");
        }
        if (isnightRed){
            System.out.println("stop!!!");
        }
    }
}
