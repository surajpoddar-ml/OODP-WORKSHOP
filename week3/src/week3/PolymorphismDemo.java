package week3;

public class PolymorphismDemo {
	static class XXXCompetitor {
		private int competitorID;
		private Name name;
		private String level;
		private String country;
		protected double[] scores;

		public XXXCompetitor(int competitorID, Name name, String level, String country, double[] scores) {
			this.competitorID = competitorID;
			this.name = name;
			this.level = level;
			this.country = country;
			this.scores = scores;
		}

		public int getCompetitorID() {
			return competitorID;
		}

		public Name getName() {
			return name;
		}

		public String getLevel() {
			return level;
		}

		public String getCountry() {
			return country;
		}

		public double getOverallScore() {
			double sum = 0;
			for (double val : scores) {
				sum += val;
			}
			return sum / scores.length;
		}

		public double getOverallScore(double[] customScores) {
			double sum = 0;
			for (double val : customScores) {
				sum += val;
			}
			return sum / customScores.length;
		}

		public double getOverallScore(double[] customScores, String compLevel) {
			double avg = getOverallScore(customScores);
			double weight = 1.0;
			if (compLevel.equals("Beginner")) {
				weight = 0.8;
			} else if (compLevel.equals("Intermediate")) {
				weight = 1.0;
			} else if (compLevel.equals("Advanced")) {
				weight = 1.2;
			}
			return avg * weight;
		}
	}

	static class BeginnerCompetitor extends XXXCompetitor {
		public BeginnerCompetitor(int competitorID, Name name, String country, double[] scores) {
			super(competitorID, name, "Beginner", country, scores);
		}

		@Override
		public double getOverallScore() {
			return super.getOverallScore() * 0.85;
		}
	}

	static class IntermediateCompetitor extends XXXCompetitor {
		public IntermediateCompetitor(int competitorID, Name name, String country, double[] scores) {
			super(competitorID, name, "Intermediate", country, scores);
		}

		@Override
		public double getOverallScore() {
			return super.getOverallScore() * 1.0;
		}
	}

	static class AdvancedCompetitor extends XXXCompetitor {
		public AdvancedCompetitor(int competitorID, Name name, String country, double[] scores) {
			super(competitorID, name, "Advanced", country, scores);
		}

		@Override
		public double getOverallScore() {
			double highest = scores[0];
			for (double val : scores) {
				if (val > highest) {
					highest = val;
				}
			}
			return (super.getOverallScore() + highest) / 2.0;
		}
	}

	public static void main(String[] args) {
		double[] roundScores = { 70.0, 80.0, 90.0 };

		XXXCompetitor beg = new BeginnerCompetitor(201, new Name("Nabin", "Karki"), "Nepal", roundScores);
		XXXCompetitor inter = new IntermediateCompetitor(202, new Name("Sita", "Rai"), "Nepal", roundScores);
		XXXCompetitor c = new AdvancedCompetitor(203, new Name("Kiran", "Bhatta"), "Nepal", roundScores);

		System.out.println("Beginner Score: " + beg.getOverallScore());
		System.out.println("Intermediate Score: " + inter.getOverallScore());
		System.out.println("Advanced Score (Runtime Polymorphism): " + c.getOverallScore());

		System.out.println("Overloaded Average: " + c.getOverallScore(roundScores));
		System.out.println("Overloaded Weighted Average: " + c.getOverallScore(roundScores, c.getLevel()));
	}
}
