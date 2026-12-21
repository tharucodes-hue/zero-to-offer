# 12. Graphs

**Priority:** P1

## What the Pattern Is

Graphs model arbitrary relationships as vertices and edges (directed/undirected, weighted/unweighted, cyclic/DAG). Core algorithms include BFS (shortest path in unweighted graphs), DFS (components, cycles), Topological Sort (DAG ordering), Union-Find (dynamic connectivity), and Dijkstra/Bellman-Ford/MST for weighted graphs.

## When to Use It

- **BFS:** Minimum steps/hops in unweighted graphs or multi-source spreading on grids.
- **DFS / Union-Find:** Connected components, flood fill, cycle detection, or merging accounts.
- **Topological Sort:** Course prerequisites, build order, alien dictionary.
- **Dijkstra / MST:** Non-negative weighted shortest path or minimum cost to connect all nodes.

## Standard Template in Java

```java
// BFS shortest path / level-order traversal on adjacency list
Queue<Integer> q = new ArrayDeque<>();
boolean[] visited = new boolean[n];
q.offer(start);
visited[start] = true;
while (!q.isEmpty()) {
    int node = q.poll();
    for (int nei : graph.get(node)) {
        if (!visited[nei]) {
            visited[nei] = true;
            q.offer(nei);
        }
    }
}
```

## Common Mistakes

- Marking a node visited when **popping** from the BFS queue instead of when **pushing**, causing duplicate queue entries and TLE.
- Using a single `visited` array for cycle detection in directed graphs (need 3 states: unvisited, visiting/in-path, visited).
- Running Dijkstra on graphs with negative edge weights (use Bellman-Ford instead).

## 3 Interview Tips

1. Clarify whether the graph is directed or undirected, weighted or unweighted, and whether it can be disconnected or contain self-loops.
2. Convert edge lists (`int[][] edges`) into an adjacency list (`List<List<Integer>>`) cleanly before traversing.
3. For grid problems, define `int[][] DIRS = {{1,0}, {-1,0}, {0,1}, {0,-1}};` to avoid four copy-pasted neighbor checks.
