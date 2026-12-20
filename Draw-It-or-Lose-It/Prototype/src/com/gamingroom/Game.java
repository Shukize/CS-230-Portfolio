package com.gamingroom;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * A simple class to hold information about a game.
 * Refactored to inherit its id and name from the Entity base class.
 * Keeps a list of the teams playing in this game.
 *
 * @author Brian Robinson
 */
public class Game extends Entity {

	// list of teams in this game
	private List<Team> teams = new ArrayList<Team>();

	/**
	 * Constructor with an identifier and name
	 *
	 * @param id   the unique game id
	 * @param name the game name
	 */
	public Game(long id, String name) {
		super(id, name);
	}

	/**
	 * Add a new team to the game, or return the existing team
	 * if that name is already in use (keeps team names unique).
	 *
	 * @param name the team name
	 * @return the team instance (new or existing)
	 */
	public Team addTeam(String name) {

		// a local team instance
		Team team = null;

		// iterator pattern: walk through the teams looking for the name
		Iterator<Team> teamsIterator = teams.iterator();

		while (teamsIterator.hasNext()) {
			Team teamInstance = teamsIterator.next();

			// if the name already exists, use that team instead
			if (teamInstance.getName().equalsIgnoreCase(name)) {
				team = teamInstance;
				break;
			}
		}

		// name wasn't found, so create a new team with the next unique id
		if (team == null) {
			GameService service = GameService.getInstance();
			team = new Team(service.getNextTeamId(), name);
			teams.add(team);
		}

		return team;
	}

	@Override
	public String toString() {
		return "Game [id=" + id + ", name=" + name + "]";
	}
}
