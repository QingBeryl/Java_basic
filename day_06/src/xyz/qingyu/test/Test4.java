package xyz.qingyu.test;

public class Test4 {
    static void main(String[] args) {
        //要求:兼容全整数类型(byte,short,int,long)
        //需求:使用方法重载的思想，设计比较两个整数是否相同的方法。

        //调用方法
        System.out.println(getNum(2, 3));

    }

    //定义方法
    public static boolean getNum(byte num1, byte num2) {
        if (num1 == num2) {
            return true;
        } else {
            return false;
        }
    }

    public static boolean getNum(short num1, short num2) {
        if (num1 == num2) {
            return true;
        } else {
            return false;
        }
    }

    public static boolean getNum(int num1, int num2) {
        if (num1 == num2) {
            return true;
        } else {
            return false;
        }
    }

    public static boolean getNum(long num1, long num2) {
        if (num1 == num2) {
            return true;
        } else {
            return false;
        }
    }
}
