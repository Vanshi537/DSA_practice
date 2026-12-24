
# 733. Flood Fill

**LeetCode:** [Flood Fill](https://leetcode.com/problems/flood-fill/)

**Difficulty:** Easy

**Topic:** Graphs

**Pattern:** Grid Traversal (DFS / BFS)

---

## 1. Problem Understanding

We are given an image represented as a 2D matrix.

We are also given a starting pixel (sr, sc) and a new color.

The task is to change the color of the starting pixel and all connected neighboring pixels having the same original color.

Only four directions are considered:
- Up
- Down
- Left
- Right

## 2. Approach & Intuition

The image can be treated as a graph where every cell is a node.

Each cell is connected to its valid adjacent cells.

We can use graph traversal to visit all connected cells having the original color.

## 3. Algorithm

1. Store the original color of the starting cell.
2. Check whether the original color is already equal to the new color.
3. Start traversal from the given starting cell.
4. Visit its four valid neighbors.
5. Change the color of every connected cell matching the original color.
6. Continue until all reachable matching cells are processed.

## 4. Complexity Analysis

**Time Complexity:** O(m × n)

In the worst case, every cell in the matrix may be visited.

**Space Complexity:** Depends on the traversal implementation.

For recursive DFS, the recursion stack can grow up to O(m × n).

## 5. Edge Cases

- Starting cell already has the new color.
- Image contains only one cell.
- All cells have the same color.
- Starting cell is surrounded by different colors.

## 6. Key Learnings

- A 2D grid can be represented as a graph.
- DFS and BFS are useful for connected-region traversal.
- Marking visited cells prevents repeated processing.
- Grid boundary conditions are important.

## 7. Related Problems

- Number of Islands
- Max Area of Island
- Surrounded Regions
