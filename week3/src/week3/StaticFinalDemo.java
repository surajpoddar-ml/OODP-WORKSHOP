package week3;

public class StaticFinalDemo {
	static class XXXCompetitor {
		final int competitorID;
		static int totalCompetitors = 0;
		private Name name;

		public XXXCompetitor(int competitorID, Name name) {
			this.competitorID = competitorID;
			this.name = name;
			totalCompetitors++;
		}

		public int getCompetitorID() {
			return competitorID;
		}

		public Name getName() {
			return name;
		}
	}

	static class CompetitionRules {
		final void displayRules() {
			System.out.println("Rule 1: Respect all competitors.");
			System.out.println("Rule 2: Follow fair play guidelines.");
		}
	}

	static class NationalRules extends CompetitionRules {
		void showLocalNote() {
			System.out.println("National round starts at 9 AM.");
		}
	}

	public static void main(String[] args) {
		XXXCompetitor member = new XXXCompetitor(301, new Name("Bikash", "Adhikari"));
		System.out.println("Competitor ID: " + member.getCompetitorID());
		System.out.println("Name: " + member.getName());
		System.out.println("Total Competitors: " + XXXCompetitor.totalCompetitors);

		NationalRules ruleBook = new NationalRules();
		ruleBook.displayRules();
		ruleBook.showLocalNote();
	}
}
