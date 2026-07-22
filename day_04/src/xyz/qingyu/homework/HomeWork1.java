package xyz.qingyu.homework;

public class HomeWork1 {
    static void main(String[] args) {
        /*李雷想买一个价值7988元的新手机，她的旧手机在二手市场能卖1500元，
        而手机专卖店推出以旧换新的优惠，把她的旧手机交给店家，新手机就能够打8折优惠。
        为了更省钱，李雷要不要以旧换新？请在控制台输出。*/

        //定义变量存储新旧手机价格
        int price_new = 7988;
        int price_old = 1500;

        //进行判断
        if ((price_new - price_old) < (price_new * 0.8)) {
            System.out.println("不要以旧换新");
        }else {
            System.out.println("要以旧换新");
        }

    }
}
