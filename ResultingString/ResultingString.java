package ResultingString;

/* 3561. Resulting String After Adjacent Removals
You are given a string s consisting of lowercase English letters.

You must repeatedly perform the following operation while the string s has at least two consecutive characters:

Remove the leftmost pair of adjacent characters in the string that are consecutive in the alphabet, in either order (e.g., 'a' and 'b', or 'b' and 'a').
Shift the remaining characters to the left to fill the gap.
Return the resulting string after no more operations can be performed.

Note: Consider the alphabet as circular, thus 'a' and 'z' are consecutive.

 

Example 1:

Input: s = "abc"

Output: "c"

Explanation:

Remove "ab" from the string, leaving "c" as the remaining string.
No further operations are possible. Thus, the resulting string after all possible removals is "c".
Example 2:

Input: s = "adcb"

Output: ""

Explanation:

Remove "dc" from the string, leaving "ab" as the remaining string.
Remove "ab" from the string, leaving "" as the remaining string.
No further operations are possible. Thus, the resulting string after all possible removals is "".
Example 3:

Input: s = "zadb"

Output: "db"

Explanation:

Remove "za" from the string, leaving "db" as the remaining string.
No further operations are possible. Thus, the resulting string after all possible removals is "db".
 

Constraints:

1 <= s.length <= 105
s consists only of lowercase English letters.
 * 
 * Time Complexity: $O(n)$, where $n$ is the length of s (up to $10^5$). Each character is pushed onto stack at most once and popped at most once, 
 * 			so every step takes $O(1)$ amortized time.
 * Space Complexity: $O(n)$ in the worst case (when no adjacent characters can be removed, such as "aceg"), to store up to $n$ characters in the stack/builder.
 */

public class ResultingString {
	
	public String resultingString(String s) {
		StringBuilder stack = new StringBuilder(s.length());
		
		for (int i = 0; i < s.length(); i++) {
			char c = s.charAt(i);
			int len = stack.length();
			
			if (len > 0 && areConsecutiveCircular(stack.charAt(len - 1), c)) {
				stack.deleteCharAt(len - 1);
			} else {
				stack.append(c);
			}
		}
		
		return stack.toString();
	}
	
	private boolean areConsecutiveCircular(char a, char b) {
		int diff = Math.abs(a - b);
		return diff == 1 || diff == 25;
	}
	
	public static void main(String[] args) {
        ResultingString sol = new ResultingString();

        String[] testCases = {"abc", "adcb", "zadb", "aza", "abazavzyz"};
        for (String tc : testCases) {
            System.out.println("Input: \"" + tc + "\" -> Output: \"" + sol.resultingString(tc) + "\"");
        }
	}
}

