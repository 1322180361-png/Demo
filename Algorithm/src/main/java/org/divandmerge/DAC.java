package org.divandmerge;

public class DAC {

    // 汉诺塔方案
    public void hanoiTower(int num, char a, char b, char c) {
        if (num == 1) {
            System.out.println("第一个盘从 " + a + " ->" + c);
        } else {
            //如果n>=2,则把整体看作两个盘
            //1.先把最上面的盘从a -> b
            hanoiTower(num - 1, a, c, b);
            //2.再把最下面的盘从a -> c.
            System.out.println("第" + num + "个盘从 " + a + "->" + c);
            //3.最后把上面的盘从 b-> c
            hanoiTower(num - 1, b, a, c);
        }
    }
}
