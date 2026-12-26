import java.util.Random;

public class TwoDicePlayer {
    private String name;
    private int score;
    private Random random = new Random();

    public TwoDicePlayer(String name) {
        this.name = name;
        this.score = 0;
    }

    public int rollTurn() {
        int d1 = random.nextInt(6) + 1;
        int d2 = random.nextInt(6) + 1;
        int turn = d1 + d2;
        if (d1 == d2) {
            int e1 = random.nextInt(6) + 1;
            int e2 = random.nextInt(6) + 1;
            turn += e1 + e2;
        }
        score += turn;
        return turn;
    }

    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }

    public boolean isWinner() {
        return score >= 100;
    }
}
