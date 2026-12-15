/*
    You are given a 0-indexed m x n binary matrix land where a 0 represents a hectare of forested land and a 1 represents a hectare of farmland.
    To keep the land organized, there are designated rectangular areas of hectares that consist entirely of farmland. These rectangular areas are called groups. No two groups are adjacent, meaning farmland in one group is not four-directionally adjacent to another farmland in a different group.
    land can be represented by a coordinate system where the top left corner of land is (0, 0) and the bottom right corner of land is (m-1, n-1). Find the coordinates of the top left and bottom right corner of each group of farmland. A group of farmland with a top left corner at (r1, c1) and a bottom right corner at (r2, c2) is represented by the 4-length array [r1, c1, r2, c2].
    Return a 2D array containing the 4-length arrays described above for each group of farmland in land. If there are no groups of farmland, return an empty array. You may return the answer in any order.

    Example 1:
    Input: land = [[1,0,0],[0,1,1],[0,1,1]]
    Output: [[0,0,0,0],[1,1,2,2]]
    Explanation:
    The first group has a top left corner at land[0][0] and a bottom right corner at land[0][0].
    The second group has a top left corner at land[1][1] and a bottom right corner at land[2][2].
    
    Example 2:
    Input: land = [[1,1],[1,1]]
    Output: [[0,0,1,1]]
    Explanation:
    The first group has a top left corner at land[0][0] and a bottom right corner at land[1][1].
    
    Example 3:
    Input: land = [[0]]
    Output: []
    Explanation:
    There are no groups of farmland.
    
    Constraints:
    m == land.length
    n == land[i].length
    1 <= m, n <= 300
    land consists of only 0's and 1's.
    Groups of farmland are rectangular in shape.
*/

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class FindAllGroupsofFarmland {
    class Solution {
        private final int[][] directions = { { 0, 1 }, { 1, 0 } };

        private List<Integer> bfs(int[][] land, int i, int j, int m, int n) {
            int[] end = new int[2];

            Queue<int[]> que = new LinkedList<>();
            land[i][j] = 0;
            que.offer(new int[] { i, j });

            while (!que.isEmpty()) {
                int[] curr = que.poll();
                int x = curr[0];
                int y = curr[1];

                end[0] = x;
                end[1] = y;

                for (int[] dir : directions) {
                    int nx = x + dir[0];
                    int ny = y + dir[1];

                    if (nx >= m || ny >= n || land[nx][ny] == 0) {
                        continue;
                    }

                    que.offer(new int[] { nx, ny });
                    land[nx][ny] = 0;
                }
            }

            List<Integer> list = List.of(i, j, end[0], end[1]);

            return list;
        }

        public int[][] findFarmland(int[][] land) {
            int m = land.length;
            int n = land[0].length;

            List<List<Integer>> resList = new ArrayList<>();
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    if (land[i][j] == 1) {
                        List<Integer> list = bfs(land, i, j, m, n);
                        resList.add(new ArrayList<>(list));
                    }
                }
            }

            int[][] res = new int[resList.size()][4];
            int i = 0;
            for (List<Integer> list : resList) {
                res[i][0] = list.get(0);
                res[i][1] = list.get(1);
                res[i][2] = list.get(2);
                res[i][3] = list.get(3);

                i++;
            }

            return res;
        }
    }
}