package week3;

public class ClassCastExceptionDemo {
	static class Competitor {
		protected String playerName;

		public Competitor(String playerName) {
			this.playerName = playerName;
		}
	}

	static class ArcheryCompetitor extends Competitor {
		public ArcheryCompetitor(String playerName) {
			super(playerName);
		}
	}

	static class EsportsCompetitor extends Competitor {
		public EsportsCompetitor(String playerName) {
			super(playerName);
		}

		public String getGamePlayed() {
			return "Dota 2";
		}
	}

	public static void main(String[] args) {
		Competitor badCastRef = new ArcheryCompetitor("Kamal");

		try {
			EsportsCompetitor wrongCast = (EsportsCompetitor) badCastRef;
			System.out.println(wrongCast.getGamePlayed());
		} catch (ClassCastException e) {
			System.out.println("Caught ClassCastException: Cannot cast ArcheryCompetitor to EsportsCompetitor.");
		}
	}
}
