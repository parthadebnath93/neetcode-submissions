class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        int[][] graph = new int[n][n];
        final int INFINITY = 1 << 29;
        for (int[] row : graph) {
            Arrays.fill(row, INFINITY);
        }
        int[] distances = new int[n];
        Arrays.fill(distances, INFINITY);
        distances[k - 1] = 0;
        for (int[] edges : times) {
            int source = edges[0] - 1;
            int dest = edges[1] - 1;
            int weight = edges[2];
            graph[source][dest] = weight;
        }
        boolean[] isVisited = new boolean[n];
        for (int i = 0; i < n; i++) {
            int minNode = -1;
            for (int j = 0; j < n; j++) {
                if (!isVisited[j] && (minNode == -1 || distances[minNode] > distances[j])) {
                    minNode = j;
                }
            }
            isVisited[minNode] = true;
            for (int j = 0; j < n; j++) {
                distances[j] = Integer.min(distances[j], distances[minNode] + graph[minNode][j]);
            }
        }
        System.out.println(Arrays.toString(distances));
        int maxValue = 0;
        for (int i = 0; i < n; i++) {
            maxValue = Integer.max(distances[i], maxValue);
        }
        return maxValue == INFINITY ? -1 : maxValue;
    }
}
