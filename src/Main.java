import classes.SnakeAndLadderGame;

public class Main {

	public static void main(String[] args) {
		SnakeAndLadderGame game = new SnakeAndLadderGame();
		game.addPlayer("Alice");
        game.addPlayer("Bob");
        game.start();
	}

}
