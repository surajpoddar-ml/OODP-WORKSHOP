package week3;

import java.util.ArrayList;

public class CompetitorListDemo {
	static class Competitor {
		protected int competitorID;
		protected Name name;
		protected String country;

		public Competitor(int competitorID, Name name, String country) {
			this.competitorID = competitorID;
			this.name = name;
			this.country = country;
		}

		public String getFullDetails() {
			return "ID: " + competitorID + ", Name: " + name + ", Country: " + country;
		}
	}

	static class ArcheryCompetitor extends Competitor {
		private int arrowsShot;

		public ArcheryCompetitor(int competitorID, Name name, String country, int arrowsShot) {
			super(competitorID, name, country);
			this.arrowsShot = arrowsShot;
		}

		@Override
		public String getFullDetails() {
			return super.getFullDetails() + ", Sport: Archery, Arrows: " + arrowsShot;
		}

		public void inspectBow() {
			System.out.println(name + " is inspecting the recurve bow.");
		}
	}

	static class EsportsCompetitor extends Competitor {
		private String gameTitle;

		public EsportsCompetitor(int competitorID, Name name, String country, String gameTitle) {
			super(competitorID, name, country);
			this.gameTitle = gameTitle;
		}

		@Override
		public String getFullDetails() {
			return super.getFullDetails() + ", Sport: Esports, Game: " + gameTitle;
		}

		public String getGamePlayed() {
			return gameTitle;
		}
	}

	static class ShootingCompetitor extends Competitor {
		private double rangeMeters;

		public ShootingCompetitor(int competitorID, Name name, String country, double rangeMeters) {
			super(competitorID, name, country);
			this.rangeMeters = rangeMeters;
		}

		@Override
		public String getFullDetails() {
			return super.getFullDetails() + ", Sport: Shooting, Range: " + rangeMeters + "m";
		}

		public void calibrateSight() {
			System.out.println(name + " calibrated scope for " + rangeMeters + "m.");
		}
	}

	public static void main(String[] args) {
		Competitor archerOne = new ArcheryCompetitor(501, new Name("Manish", "Tamang"), "Nepal", 30);
		Competitor gamerOne = new EsportsCompetitor(502, new Name("Rajan", "Kc"), "Nepal", "Valorant");
		Competitor shooterOne = new ShootingCompetitor(503, new Name("Deepa", "Gurung"), "Nepal", 50.0);

		ArrayList<Competitor> rosterList = new ArrayList<>();
		rosterList.add(archerOne);
		rosterList.add(gamerOne);
		rosterList.add(shooterOne);

		for (Competitor item : rosterList) {
			System.out.println(item.getFullDetails());

			if (item instanceof ArcheryCompetitor) {
				((ArcheryCompetitor) item).inspectBow();
			} else if (item instanceof EsportsCompetitor) {
				System.out.println("Game Played: " + ((EsportsCompetitor) item).getGamePlayed());
			} else if (item instanceof ShootingCompetitor) {
				((ShootingCompetitor) item).calibrateSight();
			}
			System.out.println();
		}
	}
}
