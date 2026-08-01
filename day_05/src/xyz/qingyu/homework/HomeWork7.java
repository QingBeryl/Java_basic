package xyz.qingyu.homework;

public class HomeWork7 {
    static void main(String[] args) {
        //定义一个数组其中包含多个数字。
        // 用自己的方式最终实现，奇数放在数组的左边，偶数放在数组的右边。（可以创建其他数组，不必须在原数组中改变）

        //定义原数组
        int[] arr = {1, 2, 3, 4, 5, 6, 7};

        //定义新数组
        int[] arr2 = new int[arr.length];

        //定义变量存储奇数与偶数的索引
        int index1 = 0;
        int index0 = arr.length - 1;

        //遍历数组
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 1) {
                arr2[index1] = arr[i];
                index1++;
            } else {
                arr2[index0] = arr[i];
                index0--;
            }
        }

        //输出结果
        for (int i = 0; i < arr2.length; i++) {
            System.out.print(arr2[i] + " ");
        }
    }
}
