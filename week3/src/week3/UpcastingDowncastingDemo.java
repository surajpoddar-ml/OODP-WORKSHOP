package week3;

public class UpcastingDowncastingDemo {
	static class XXXCompetitor {
		private int competitorID;
		private Name name;
		protected double[] scores;

		public XXXCompetitor(int competitorID, Name name, double[] scores) {
			this.competitorID = competitorID;
			this.name = name;
			this.scores = scores;
		}

		public int getCompetitorID() {
			return competitorID;
		}

		public Name getName() {
			return name;
		}

		public double getOverallScore() {
			double sum = 0;
			for (double val : scores) {
				sum += val;
			}
			return sum / scores.length;
		}
	}

	static class AdvancedCompetitor extends XXXCompetitor {
		public AdvancedCompetitor(int competitorID, Name name, double[] scores) {
			super(competitorID, name, scores);
		}

		@Override
		public double getOverallScore() {
			return super.getOverallScore() + 5.0;
		}

		public void extraTraining() {
			System.out.println(getName() + " completed extra advanced training.");
		}
	}

	public static void main(String[] args) {
		double[] marks = { 82.0, 88.0, 91.0 };
		XXXCompetitor c = new AdvancedCompetitor(401, new Name("Prakash", "Magar"), marks);

		System.out.println("Overall Score via Upcast Reference: " + c.getOverallScore());

		((AdvancedCompetitor) c).extraTraining();
	}
}
