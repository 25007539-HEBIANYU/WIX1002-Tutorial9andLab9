import java.util.Random;

public class OneDicePlayer {
    private String name;
    private int score;
    private Random random = new Random();

    public OneDicePlayer(String name) {
        this.name = name;
        this.score = 0;
    }

    public int rollTurn() {
        int d1 = random.nextInt(6) + 1;
        if (d1 == 6) {
            int d2 = random.nextInt(6) + 1;
            if (d2 == 6) {
                return 0;
            }
            return d2;
        }
        return d1;
    }

    public void addScore(int turn) {
        if (score + turn > 100) {
            return;
        }
        score += turn;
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
