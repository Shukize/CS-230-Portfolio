package com.gamingroom;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * A simple class to hold information about a team.
 * Inherits its id and name from the Entity base class and
 * keeps a list of the players on the team.
 *
 * @author Brian Robinson
 */
public class Team extends Entity {

	// list of players assigned to this team
	private List<Player> players = new ArrayList<Player>();

	/**
	 * Constructor with an identifier and name
	 *
	 * @param id   the unique team id
	 * @param name the team name
	 */
	public Team(long id, String name) {
		super(id, name);
	}

	/**
	 * Add a new player to the team, or return the existing player
	 * if that name is already taken (keeps player names unique).
	 *
	 * @param name the player's name
	 * @return the player instance (new or existing)
	 */
	public Player addPlayer(String name) {

		// a local player instance
		Player player = null;

		// iterator pattern: walk through the players looking for the name
		Iterator<Player> playersIterator = players.iterator();

		while (playersIterator.hasNext()) {
			Player playerInstance = playersIterator.next();

			// if the name already exists, use that player instead
			if (playerInstance.getName().equalsIgnoreCase(name)) {
				player = playerInstance;
				break;
			}
		}

		// name wasn't found, so create a new player with the next unique id
		if (player == null) {
			GameService service = GameService.getInstance();
			player = new Player(service.getNextPlayerId(), name);
			players.add(player);
		}

		return player;
	}

	@Override
	public String toString() {
		return "Team [id=" + id + ", name=" + name + "]";
	}
}
