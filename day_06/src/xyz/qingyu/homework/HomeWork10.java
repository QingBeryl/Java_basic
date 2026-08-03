package xyz.qingyu.homework;

import java.util.Random;

public class HomeWork10 {
    static void main(String[] args) {
        //一个大V直播抽奖，奖品是现金红包，分别有{2,588,888,1000,10000}五个奖金。
        // 请使用代码模拟抽奖，打印出每个奖项，奖项的出现顺序要随机且不重复。
        // 打印效果如下：（随机顺序，不一定是下面的顺序）

        //定义奖金数组
        int[] arrBonus = {2, 588, 888, 1000, 10000};

        //定义以抽奖金数组
        int[] arrBonusExist = new int[arrBonus.length];

        //遍历数组
        for (int i = 0; i < arrBonusExist.length; i++) {
            //调用方法获取随机索引
            int randomIndex = getRandomIndex(arrBonus, arrBonusExist);

            //打印抽奖结果
            System.out.println(arrBonus[randomIndex] + "元的奖金被抽出");

            //将以抽取的奖金放入以抽取数组中
            arrBonusExist[i] = arrBonus[randomIndex];
        }
    }

    //定义方法判断某数组中是否存在某数
    public static boolean getNumExist(int[] arr, int num) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == num) {
                return true;
            }
        }
        return false;
    }

    //定义方法生成随机索引并判断是否被抽取
    public static int getRandomIndex(int[] arrBonus, int[] arrBonusExist) {
        //创建随机数对象
        Random r = new Random();

        //生成随机索引
        int randomIndex = r.nextInt(0, arrBonus.length);

        //调用方法判断是否已被抽取
        boolean result = getNumExist(arrBonusExist, arrBonus[randomIndex]);

        //若被抽取则再次随机生成索引，直至未抽取
        while (result) {
            //生成随机索引
            randomIndex = r.nextInt(0, arrBonus.length);

            //判断是否已被抽取
            result = getNumExist(arrBonusExist, arrBonus[randomIndex]);
        }

        //返回随机索引
        return randomIndex;
    }
}
