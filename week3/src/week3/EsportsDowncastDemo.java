package week3;

public class EsportsDowncastDemo {
	static class Competitor {
		protected String playerName;

		public Competitor(String playerName) {
			this.playerName = playerName;
		}
	}

	static class EsportsCompetitor extends Competitor {
		private String gamePlayed;

		public EsportsCompetitor(String playerName, String gamePlayed) {
			super(playerName);
			this.gamePlayed = gamePlayed;
		}

		public String getGamePlayed() {
			return gamePlayed;
		}
	}

	public static void main(String[] args) {
		Competitor upcastGamer = new EsportsCompetitor("Suman", "Counter-Strike 2");

		if (upcastGamer instanceof EsportsCompetitor) {
			EsportsCompetitor proPlayer = (EsportsCompetitor) upcastGamer;
			System.out.println("Player: " + proPlayer.playerName);
			System.out.println("Game Played: " + proPlayer.getGamePlayed());
		}
	}
}
