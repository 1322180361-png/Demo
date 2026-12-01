package org.horse;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class HorseChess {
    private static int X;// 棋盘的列
    private static int Y;// 棋盘的行
    private static boolean[] visited;// 各个位置是否被访问过
    private static boolean finished;// 所有位置被访问

    public static void main(String[] args) {
        X = 8;
        Y = 8;
        int row = 1;
        int col = 1;
        int[][] board = new int[X][Y];
        visited = new boolean[X * Y];
    }

    /**
     *
     * @param board: 棋盘
     * @param row:   当前位置的行，从0开始
     * @param col:   当前位置的列，从0开始
     * @param step:  当前走的第几步，初始位置上第一步
     */
    private void traversalChessBoard(int[][] board, int row, int col, int step) {
        board[row][col] = step;
        visited[row * X + col] = true;
        List<Point> nextPoints = nextPoint(new Point(col, row));
        while (!nextPoints.isEmpty()) {
            // 取出下一个可以访问的位置
            Point point = nextPoints.remove(0);
            // 判断当前位置是否已经被访问过
            boolean isVisited = visited[point.y * X + point.x];
            if (!isVisited) {
                traversalChessBoard(board, point.y, point.x, step + 1);
            }
        }
        if (step < X * Y && !finished) {
            board[row][col] = 0;
            visited[row * X + col] = false;
        } else {
            finished = true;
        }
    }

    /**
     *
     * @param curPoint:当前位置
     * @return: 根据当前位置得出其他还能走的位置集合，最多八个位置
     */
    private List<Point> nextPoint(Point curPoint) {
        List<Point> ps = new ArrayList<>();
        Point p = new Point();
        if ((p.x = curPoint.x - 2) >= 0 && (p.y = curPoint.y - 1) >= 0) {
            ps.add(new Point(p));
        }
        if ((p.x = curPoint.x - 1) >= 0 && (p.y = curPoint.y - 2) >= 0) {
            ps.add(new Point(p));
        }
        if ((p.x = curPoint.x + 1) < X && (p.y = curPoint.y - 2) >= 0) {
            ps.add(new Point(p));
        }
        if ((p.x = curPoint.x + 1) < X && (p.y = curPoint.y - 1) >= 0) {
            ps.add(new Point(p));
        }
        if ((p.x = curPoint.x + 2) < X && (p.y = curPoint.y + 1) < Y) {
            ps.add(new Point(p));
        }
        if ((p.x = curPoint.x + 1) < X && (p.y = curPoint.y + 2) < Y) {
            ps.add(new Point(p));
        }
        if ((p.x = curPoint.x - 1) >= 0 && (p.y = curPoint.y + 2) < Y) {
            ps.add(new Point(p));
        }
        if ((p.x = curPoint.x - 2) >= 0 && (p.y = curPoint.y + 1) < Y) {
            ps.add(new Point(p));
        }
        return ps;

    }
}
