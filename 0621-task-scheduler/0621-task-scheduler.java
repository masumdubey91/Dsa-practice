
import java.util.*;

class Solution {
    public int leastInterval(char[] tasks, int n) {

        // Step 1: Count frequency of each task
        int[] freq = new int[26];

        for (char ch : tasks) {
            freq[ch - 'A']++;
        }

        // Step 2: Create Max Heap
        PriorityQueue<Integer> pq =
            new PriorityQueue<>(Collections.reverseOrder());

        for (int f : freq) {
            if (f > 0) {
                pq.add(f);
            }
        }

        // Step 3: Track total time
        int time = 0;

        // Step 4: Process tasks in cycles
        while (!pq.isEmpty()) {

            List<Integer> temp = new ArrayList<>();

            // Cycle length = cooldown + 1
            int cycle = n + 1;

            // Step 5: Execute tasks in current cycle
            for (int i = 0; i < cycle; i++) {

                if (!pq.isEmpty()) {

                    int count = pq.poll();

                    count--;

                    // Store remaining frequency
                    if (count > 0) {
                        temp.add(count);
                    }
                }

                // Count task execution or idle time
                time++;

                // No tasks left anywhere
                if (pq.isEmpty() && temp.isEmpty()) {
                    break;
                }
            }

            // Step 6: Add waiting tasks back to heap
            for (int count : temp) {
                pq.add(count);
            }
        }

        return time;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna