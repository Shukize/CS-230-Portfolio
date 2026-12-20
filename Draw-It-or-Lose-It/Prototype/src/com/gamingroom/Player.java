package com.gamingroom;

/**
 * A simple class to hold information about a player.
 * Inherits its id and name from the Entity base class.
 *
 * @author Brian Robinson
 */
public class Player extends Entity {

	/**
	 * Constructor with an identifier and name
	 *
	 * @param id   the unique player id
	 * @param name the player's name
	 */
	public Player(long id, String name) {
		super(id, name);
	}

	@Override
	public String toString() {
		return "Player [id=" + id + ", name=" + name + "]";
	}
}
