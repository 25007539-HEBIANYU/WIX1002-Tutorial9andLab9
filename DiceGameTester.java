public class DiceGameTester {
    public static void main(String[] args) {
        System.out.println("=== Game 1: Two Dice ===");
        TwoDicePlayer p1 = new TwoDicePlayer("Player 1");
        TwoDicePlayer p2 = new TwoDicePlayer("Player 2");
        TwoDicePlayer current = p1;

        while (!p1.isWinner() && !p2.isWinner()) {
            int turn = current.rollTurn();
            System.out.println(current.getName() + " rolled, turn score: " + turn + " | total: " + current.getScore());
            if (current.isWinner()) {
                System.out.println(current.getName() + " reaches 100 or more and wins the game!");
                break;
            }
            current = (current == p1) ? p2 : p1;
        }

        System.out.println();
        System.out.println("=== Game 2: One Dice ===");
        OneDicePlayer q1 = new OneDicePlayer("Player 1");
        OneDicePlayer q2 = new OneDicePlayer("Player 2");
        OneDicePlayer current2 = q1;

        while (!q1.isWinner() && !q2.isWinner()) {
            int turn = current2.rollTurn();
            current2.addScore(turn);
            System.out.println(current2.getName() + " rolled, turn score: " + turn + " | total: " + current2.getScore());
            if (current2.isWinner()) {
                System.out.println(current2.getName() + " reaches 100 and wins the game!");
                break;
            }
            current2 = (current2 == q1) ? q2 : q1;
        }
    }
}
