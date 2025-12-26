package lab3;

public class ChessVisualizer {

    public static void displayBoard(int[] queenPositions) {
        int size = queenPositions.length;
        for (int rowIndex = 0; rowIndex < size; rowIndex++) {
            for (int colIndex = 0; colIndex < size; colIndex++) {
                if (queenPositions[colIndex] == rowIndex) {
                    System.out.print("Q ");
                } else {
                    System.out.print(". ");
                }
            }
            System.out.println();
        }
        System.out.println();
    }
}