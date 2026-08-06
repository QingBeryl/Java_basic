package xyz.qingyu.twodomensionarr;

public class TwoDimensionDemo2 {
    static void main(String[] args) {
        int[][] arr = new int[10][10];

        arr[0][0] = 10;

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.println(arr[i][j]);
            }
        }

    }
}
