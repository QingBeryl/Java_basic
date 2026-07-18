
package xyz.qingyu.homework;

public class Homework1 {
    public static void main(String[] args) {
        /*身高是具有遗传性的，子女的身高和父母的身高有一定的关系。假定，父母和子女的身高遗传关系如下：
        儿子身高（厘米）＝(父亲身高＋母亲身高) ×1.08÷2
        女儿身高（厘米）＝(父亲身高×0.923＋母亲身高) ÷2
        现有父亲身高177CM,母亲身高165CM。求子女身高分别预计为多少？*/

        //定义父亲与母亲身高
        double Dadhight = 177;
        double Monhight = 165;

        //计算儿子身高
        double Sonhight = (Dadhight + Monhight) * 1.08 / 2;

        //计算女儿身高
        double Dughight = (Dadhight * 0.923 + Monhight) * 2;

        //输出结果
        System.out.println("儿子身高为：" + Sonhight + "厘米");
        System.out.println("女儿身高为：" + Dadhight + "厘米");
    }
}