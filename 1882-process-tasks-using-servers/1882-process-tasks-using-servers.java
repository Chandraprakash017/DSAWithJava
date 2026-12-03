import java.util.PriorityQueue;

class Solution {
    private static class Server {
        final int index;
        final int weight;
        final long freeTime;

        Server(int index, int weight, long freeTime) {
            this.index = index;
            this.weight = weight;
            this.freeTime = freeTime;
        }
    }

    public int[] assignTasks(int[] servers, int[] tasks) {
        int n = servers.length;
        int m = tasks.length;
        int[] ans = new int[m];

        PriorityQueue<Server> freeHeap = new PriorityQueue<>((a, b) -> {
            if (a.weight != b.weight) {
                return Integer.compare(a.weight, b.weight);
            }
            return Integer.compare(a.index, b.index);
        });

        PriorityQueue<Server> busyHeap = new PriorityQueue<>((a, b) -> {
            if (a.freeTime != b.freeTime) {
                return Long.compare(a.freeTime, b.freeTime);
            }
            if (a.weight != b.weight) {
                return Integer.compare(a.weight, b.weight);
            }
            return Integer.compare(a.index, b.index);
        });

        for (int i = 0; i < n; i++) {
            freeHeap.offer(new Server(i, servers[i], 0L));
        }

        long currentTime = 0L;
        for (int j = 0; j < m; j++) {
            currentTime = Math.max(currentTime, (long) j);

            if (freeHeap.isEmpty() && !busyHeap.isEmpty()) {
                currentTime = Math.max(currentTime, busyHeap.peek().freeTime);
            }

            while (!busyHeap.isEmpty() && busyHeap.peek().freeTime <= currentTime) {
                freeHeap.offer(busyHeap.poll());
            }

            Server chosen = freeHeap.poll();
            ans[j] = chosen.index;
            busyHeap.offer(new Server(chosen.index, chosen.weight, currentTime + tasks[j]));
        }

        return ans;
    }
}