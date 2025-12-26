package lab3;

import org.uncommons.watchmaker.framework.FitnessEvaluator;
import java.util.List;

public class ChessFitnessFunction implements FitnessEvaluator<ChessSolution> {

    @Override
    public double getFitness(ChessSolution candidate,
                             List<? extends ChessSolution> population) {

        int[] board = candidate.getPermutation(); // позиция ферзей по столбцам
        int attackPairs = 0;

        for (int rowA = 0; rowA < board.length; rowA++) { // Если модули равны, ферзи находятся на диагонали
            for (int rowB = rowA + 1; rowB < board.length; rowB++) {
                if (Math.abs(board[rowA] - board[rowB]) == Math.abs(rowA - rowB)) {
                    attackPairs++;
                }
            }
        }

        return attackPairs; // чем меньше, тем лучше
    }

    @Override
    public boolean isNatural() {
        return false; // минимизация, т.е. меньше конфликтов = лучше
    }
}
