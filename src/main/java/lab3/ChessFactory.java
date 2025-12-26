package lab3;

import org.uncommons.watchmaker.framework.factories.AbstractCandidateFactory;

import java.util.Random;

public class ChessFactory extends AbstractCandidateFactory<ChessSolution> {

    private final int n;

    public ChessFactory(int n) {
        this.n = n;
    }

    @Override
    public ChessSolution generateRandomCandidate(Random random) {
        int[] perm = new int[n];
        for (int i = 0; i < n; i++) {
            perm[i] = i;
        }

        for (int i = n - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            int tmp = perm[i];
            perm[i] = perm[j];
            perm[j] = tmp;
        }

        return new ChessSolution(perm);
    }
}
