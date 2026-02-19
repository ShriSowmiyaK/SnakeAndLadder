package models;

public class Player {
	private String playerName;
	private int pos;
	public Player(String playerName)
	{
		this.playerName = playerName;
	}
	public String getPlayerName() {
		return playerName;
	}
	public int getPos() {
		return pos;
	}
	public void setPos(int pos) {
		this.pos = pos;
	}
	
}
