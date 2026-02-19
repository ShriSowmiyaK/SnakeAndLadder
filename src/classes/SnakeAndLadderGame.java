package classes;

import java.util.ArrayList;
import java.util.List;

import Handlers.LadderHandler;
import Handlers.SnakeHandler;
import Handlers.SquareHandler;
import models.Dice;
import models.Player;

public class SnakeAndLadderGame {
	
	private final List<Player> players = new ArrayList<>();
    private final Dice dice = new Dice();
    private final Handler chain;
	
	//snake->ladder->normal square
	public SnakeAndLadderGame()
	{
		SnakeHandler snake = new SnakeHandler();
		LadderHandler ladder = new LadderHandler();
		SquareHandler square = new SquareHandler();
		snake.setNext(ladder);
		ladder.setNext(square);
		this.chain = snake;
	}
	
	public void addPlayer(String name) {
        this.players.add(new Player(name));
    }
	
	public void start() {
        boolean winnerFound = false;
        while (!winnerFound) {
            for (Player player : this.players) {
                int roll = this.dice.roll();
                int nextPos = player.getPos() + roll;

                if (nextPos <= 100) {
                    nextPos = this.chain.handle(nextPos);
                    player.setPos(nextPos);
                }

                System.out.println(player.getPlayerName() + " rolled a " + roll + " and is now on " + player.getPos());

                if (player.getPos() == 100) {
                    System.out.println("🎉 " + player.getPlayerName() + " WINS!");
                    winnerFound = true;
                    break;
                }
            }
        }
    }
}
