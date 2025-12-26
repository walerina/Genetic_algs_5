package lab3;

import java.util.Arrays;

public class ChessSolution {
    private final int[] solution;

    public ChessSolution(int[] solution) {
        this.solution = solution;
    }

    public int size() {
        return solution.length;
    }

    public int[] getPermutation() {
        return solution;
    }

    public ChessSolution copy() {
        return new ChessSolution(Arrays.copyOf(solution, solution.length));
    }

    @Override
    public String toString() {
        return Arrays.toString(solution);
    }
}
