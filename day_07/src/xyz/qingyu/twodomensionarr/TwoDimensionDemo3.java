package xyz.qingyu.twodomensionarr;

public class TwoDimensionDemo3 {
    static void main(String[] args) {
        /*某商城每个季度的营业额如下:单位(万元)
            第一季度:22,66,44
            第二季度:77,33,88
            第三季度:25,45,65
            第四季度:11,66,99
        要求计算出每个季度的总营业额和全年的总营业额*/

        //定义数组
        int[][] yearArrArr = {
                {22, 66, 44},
                {77, 33, 88},
                {25, 45, 65},
                {11, 66, 99}
        };

        //定义变量存储全年营业额
        int yesrSum = 0;

        //遍历二维数组获得一维数组调用方法求和
        for (int i = 0; i < yearArrArr.length; i++) {
            //定义变量存储每个季度营业额
            int quaryerSum = getQuarter(yearArrArr[i]);

            //输出每个季度营业额
            System.out.println("第" + (i + 1) + "季度营业额为：" + quaryerSum);

            //计算全年营业额
            yesrSum += quaryerSum;
        }
        //输出全年营业额
        System.out.println("全年营业额为：" + yesrSum);
    }

    //定义方法求每个季度营业额
    public static int getQuarter(int[] arr) {
        //定义变量存储求和
        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        return sum;
    }
}
