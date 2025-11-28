package Algorithm;

import java.util.LinkedList;

public class DFSRecursive {
    public static void main(String[] args) {
        DFSRecursive g = new DFSRecursive(5);

        g.addEdge(0, 1);
        g.addEdge(0, 2);
        g.addEdge(1, 3);
        g.addEdge(1, 4);

        g.DFS(0);
    }
        private LinkedList<Integer>[] graph;
        private boolean[] visited;

        public DFSRecursive(int numVertices) {
            graph = new LinkedList[numVertices];
            visited = new boolean[numVertices];
            // 인접 리스트 초기화
            for (int i = 0; i < numVertices; i++) {
                graph[i] = new LinkedList<>();
            }
        }
        public void addEdge(int v, int w) {
            graph[v].add(w);
            graph[w].add(v);
        }
        public void DFS(int v) {
            visited[v] = true;
            System.out.print(v + " ");

            for (int neighbor : graph[v]) {
                if (!visited[neighbor]) {
                    DFS(neighbor);
                }
            }
        }
}