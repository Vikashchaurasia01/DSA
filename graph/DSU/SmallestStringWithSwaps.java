package graph.DSU;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/*
You are given a string s, and an array of pairs of indices in the string pairs where pairs[i] = [a, b] indicates 2 indices(0-indexed) of the string.

You can swap the characters at any pair of indices in the given pairs any number of times.

Return the lexicographically smallest string that s can be changed to after using the swaps.

 

Example 1:

Input: s = "dcab", pairs = [[0,3],[1,2]]
Output: "bacd"
Explaination: 
Swap s[0] and s[3], s = "bcad"
Swap s[1] and s[2], s = "bacd"
Example 2:

Input: s = "dcab", pairs = [[0,3],[1,2],[0,2]]
Output: "abcd"
Explaination: 
Swap s[0] and s[3], s = "bcad"
Swap s[0] and s[2], s = "acbd"
Swap s[1] and s[2], s = "abcd"
Example 3:

Input: s = "cba", pairs = [[0,1],[1,2]]
Output: "abc"
Explaination: 
Swap s[0] and s[1], s = "bca"
Swap s[1] and s[2], s = "bac"
Swap s[0] and s[1], s = "abc"
 

Constraints:

1 <= s.length <= 10^5
0 <= pairs.length <= 10^5
0 <= pairs[i][0], pairs[i][1] < s.length
s only contains lower case English letters.
*/

public class SmallestStringWithSwaps {
    class Solution {
        int[] parent;
        int[] rank;

        private int find(int x) {
            if (parent[x] == x)
                return x;

            return parent[x] = find(parent[x]);
        }

        private void union(int u, int v) {
            int pu = find(u);
            int pv = find(v);

            if (pu == pv)
                return;

            if (rank[pu] > rank[pv]) {
                parent[pv] = pu;
                rank[pu]++;
            } else if (rank[pu] < rank[pv]) {
                parent[pu] = pv;
                rank[pv]++;
            } else {
                parent[pv] = pu;
                rank[pu]++;
            }
        }

        public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
            int n = s.length();
            parent = new int[n];
            rank = new int[n];

            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }

            for (List<Integer> pair : pairs) {
                int u = pair.get(0);
                int v = pair.get(1);

                if (find(u) != find(v)) {
                    union(u, v);
                }
            }

            Map<Integer, List<Integer>> groups = new HashMap<>();
            char[] res = new char[n];

            for (int i = 0; i < n; i++) {
                int root = find(i);

                groups.computeIfAbsent(root, k -> new ArrayList<>()).add(i);
            }

            for (List<Integer> group : groups.values()) {
                List<Character> values = new ArrayList<>();

                for (int node : group) {
                    values.add(s.charAt(node));
                }

                Collections.sort(values);
                Collections.sort(group);

                for (int i = 0; i < group.size(); i++) {
                    res[group.get(i)] = values.get(i);
                }
            }

            return new String(res);
        }
    }
}