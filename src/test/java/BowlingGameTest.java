import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BowlingGameTest {
    @Test
    public void scoreAllGutterBalls() {
        var game = new BowlingGame();

        int pins = 0;
        for (int i = 0; i < 20; i++) {
            game.roll(pins);
        }

        assertEquals(pins, game.score());
    }

    @Test
    public void scoreAllSinglePin() {
        var game = new BowlingGame();

        int pins = 1;
        for (int i = 0; i < 20; i++) {
            game.roll(pins);
        }

        assertEquals(20, game.score());
    }

    @Test
    public void scoreAllOpenFrames() {
        var game = new BowlingGame();

        game.roll(3);
        game.roll(6);

        for (int i = 0; i < 18; i++) {
            game.roll(0);
        }

        assertEquals(9, game.score());
    }

    @Test
    public void getScoreWithSpares() {

        var game = new BowlingGame();
        game.roll(4);
        game.roll(6);
        game.roll(3);
        assertEquals(16, game.score());

        var game1 = new BowlingGame();
        game1.roll(4);
        game1.roll(6);
        game1.roll(3); //16
        game1.roll(7); //16 + 7 + next roll (2) = 25
        game1.roll(2); //25 + 2 = 27
        assertEquals(27, game1.score());
    }

    @Test
    public void getScoresWithStrikes() {
        var game = new BowlingGame();
        game.roll(4); //4
        game.roll(3); //4 + 3 = 7
        game.roll(10); // 7 + 10 + next two rolls (6 + 2) = 25
        game.roll(6); //25 + 6 = 31
        game.roll(2); //31 + 2 = 33
        assertEquals(33, game.score());

        var game1 = new BowlingGame();
        game1.roll(4); //4
        game1.roll(3); //4 + 3 = 7
        game1.roll(10); // 7 + 10 + next two rolls (6 + 2) = 25
        game1.roll(6); //25 + 6 = 31
        game1.roll(2); //31 + 2 = 33
        game1.roll(10); //33 + 10 = 43 + 7 + 2 = 52
        game1.roll(7); //52 + 7 = 59
        game1.roll(2); //59 + 2 = 61
        assertEquals(61, game1.score());
    }

    @Test
    public void scoreBack2BackStrikes() {
        var game = new BowlingGame();
        game.roll(4); //4
        game.roll(3); //4 + 3 = 7
        game.roll(10); // 7 + 10 + next two rolls (10 + 2) = 29
        game.roll(10); //29 + 10 + 2 + 7 = 48
        game.roll(2); //48 + 2 = 50
        game.roll(7); //50 + 7 = 57
        assertEquals(57, game.score());
    }

    @Test
    public void scorePerfectGame() {

        var game = new BowlingGame();
        for (int i = 0; i < 12; i++) {
            game.roll(10);
        };
        assertEquals(300, game.score());
    }
}
