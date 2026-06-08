 import java.util.*;

// AI player using minimax with alpha beta pruning.
// for 5x5 TicTacToe full endgame minimax is un-realistic it is very slow
// we stop at max depth and evaluate board states using a heuristic function

 class AIplayer {
     //stores (scores , move)  pairs for root children( depth ==0)
     //used to select best move and to debug scores for each candidate move.
     List<PointsAndScores> rootsChildrenScores;

     //Depth limit . suggested example in brief is 6.
     // Higher = stronger play , slower runtime


     private static final int MAX_DEPTH = 6;

     public AIplayer() {
     }

     //select the move with the maximum score among root children.
     //return for best move found by the search
     public Point returnBestMove() {
         int bestScore = Integer.MIN_VALUE;
         int bestIndex = -1;

         for (int i = 0; i < rootsChildrenScores.size(); i++) {
             if (rootsChildrenScores.get(i).score > bestScore) {
                 bestScore = rootsChildrenScores.get(i).score;
                 bestIndex = i;
             }
         }

         return rootsChildrenScores.get(bestIndex).point;
     }

     // Root call: clears root list and starts alpha-beta search.
     // turn=1 means AI (X) to play at root. turn=2
     public void callAlphaBeta(int depth, int turn, Board b) {
         rootsChildrenScores = new ArrayList<>();
         minimaxAlphaBeta(depth, turn, b, Integer.MIN_VALUE, Integer.MAX_VALUE);
     }

     // Depth-limited minimax with alpha-beta pruning.
     // turn==1 => X (AI / maximizing)
     // turn==2 => O (Human / minimizing)
     // if game ends the board is evaluated using the heuristic function.


     public int minimaxAlphaBeta(int depth, int turn, Board b, int alpha, int beta) {
         //Terminal checks
         //large magnitude ensures wins/losses dominate heuristic evaluation.
         // depth factor encourages faster wins and delays losses.
         if (b.hasXWon()) return 100000 - depth;
         if (b.hasOWon()) return -100000 + depth;

         List<Point> pointsAvailable = b.getAvailablePoints();
         if (pointsAvailable.isEmpty()) return 0; // draw

         // depth cutoff
         // at cutoff depth, stop searching and estimaets board valie with heuristic.
         if (depth >= MAX_DEPTH) {
             return heuristic(b);
         }
         // maximizing player(X)
         if (turn == 1) {
             int maxEval = Integer.MIN_VALUE;

             for (Point point : pointsAvailable) {
                 // Try move
                 b.placeAMove(point, 1);

                 // Recurse
                 int eval = minimaxAlphaBeta(depth + 1, 2, b, alpha, beta);

                 // Undo move
                 b.placeAMove(point, 0);

                 // Store root scores for debugging and best-move selection.
                 if (depth == 0) {
                     rootsChildrenScores.add(new PointsAndScores(eval, point));
                 }

                 // Update max and alpha
                 maxEval = Math.max(maxEval, eval);
                 alpha = Math.max(alpha, eval);

                 // Alpha-beta pruning:
                 // If alpha >= beta, minimizer will avoid this branch -> prune it.
                 if (alpha >= beta) break;
             }
             return maxEval;
         }
         // minimizing player(O human)
         // ===== Minimizing player (O / Human) =====
         else {
             int minEval = Integer.MAX_VALUE;

             for (Point point : pointsAvailable) {
                 b.placeAMove(point, 2);

                 int eval = minimaxAlphaBeta(depth + 1, 1, b, alpha, beta);

                 b.placeAMove(point, 0);

                 minEval = Math.min(minEval, eval);
                 beta = Math.min(beta, eval);

                 if (alpha >= beta) break;
             }
             return minEval;
         }
     }
// Heuristic evaluation for non-terminal states
// using because exploring full game tree for 5x5 is too slow
// minimax search stops at a fixed depth
// thus heuristic works by examining each row , column and diagnol and counts how many X and 0 appear in line
// we score the 12 length 5 lines on the board 5x5
// 5 rows , 5 columns , 2 diagnol
// for every-line in contains X and 0
// if not then X lines only and penalize 0 only lines
// weight grow quickly so 4 in a line is more valuable than 1 in a line
     private int heuristic(Board b) {
         int score = 0;

         // rows
         for (int r = 0; r < b.size; r++) {
             score += scoreLine(b, r, 0, 0, 1);
         }

         // columns
         for (int c = 0; c < b.size; c++) {
             score += scoreLine(b, 0, c, 1, 0);
         }

         // diagonals
         score += scoreLine(b, 0, 0, 1, 1);
         score += scoreLine(b, 0, b.size - 1, 1, -1);

         // Small bonus for controlling central cells
         int center = b.size / 2;

         for (int r = 0; r < b.size; r++) {
             for (int c = 0; c < b.size; c++) {
                 int dist = Math.abs(r - center) + Math.abs(c - center);

                 // closer to center = higher bonus
                 if (b.getCell(r, c) == 1) {
                     score += (4 - dist);
                 } else if (b.getCell(r, c) == 2) {
                     score -= (4 - dist);
                 }
             }
         }

         return score;
     }

     // scoreLine() calculates the score contribution of a single row
     //function counts how many X and 0 symbol appear
     // if in the line both appear , the line cannot lead towards the win
     // and adds 0 to evaluation
     // Score one length-5 line starting at (r,c) stepping by (dr,dc).
     private int scoreLine(Board b, int r, int c, int dr, int dc) {
         int xCount = 0;
         int oCount = 0;

         for (int i = 0; i < b.size; i++) {
             int cell = b.getCell(r + i * dr, c + i * dc);
             if (cell == 1) xCount++;
             else if (cell == 2) oCount++;
         }

         // blocked line: cannot become a win for either
         if (xCount > 0 && oCount > 0) return 0;

         // empty line: neutral
         if (xCount == 0 && oCount == 0) return 0;

         int[] w = {0, 2, 20, 200, 2000, 20000};

         if (xCount > 0) return w[xCount];
         return -w[oCount];
     }
 }





