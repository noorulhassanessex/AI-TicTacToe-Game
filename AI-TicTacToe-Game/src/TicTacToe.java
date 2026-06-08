// TicTacToe is the main class for 5x5 game
//it controls the interaction between the user , board ,and the AI player
//AI uses depth limited minimax with alpha beta pruning to choose move
public class TicTacToe {

    //starts the game asks who make move first , handle user output
    // alternates turn until the game finishes with win or draw.
    public static void main(String[] args) {
        // create the AI player and empty 5x5 board
        AIplayer AI = new AIplayer();
        Board b = new Board();

        //ask user who makes move first then board displays
        System.out.println("who makes first move (1) Computer (2) User:");
        int choice = b.scan.nextInt();

        // if computer selected let the AI search best starting move
        if (choice == 1) {
            AI.callAlphaBeta(0, 1, b);

            // show score for each root move
            for (PointsAndScores pas : AI.rootsChildrenScores) {
                System.out.println("Point:" + pas.point + "Score:" + pas.score);

            }
            b.placeAMove(AI.returnBestMove(), 1);
            b.displayBoard();
        }
        //Game loop
        while (!b.isGameOver()) {
            // for 5x5 board , valid input range from 1 to 5 for both row and columns
            System.out.println("Your move : line (1.. " + b.size + ") column (1.." + b.size + ")");
            Point userMove = new Point(b.scan.nextInt() - 1, b.scan.nextInt() - 1);

            // Validate must be in board and empty
            while (!b.isValidMove(userMove)) {
                System.out.println("invalid move. Make your move again:");
                userMove.x = b.scan.nextInt() - 1;
                userMove.y = b.scan.nextInt() - 1;
            }

            //User plays as O (player 2)
            b.placeAMove(userMove, 2);
            b.displayBoard();

            if (b.isGameOver()) break;

            //AI  plays as X (player 1)
            AI.callAlphaBeta(0, 1, b);

            // Print root move scores to help test and understand the AI's decision.
            for (PointsAndScores pas : AI.rootsChildrenScores) {
                System.out.println("Point: " + pas.point + " Score: " + pas.score);
            }
            b.placeAMove(AI.returnBestMove(), 1);
            b.displayBoard();
        }
        // results after game ends
        if (b.hasXWon()) {
            System.out.println(" Sorry you lost!");
        } else if (b.hasOWon()) {
            System.out.println("You Won!");
        } else {
            System.out.println("Its a draw!");
        }
    }
}

