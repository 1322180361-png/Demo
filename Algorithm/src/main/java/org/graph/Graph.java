package org.graph;

import lombok.Getter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Graph {
    private List<String> vertexList;// 存储顶点集合
    private int[][] edges;//存储图对应的邻接矩阵
    @Getter
    private int numOfEdges;//表示边的数目
    private boolean[] isRead;

    public Graph(int n) {
        vertexList = new ArrayList<>(n);
        edges = new int[n][n];
        isRead = new boolean[n];
    }

    /**
     * 插入图节点
     *
     * @param vertex:待插入节点的值
     */
    public void insert(String vertex) {
        vertexList.add(vertex);
    }

    /**
     *
     * @param v1:节点1
     * @param v2:节点2
     * @param weight:两个节点是否可达，1-可达，0-不可达
     */
    public void insertEdge(int v1, int v2, int weight) {
        edges[v1][v2] = weight;
        edges[v2][v1] = weight;
        numOfEdges++;
    }

    public int getNumOfVertex() {
        return vertexList.size();
    }

    public String getVertexValue(int index) {
        return vertexList.get(index);
    }

    public int getWeight(int v1, int v2) {
        return edges[v1][v2];
    }

    public void displayGraph() {
        for (int[] edge : edges) {
            System.out.println(Arrays.toString(edge));
        }
    }

    private void dfs(boolean[] isRead, int index) {
        //首先访问该节点
        System.out.print(getVertexValue(index) + "->");
        //将该节点设置为已访问
        isRead[index] = true;
        int firstNeighbor = getFirstNeighbor(index);
        while (firstNeighbor != -1) {
            if (!isRead[firstNeighbor]) {
                dfs(isRead, firstNeighbor);
            }
            firstNeighbor = getNextNeighbor(index, firstNeighbor);
        }
    }

    //对dfs重载，遍历所有节点进行dfs
    public void dfs() {
        for (int i = 0; i < getNumOfVertex(); i++) {
            if (!isRead[i]) {
                dfs(isRead, i);
            }
        }
    }

    /**
     * 获取第一个邻接节点的下标
     *
     * @param index:当前节点下标
     * @return: -1表示不存在，非-1表示存在且为第一个邻接节点的下标
     */
    public int getFirstNeighbor(int index) {
        for (int i = 0; i < vertexList.size(); i++) {
            if (edges[index][i] > 0) {
                return i;
            }
        }
        return -1;
    }

    /**
     * 获取当前坐标的下一个邻接节点
     *
     * @param v1:当前节点横坐标
     * @param v2:当前节点纵坐标
     * @return: -1表示不存在，非-1表示存在且为下一个邻接节点
     */
    public int getNextNeighbor(int v1, int v2) {
        for (int i = v2 + 1; i < vertexList.size(); i++) {
            if (edges[v1][i] > 0) {
                return i;
            }
        }
        return -1;
    }

}
