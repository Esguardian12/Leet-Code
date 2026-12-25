package SmallestStringWithSwaps;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* 1202. Smallest String With Swaps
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
 * 
 * Time Complexity: $O((n + m) \cdot \alpha(n) + n \log n)$, which simplifies to $O(n \log n + m \cdot \alpha(n))$, where $\alpha(n)$ is the inverse 
 * 			Ackermann function (effectively constant, less than 5 for all practical inputs).Building the Union-Find structure over $m$ pairs takes 
 * 			$O(m \cdot \alpha(n))$.Grouping all $n$ indices and calling find takes $O(n \cdot \alpha(n))$.Across all disjoint connected components, 
 * 			the total number of characters sorted is $n$, so sorting all component lists takes at most $O(n \log n)$ in the worst case (e.g., when 
 * 			all indices belong to one component).Reconstructing the output string takes $O(n \cdot \alpha(n))$.
 * Space Complexity:  $O(n)$.The parent and rank arrays in Union-Find each use $O(n)$ space.The groups map stores all $n$ characters across lists, 
 * 			taking $O(n)$ space, and the result character array takes $O(n)$ space.
 */

public class SmallestStringWithSwaps {

	private static class UnionFind {
		private final int[] parent;
		private final int[] rank;
		
		UnionFind(int n) {
			parent = new int [n];
			rank = new int[n];
			for (int i = 0; i < n; i++) {
				parent[i] = i;
			}
		}
		
		int find(int x) {
			if (parent[x] != x) {
				parent[x] = find(parent[x]);
			}
			return parent[x];
		}
		
		void union(int a, int b) {
			int rootA = find(a);
			int rootB = find(b);
			if (rootA == rootB) {
				return;
			}
			if (rank[rootA] < rank[rootB]) {
				parent[rootA] = rootB;
			} else if (rank[rootA] > rank[rootB]) {
				parent[rootB] = rootA;
			} else {
				parent[rootB] = rootA;
				rank[rootA]++;
			}
		}
	}
	
	public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
		int n = s.length();
		UnionFind uf = new UnionFind(n);
		
		for (List<Integer> pair : pairs) {
			uf.union(pair.get(0), pair.get(1));
		}
		
		// Map each component root to the characters in that component
		Map<Integer, List<Character>> groups = new HashMap<>();
		for (int i = 0; i < n; i++) {
			int root = uf.find(i);
			groups.computeIfAbsent(root, k -> new ArrayList<>()).add(s.charAt(i));
		}
		
		// Sort descending so we can pop the smallest character from the end in O(1)
		for (List<Character> chars : groups.values()) {
			chars.sort(Collections.reverseOrder());
		}
		
		char[] result = new char[n];
		for (int i = 0; i < n; i++) {
			int root = uf.find(i);
			List<Character> chars = groups.get(root);
			result[i] = chars.remove(chars.size() - 1);
		}
		
		return new String(result);
	}
	
	public static void main(String[] args) {
        SmallestStringWithSwaps sol = new SmallestStringWithSwaps();

        // Example 1: "dcab", [[0,3],[1,2]] -> "bacd"
        String s1 = "dcab";
        List<List<Integer>> pairs1 = List.of(List.of(0, 3), List.of(1, 2));
        System.out.println("Example 1: " + sol.smallestStringWithSwaps(s1, pairs1));

        // Example 2: "dcab", [[0,3],[1,2],[0,2]] -> "abcd"
        String s2 = "dcab";
        List<List<Integer>> pairs2 = List.of(List.of(0, 3), List.of(1, 2), List.of(0, 2));
        System.out.println("Example 2: " + sol.smallestStringWithSwaps(s2, pairs2));

        // Example 3: "cba", [[0,1],[1,2]] -> "abc"
        String s3 = "cba";
        List<List<Integer>> pairs3 = List.of(List.of(0, 1), List.of(1, 2));
        System.out.println("Example 3: " + sol.smallestStringWithSwaps(s3, pairs3));
    }
}

