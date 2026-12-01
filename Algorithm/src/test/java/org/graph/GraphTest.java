package org.graph;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.graphql.GraphQlTest;

import static org.junit.jupiter.api.Assertions.*;

class GraphTest {
    @Test
    void test(){
        String[] vertexes = {"A","B","C","D","E"};
        Graph graph = new Graph(vertexes.length);
        for (String vertex : vertexes) {
            graph.insert(vertex);
        }
        //添加边:A-B,A-C,B-C,B-D,B-E
        graph.insertEdge(0,1,1);
        graph.insertEdge(0,2,1);
        graph.insertEdge(1,2,1);
        graph.insertEdge(1,3,1);
        graph.insertEdge(1,4,1);
        graph.displayGraph();

        graph.dfs();
    }

}