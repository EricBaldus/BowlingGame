public class BowlingGame {

    private final int[] knockedPins = new int[21];
    private int roll = 0;

    public void roll(int pins) {

        knockedPins[roll] = pins;
        roll++;
    }

    public int score() {

        int score = 0;
        int currentRoll = 0;

        for (int i = 0; i < 10; i++) {

            if (isStrike(currentRoll)) {

                score += 10 + knockedPins[currentRoll + 1] + knockedPins[currentRoll + 2];
                currentRoll += 1;
            }

            else if (isSpare(currentRoll)) {

                score += 10 + knockedPins[currentRoll + 2];
                currentRoll += 2;
            }

            else {

                score += knockedPins[currentRoll] + knockedPins[currentRoll + 1];
                currentRoll += 2;
            }
        }
        return score;
    }

    public boolean isStrike(int currentRoll) {

        return knockedPins[currentRoll] == 10;
    }

    public boolean isSpare(int currentRoll) {

        return knockedPins[currentRoll] + knockedPins[currentRoll + 1] == 10;
    }
}
