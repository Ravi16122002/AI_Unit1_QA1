import java.util.*;

public class TowerOfHanoiBFS {
    static class Move {
        int disk;
        String from, to;
        Move(int d, String f, String t) {
            disk = d;
            from = f;
            to = t;
        }
        public String toString() {
            return "Move disk " + disk + " from " + from + " to " + to;
        }
    }

    public static void main(String[] args) {
        int n = 3; // number of disks
        Queue<List<Move>> queue = new LinkedList<>();

        // Start with empty move list
        queue.add(new ArrayList<>());

        while (!queue.isEmpty()) {
            List<Move> moves = queue.poll();
            if (moves.size() == (int)Math.pow(2, n) - 1) {
                for (Move m : moves) System.out.println(m);
                break;
            }

            // Generate next move sequence (simplified logic)
            for (String[] step : new String[][] {
                {"A", "C"}, {"A", "B"}, {"B", "C"},
                {"C", "A"}, {"B", "A"}, {"C", "B"}
            }) {
                List<Move> next = new ArrayList<>(moves);
                int disk = next.size() % n + 1;
                next.add(new Move(disk, step[0], step[1]));
                queue.add(next);
            }
        }
    }
}
