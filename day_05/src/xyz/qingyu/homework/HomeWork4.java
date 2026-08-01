package xyz.qingyu.homework;

public class HomeWork4 {
    static void main(String[] args) {
        //现有一个整数数组，数组中的每个元素都是[0-9]之间的数字，
        // 从数组的最大索引位置开始到最小索引位置，依次表示整数的个位、十位、百位。。。依次类推。
        // 请编写程序计算，这个数组所表示的整数值。例如：

        //定义数组
        int[] arr = {1, 2, 3, 4};

        //定义变量存储结果
        int result = 0;

        //遍历数组
        for (int i = 0; i < arr.length; i++) {
            result = result*10+arr[i];
        }

        //输出结果
        System.out.println(result);

    }
}
