import java.util.*;

class State {
    List<Stack<Integer>> pegs;
    List<String> moves;
    int g; // cost so far

    State(List<Stack<Integer>> pegs, List<String> moves, int g) {
        this.pegs = pegs;
        this.moves = moves;
        this.g = g;
    }

    int heuristic(int n) {
        return n - pegs.get(2).size(); // disks not on target peg C
    }

    boolean isGoal(int n) {
        return pegs.get(2).size() == n;
    }

    List<State> getNextStates() {
        List<State> next = new ArrayList<>();
        for (int from = 0; from < 3; from++) {
            for (int to = 0; to < 3; to++) {
                if (from == to || pegs.get(from).isEmpty()) continue;
                int disk = pegs.get(from).peek();
                if (!pegs.get(to).isEmpty() && pegs.get(to).peek() < disk) continue;

                List<Stack<Integer>> newPegs = Arrays.asList(
                    (Stack<Integer>) pegs.get(0).clone(),
                    (Stack<Integer>) pegs.get(1).clone(),
                    (Stack<Integer>) pegs.get(2).clone()
                );
                newPegs.get(from).pop();
                newPegs.get(to).push(disk);

                List<String> newMoves = new ArrayList<>(moves);
                newMoves.add("Move disk " + disk + " from " + (char)('A' + from) + " to " + (char)('A' + to));

                next.add(new State(newPegs, newMoves, g + 1));
            }
        }
        return next;
    }
}

public class HanoiAStar {
    public static void main(String[] args) {
        int n = 3;
        Stack<Integer> A = new Stack<>(), B = new Stack<>(), C = new Stack<>();
        for (int i = n; i >= 1; i--) A.push(i);
        List<Stack<Integer>> pegs = Arrays.asList(A, B, C);

        PriorityQueue<State> open = new PriorityQueue<>(Comparator.comparingInt(s -> s.g + s.heuristic(n)));
        open.add(new State(pegs, new ArrayList<>(), 0));

        while (!open.isEmpty()) {
            State current = open.poll();
            if (current.isGoal(n)) {
                for (String move : current.moves) System.out.println(move);
                break;
            }
            open.addAll(current.getNextStates());
        }
    }
}
