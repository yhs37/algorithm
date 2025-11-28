package Algorithm;

import java.util.*;
public class ConnectedComponents {
    private LinkedList<Integer>[] graph;
    private boolean[] visited;
    public ConnectedComponents(int numVertices) {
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

        for (int neighbor : graph[v]) {
            if (!visited[neighbor]) {
                DFS(neighbor);
            }
        }
    }
    public int countComponents(int numVertices) {
        int count = 0;

        for (int i = 0; i < numVertices; i++) {
            if (!visited[i]) {
                DFS(i);
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int M = sc.nextInt();

        ConnectedComponents g = new ConnectedComponents(N);

        for (int i = 0; i < M; i++) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            g.addEdge(a, b);
        }

        System.out.println(g.countComponents(N));
    }
}

