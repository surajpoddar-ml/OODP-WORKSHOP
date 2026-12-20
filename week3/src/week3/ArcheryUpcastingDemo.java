package week3;

public class ArcheryUpcastingDemo {
	static class Competitor {
		protected String playerName;
		protected double score;

		public Competitor(String playerName, double score) {
			this.playerName = playerName;
			this.score = score;
		}

		public double getOverallScore() {
			return score;
		}
	}

	static class ArcheryCompetitor extends Competitor {
		private int bullseyes;

		public ArcheryCompetitor(String playerName, double score, int bullseyes) {
			super(playerName, score);
			this.bullseyes = bullseyes;
		}

		@Override
		public double getOverallScore() {
			return score + (bullseyes * 2.5);
		}

		public void shootArrow() {
			System.out.println(playerName + " hit " + bullseyes + " bullseyes.");
		}
	}

	public static void main(String[] args) {
		Competitor upcastRef = new ArcheryCompetitor("Anisha", 85.0, 4);
		System.out.println("Overall Score: " + upcastRef.getOverallScore());
	}
}
