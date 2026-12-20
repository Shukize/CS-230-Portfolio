package com.gamingroom;

/**
 * Application start-up program
 *
 * @author Brian Robinson
 */
public class ProgramDriver {

	/**
	 * The one-and-only main() method
	 *
	 * @param args command line arguments
	 */
	public static void main(String[] args) {

		// obtain reference to the singleton instance
		GameService service = GameService.getInstance();

		System.out.println("\nAbout to test initializing game data...");

		// initialize with some game data
		Game game1 = service.addGame("Game #1");
		System.out.println(game1);
		Game game2 = service.addGame("Game #2");
		System.out.println(game2);

		// try to add a game with a name that's already used,
		// should return the existing Game #1 instead of a new one
		Game duplicateGame = service.addGame("Game #1");
		System.out.println("Duplicate game name returned: " + duplicateGame);

		// add teams to the first game
		System.out.println("\nAbout to test adding teams...");
		Team team1 = game1.addTeam("Red Team");
		System.out.println(team1);
		Team team2 = game1.addTeam("Blue Team");
		System.out.println(team2);

		// duplicate team name should return the existing Red Team
		Team duplicateTeam = game1.addTeam("Red Team");
		System.out.println("Duplicate team name returned: " + duplicateTeam);

		// add players to the teams
		System.out.println("\nAbout to test adding players...");
		System.out.println(team1.addPlayer("Brian"));
		System.out.println(team1.addPlayer("Alex"));
		System.out.println(team2.addPlayer("Jordan"));

		// duplicate player name should return the existing player
		System.out.println("Duplicate player name returned: " + team1.addPlayer("Brian"));

		// test looking games up by id and by name
		System.out.println("\nAbout to test finding games...");
		System.out.println("Find by id 2: " + service.getGame(2L));
		System.out.println("Find by name \"Game #1\": " + service.getGame("Game #1"));

		// use another class to prove there is only one instance
		SingletonTester tester = new SingletonTester();
		tester.testSingleton();
	}
}
