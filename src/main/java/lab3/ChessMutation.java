package lab3;

import org.uncommons.watchmaker.framework.EvolutionaryOperator;

import java.util.*;

public class ChessMutation implements EvolutionaryOperator<ChessSolution> {

    private final double probability;

    public ChessMutation(double probability) {
        this.probability = probability;
    }

    @Override
    public List<ChessSolution> apply(List<ChessSolution> population, Random random) {
        List<ChessSolution> result = new ArrayList<>();

        for (ChessSolution sol : population) {
            ChessSolution copy = sol.copy();

            if (random.nextDouble() < probability) {
                int n = copy.size();
                int i = random.nextInt(n);
                int j = random.nextInt(n);

                int[] p = copy.getPermutation();
                int tmp = p[i];
                p[i] = p[j];
                p[j] = tmp;
            }
            result.add(copy);
        }
        return result;
    }
}

