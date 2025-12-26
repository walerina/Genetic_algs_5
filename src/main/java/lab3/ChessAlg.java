package lab3;

import org.uncommons.maths.random.MersenneTwisterRNG;
import org.uncommons.maths.random.Probability;
import org.uncommons.watchmaker.framework.*;
import org.uncommons.watchmaker.framework.operators.EvolutionPipeline;
import org.uncommons.watchmaker.framework.selection.*;
import org.uncommons.watchmaker.framework.termination.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ChessAlg {

    public static void main(String[] args) {

        int boardSize = 4;
        int popCount = 200;
        int maxGenerations = 20000;
        int eliteCount = 10;
        double chessMut = 0.35;

        Random rng = new MersenneTwisterRNG();

        CandidateFactory<ChessSolution> generator =
                new ChessFactory(boardSize);

        ChessFitnessFunction evaluator =
                new ChessFitnessFunction();

        List<EvolutionaryOperator<ChessSolution>> ops =
                new ArrayList<>();

        ops.add(new ChessCrossover());          // OX-кроссовер
        ops.add(new ChessMutation(chessMut));       // swap-мутация

        EvolutionPipeline<ChessSolution> pipeline =
                new EvolutionPipeline<>(ops);

        SelectionStrategy<Object> selector =
                new TournamentSelection(new Probability(0.9));

        EvolutionEngine<ChessSolution> evolution =
                new GenerationalEvolutionEngine<>(
                        generator,
                        pipeline,
                        evaluator,
                        selector,
                        rng
                );

        evolution.addEvolutionObserver(data -> {
            System.out.println(
                    "Generation #" + data.getGenerationNumber()
                            + " | best = " + data.getBestCandidateFitness()
                            + " | config = " + data.getBestCandidate()
            );
        });

        ChessSolution optimum =
                evolution.evolve(
                        popCount,
                        eliteCount,
                        new GenerationCount(maxGenerations)
                );

        System.out.println();
        System.out.println("=== RESULT ===");
        System.out.println(optimum);

        ChessVisualizer.displayBoard(optimum.getPermutation());
    }
}
