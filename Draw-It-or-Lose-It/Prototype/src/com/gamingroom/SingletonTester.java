package com.gamingroom;

/**
 * A class to test that only one instance of the singleton can exist
 *
 * @author Brian Robinson
 */
public class SingletonTester {

	public void testSingleton() {

		System.out.println("\nAbout to test the singleton...");

		// obtain local reference to the singleton instance
		GameService service = GameService.getInstance();

		// a simple for loop to print the games (should match the ones
		// added in ProgramDriver if there's really only one instance)
		for (int i = 0; i < service.getGameCount(); i++) {
			System.out.println(service.getGame(i));
		}
	}
}
