package org.recursion;

public class MiGong {
    public static void main(String[] args) {
        // 用一个二维数组模拟迷宫地图
        int[][] map = new int[8][7];
        // 用数字1表示墙
        for (int i = 0; i < 8; i++) {
            map[i][0] = 1;
            map[i][6] = 1;
        }
        for (int j = 0; j < 7; j++) {
            map[0][j] = 1;
            map[7][j] = 1;
        }
        //设置挡板
        map[3][1] = 1;
        map[3][2] = 1;
        setWay(map,1,1);
        for (int i = 0; i <= 7; i++) {
            for (int j = 0; j <= 6; j++) {
                System.out.print(map[i][j] + " ");
            }
            System.out.println();
        }
    }

    //

    /**
     * 使用递归回溯来给小球找路，约定从(1,1)位置开始，出口位置为(6,5)
     * 当map[i][j] = 0时，代表此位置还没有走过，为1时表示墙，2表示通路可以走，3表示已经走过，但是走不通
     * 在走迷宫时，需要确定一个策略，下-右-上-左，如果走不通再回溯
     *
     * @param map:地图
     * @param row:球的其实行数
     * @param col:球的其实行列
     * @return: 找到返回true, 否则false
     */
    public static boolean setWay(int[][] map, int row, int col) {
        if (map[6][5] == 2) {
            return true;
        } else {
            if (map[row][col] == 0) {//如果当前位置还没有被走过
                map[row][col] = 2;//假定当前位置可以走通
                if (setWay(map, row + 1, col)) {//向下走
                    return true;
                } else if (setWay(map, row, col + 1)) {//向右走
                    return true;
                } else if (setWay(map, row - 1, col)) {//向上走
                    return true;
                } else if (setWay(map, row, col - 1)) {//向左走
                    return true;
                } else {
                    map[row][col] = 3;//此点走不通
                    return false;
                }
            } else {
                return false;
            }
        }
    }
}
