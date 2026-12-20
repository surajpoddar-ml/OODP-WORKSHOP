package week3;

public class EncapsulationAccessDemo {
	static class XXXCompetitor {
		private int competitorID;
		private Name name;
		private String level;
		private String country;
		private double[] scores;

		public XXXCompetitor(int competitorID, Name name, String level, String country, double[] scores) {
			setCompetitorID(competitorID);
			this.name = name;
			setLevel(level);
			this.country = country;
			this.scores = scores;
		}

		public int getCompetitorID() {
			return competitorID;
		}

		public void setCompetitorID(int competitorID) {
			if (competitorID < 0) {
				System.out.println("Invalid competitorID: cannot be negative.");
				return;
			}
			this.competitorID = competitorID;
		}

		public Name getName() {
			return name;
		}

		public void setName(Name name) {
			this.name = name;
		}

		public String getLevel() {
			return level;
		}

		public void setLevel(String level) {
			if (level.equals("Beginner") || level.equals("Intermediate") || level.equals("Advanced")) {
				this.level = level;
			} else {
				System.out.println("Invalid level: must be Beginner, Intermediate, or Advanced.");
			}
		}

		public String getCountry() {
			return country;
		}

		public void setCountry(String country) {
			this.country = country;
		}

		public double getOverallScore() {
			double total = 0;
			for (double s : scores) {
				total += s;
			}
			return total / scores.length;
		}
	}

	public static void main(String[] args) {
		double[] marks = { 78.5, 84.0, 90.5 };
		XXXCompetitor player = new XXXCompetitor(101, new Name("Suraj", "Poddar"), "Beginner", "Nepal", marks);

		System.out.println("ID: " + player.getCompetitorID());
		System.out.println("Name: " + player.getName());
		System.out.println("Level: " + player.getLevel());
		System.out.println("Country: " + player.getCountry());
		System.out.println("Overall Score: " + player.getOverallScore());

		player.setLevel("Intermediate");
		player.setCountry("India");
		player.setLevel("Expert");
		player.setCompetitorID(-5);

		System.out.println("Updated Level: " + player.getLevel());
		System.out.println("Updated Country: " + player.getCountry());
		System.out.println("ID after invalid update: " + player.getCompetitorID());
	}
}
