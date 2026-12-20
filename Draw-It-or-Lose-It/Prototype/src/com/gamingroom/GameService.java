package com.gamingroom;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * A singleton service for the game engine.
 * Only one instance of this class can exist in memory, and it hands out
 * the unique ids for every game, team, and player.
 *
 * <p>
 * SINGLETON PATTERN: The purpose of the singleton pattern here is to make
 * sure there is only ever one GameService in memory. Since this service
 * keeps the list of games and hands out the next game, team, and player
 * ids, having two of them could create duplicate ids or two separate game
 * lists that don't know about each other. The main characteristics are a
 * private constructor (so no other class can call "new GameService()"), a
 * private static variable that holds the one instance, and a public static
 * getInstance() method that creates the instance the first time it's
 * called and returns that same instance every time after.
 * </p>
 *
 * <p>
 * ITERATOR PATTERN: The iterator pattern is used to go through the list of
 * games (and the team and player lists) one at a time without needing to
 * know how the list is stored. In this application it's used to check if a
 * name is already in use before creating a new game, team, or player, so
 * there are no duplicates, and to find a game by its id or name. Java's
 * built-in Iterator gives us hasNext() to see if there's another item and
 * next() to grab it, so we don't have to build our own.
 * </p>
 *
 * @author Brian Robinson
 */
public class GameService {

	/**
	 * A list of the active games
	 */
	private static List<Game> games = new ArrayList<Game>();

	/*
	 * Holds the next game, team, and player identifier. These are static
	 * so every id stays unique no matter where it gets requested from.
	 */
	private static long nextGameId = 1;
	private static long nextTeamId = 1;
	private static long nextPlayerId = 1;

	// the one and only instance of the service (singleton pattern)
	private static GameService service;

	/**
	 * Private constructor so no other class can use "new GameService()".
	 * The only way to get the service is through getInstance().
	 */
	private GameService() {
	}

	/**
	 * Singleton pattern: create the instance the first time it's asked
	 * for, then keep returning that same instance after that.
	 *
	 * @return the single GameService instance
	 */
	public static GameService getInstance() {
		if (service == null) {
			service = new GameService();
			System.out.println("New Game Service created.");
		} else {
			System.out.println("Game Service already instantiated.");
		}
		return service;
	}

	/**
	 * Construct a new game instance, or return the existing game if
	 * that name is already in use (keeps game names unique).
	 *
	 * @param name the unique name of the game
	 * @return the game instance (new or existing)
	 */
	public Game addGame(String name) {

		// a local game instance
		Game game = null;

		// iterator pattern: look for an existing game with the same name
		Iterator<Game> gamesIterator = games.iterator();

		while (gamesIterator.hasNext()) {
			Game gameInstance = gamesIterator.next();

			// if found, use that game instead of making a new one
			if (gameInstance.getName().equalsIgnoreCase(name)) {
				game = gameInstance;
				break;
			}
		}

		// if not found, make a new game instance and add it to the list
		if (game == null) {
			game = new Game(nextGameId++, name);
			games.add(game);
		}

		// return the new/existing game instance to the caller
		return game;
	}

	/**
	 * Returns the game instance at the specified index.
	 * <p>
	 * Scope is package/local for testing purposes.
	 * </p>
	 *
	 * @param index index position in the list to return
	 * @return requested game instance
	 */
	Game getGame(int index) {
		return games.get(index);
	}

	/**
	 * Returns the game instance with the specified id.
	 *
	 * @param id unique identifier of the game to search for
	 * @return requested game instance, or null if not found
	 */
	public Game getGame(long id) {

		// a local game instance
		Game game = null;

		// iterator pattern: look for a game with a matching id
		Iterator<Game> gamesIterator = games.iterator();

		while (gamesIterator.hasNext()) {
			Game gameInstance = gamesIterator.next();

			if (gameInstance.getId() == id) {
				game = gameInstance;
				break;
			}
		}

		return game;
	}

	/**
	 * Returns the game instance with the specified name.
	 *
	 * @param name unique name of the game to search for
	 * @return requested game instance, or null if not found
	 */
	public Game getGame(String name) {

		// a local game instance
		Game game = null;

		// iterator pattern: look for a game with a matching name
		Iterator<Game> gamesIterator = games.iterator();

		while (gamesIterator.hasNext()) {
			Game gameInstance = gamesIterator.next();

			if (gameInstance.getName().equalsIgnoreCase(name)) {
				game = gameInstance;
				break;
			}
		}

		return game;
	}

	/**
	 * Returns the number of games currently active
	 *
	 * @return the number of games currently active
	 */
	public int getGameCount() {
		return games.size();
	}

	/**
	 * Hands out the next unique player id, then bumps the counter
	 *
	 * @return the next player id
	 */
	public long getNextPlayerId() {
		return nextPlayerId++;
	}

	/**
	 * Hands out the next unique team id, then bumps the counter
	 *
	 * @return the next team id
	 */
	public long getNextTeamId() {
		return nextTeamId++;
	}
}
