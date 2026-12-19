# dsa-java

Data structures & algorithms practice in Java — pattern-organized, every solution with approach, complexity analysis, and JUnit tests.

**Path:** NeetCode 150 → Grind 169 (gaps) → company-tagged lists · **Goal:** mediums in < 25 min

## Layout

- `src/main/java/io/github/tejasgta/dsa/<pattern>/` — one file per problem
- `src/test/java/io/github/tejasgta/dsa/<pattern>/` — matching test class
- `legacy/` — consolidated earlier practice repos (`ds-algo-programs`, `data-structures-programs`, `java-practice`); kept for reference, not built

## Per-problem format

Each solution's Javadoc carries: problem # + link, the approach in 1–3 sentences, and time/space complexity. See [`TwoSum`](src/main/java/io/github/tejasgta/dsa/arrays/TwoSum.java) for the template.

## Progress

| Pattern | Solved | Revisit (+3/+7/+21d) |
|---|---|---|
| Arrays & Hashing | 1 | |
| Two Pointers | 0 | |
| Sliding Window | 0 | |
| Stack / Monotonic Stack | 0 | |
| Binary Search (incl. on answer) | 0 | |
| Linked List | 0 | |
| Trees | 0 | |
| Tries | 0 | |
| Heap / Priority Queue | 0 | |
| Intervals | 0 | |
| Graphs (BFS/DFS/Topo/Dijkstra/Union-Find) | 0 | |
| Backtracking | 0 | |
| 1-D / 2-D DP | 0 | |
| Greedy | 0 | |
| Bit Manipulation | 0 | |
| Math & Geometry | 0 | |
| **Total** | **1 / ~300** | |

## Run

```bash
./gradlew test                 # all tests
./gradlew test --tests '*TwoSum*'
```

Requires a JDK; compiles with `--release 21`.
