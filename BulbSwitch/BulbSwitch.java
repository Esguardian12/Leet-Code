package BulbSwitch;

/* 319. Bulb Switcher
There are n bulbs that are initially off. You first turn on all the bulbs, then you turn off every second bulb.

On the third round, you toggle every third bulb (turning on if it's off or turning off if it's on). For the ith round, you toggle every i bulb. 
For the nth round, you only toggle the last bulb.

Return the number of bulbs that are on after n rounds.

 

Example 1:


Input: n = 3
Output: 1
Explanation: At first, the three bulbs are [off, off, off].
After the first round, the three bulbs are [on, on, on].
After the second round, the three bulbs are [on, off, on].
After the third round, the three bulbs are [on, off, off]. 
So you should return 1 because there is only one bulb is on.
Example 2:

Input: n = 0
Output: 0
Example 3:

Input: n = 1
Output: 1
 

Constraints:

0 <= n <= 109

 * 
 * Time Complexity: O(1) — Math.sqrt runs in constant time (well within the n <= 10^9 constraint where simulation would time out).
 * Space Complexity: O(1) — no extra arrays or data structures are allocated.
 */

public class BulbSwitch {
	
	public int bulbSwitch(int n) {
		return (int) Math.sqrt(n);
	}
	
	public static void main(String[] args) {
        BulbSwitch solution = new BulbSwitch();

        int[] testCases = {0, 1, 3, 4, 9, 10, 1_000_000_000};
        for (int n : testCases) {
            System.out.println("n = " + n + " -> " + solution.bulbSwitch(n));
        }
	}
}

