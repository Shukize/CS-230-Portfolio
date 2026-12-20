package com.gamingroom;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * A singleton service for the game engine
 *
 * <p>
 * SINGLETON PATTERN: The singleton pattern makes sure a class only ever has
 * one instance in memory and gives the whole program one shared way to get
 * to it. In this application, GameService is the one place that keeps track
 * of every active game and hands out the next game id. If more than one
 * GameService could exist, each one would have its own list of games and its
 * own id counter, so two games could end up with the same id or the same
 * name. Making GameService a singleton keeps all of that in one place.
 * </p>
 *
 * <p>
 * The three characteristics of the singleton used here are:
 * <ul>
 * <li>a private static variable that holds the one and only instance</li>
 * <li>a private constructor so no other class can call "new GameService()"</li>
 * <li>a public static getInstance() method that creates the instance the
 * first time it is needed (lazy initialization) and returns that same
 * instance every time after that</li>
 * </ul>
 * </p>
 *
 * <p>
 * ITERATOR PATTERN: The iterator pattern lets us step through every item in
 * a collection one at a time without needing to know how the collection is
 * stored inside. Java's List already gives us an Iterator, so we use it in
 * addGame() and both getGame() methods to check every active game. This is
 * how the application makes sure a new game's name is not already in use
 * before it is created, and how a game can be found by its id or its name.
 * The iterator's hasNext() tells us if there are more games to check, and
 * next() moves to and returns the next game.
 * </p>
 *
 * @author coce@snhu.edu
 */
public class GameService {

	/**
	 * A list of the active games
	 */
	private static List<Game> games = new ArrayList<Game>();

	/*
	 * Holds the next game identifier
	 */
	private static long nextGameId = 1;

	/*
	 * Holds the one and only instance of GameService. It starts as null and
	 * is only created the first time getInstance() is called.
	 */
	private static GameService service;

	/*
	 * Private constructor so no other class can create a GameService with
	 * "new". The only way to get a GameService is through getInstance().
	 */
	private GameService() {
	}

	/**
	 * Returns the single shared instance of GameService, creating it the
	 * first time this method is called.
	 *
	 * @return the one and only GameService instance
	 */
	public static GameService getInstance() {

		// only create the instance if one does not already exist
		if (service == null) {
			service = new GameService();
			System.out.println("New Game Service created.");
		} else {
			System.out.println("Game Service already instantiated.");
		}

		// every caller gets back the same instance
		return service;
	}

	/**
	 * Construct a new game instance
	 *
	 * @param name the unique name of the game
	 * @return the game instance (new or existing)
	 */
	public Game addGame(String name) {

		// a local game instance
		Game game = null;

		// use an iterator to look for an existing game with the same name
		Iterator<Game> gamesIterator = games.iterator();
		while (gamesIterator.hasNext()) {

			// move to the next game in the list
			Game existingGame = gamesIterator.next();

			// if the name is already in use, return the existing instance
			// instead of making a duplicate (case-insensitive check)
			if (existingGame.getName().equalsIgnoreCase(name)) {
				return existingGame;
			}
		}

		// if not found, make a new game instance and add to list of games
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
	 * @param index index position in the list to return
	 * @return requested game instance
	 */
	Game getGame(int index) {
		return games.get(index);
	}

	/**
	 * Returns the game instance with the specified id.
	 *
	 * @param id unique identifier of game to search for
	 * @return requested game instance
	 */
	public Game getGame(long id) {

		// a local game instance
		Game game = null;

		// use an iterator to look for an existing game with the same id
		Iterator<Game> gamesIterator = games.iterator();
		while (gamesIterator.hasNext()) {

			// move to the next game in the list
			Game existingGame = gamesIterator.next();

			// if the id matches, keep that instance and stop searching
			if (existingGame.getId() == id) {
				game = existingGame;
				break;
			}
		}

		// returns the matching game, or null if no game has that id
		return game;
	}

	/**
	 * Returns the game instance with the specified name.
	 *
	 * @param name unique name of game to search for
	 * @return requested game instance
	 */
	public Game getGame(String name) {

		// a local game instance
		Game game = null;

		// use an iterator to look for an existing game with the same name
		Iterator<Game> gamesIterator = games.iterator();
		while (gamesIterator.hasNext()) {

			// move to the next game in the list
			Game existingGame = gamesIterator.next();

			// if the name matches, keep that instance and stop searching
			if (existingGame.getName().equalsIgnoreCase(name)) {
				game = existingGame;
				break;
			}
		}

		// returns the matching game, or null if no game has that name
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
}
