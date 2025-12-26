package lab3;

import org.uncommons.watchmaker.framework.operators.AbstractCrossover;

import java.util.*;

public class ChessCrossover extends AbstractCrossover<ChessSolution> {

    public ChessCrossover() {
        super(1);
    }

    @Override
    protected List<ChessSolution> mate(ChessSolution parentA,
                                       ChessSolution parentB,
                                       int cutPoints,
                                       Random rng) {

        int length = parentA.size();
        int[] offspring = new int[length];
        Arrays.fill(offspring, -1);

        int left = rng.nextInt(length);
        int right = rng.nextInt(length);

        if (left > right) {
            int t = left;
            left = right;
            right = t;
        }

        int[] permA = parentA.getPermutation();
        int[] permB = parentB.getPermutation();

        // фиксируем сегмент из первого родителя
        for (int pos = left; pos <= right; pos++) {
            offspring[pos] = permA[pos];
        }

        int writePos = (right + 1) % length;

        // дополняем порядком второго родителя
        for (int shift = 0; shift < length; shift++) {
            int candidate = permB[(right + 1 + shift) % length];
            if (!alreadyUsed(offspring, candidate)) {
                offspring[writePos] = candidate;
                writePos = (writePos + 1) % length;
            }
        }

        return Collections.singletonList(new ChessSolution(offspring));
    }

    private boolean alreadyUsed(int[] data, int value) {
        for (int x : data) {
            if (x == value) {
                return true;
            }
        }
        return false;
    }
}
