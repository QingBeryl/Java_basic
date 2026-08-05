package xyz.qingyu.test;

import java.util.Random;

public class Test3 {
    static void main(String[] args) {
        /*需求：
        - 定义方法实现随机产生一个5位的验证码
        - 验证码格式：
          - 长度为5
          - 前四位是大写字母或者小写字母:
          - 最后一位是数字*/

        //定义字母数组
        char[] letterArr = new char[52];

        //定义数字数组
        int[] numberArr = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9};

        //定义变量存储验证码
        String result = "";

        //遍历数组
        for (int i = 0; i < letterArr.length; i++) {
            //添加小写字母与大写字母
            if (i <= 25) {
                letterArr[i] = (char) (97 + i);
            } else {
                letterArr[i] = (char) (39 + i);
            }
        }

//        for (int i = 0; i < letterArr.length; i++) {
//            System.out.print(letterArr[i] + " ");
//        }

        //获取前四位
        for (int i = 0; i < 4; i++) {
            result += letterArr[getRandomIndex(letterArr)];
        }

        //获取最后一位
        result += numberArr[getRandomIndex(numberArr)];

        //输出结果
        System.out.println(result);
    }

    public static int getRandomIndex(int[] arr) {
        //创建随机数对象
        Random r = new Random();

        //获取随机索引
        int randomIndex = r.nextInt(arr.length);

        //返回结果
        return randomIndex;
    }

    public static int getRandomIndex(char[] arr) {
        //创建随机数对象
        Random r = new Random();

        //获取随机索引
        int randomIndex = r.nextInt(arr.length);

        //返回结果
        return randomIndex;
    }
}
