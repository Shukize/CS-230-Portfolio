package com.gamingroom;

/**
 * Base class for every object in the game (Game, Team, and Player).
 * Holds the common id and name so the child classes don't have to
 * repeat the same code over and over.
 *
 * @author Brian Robinson
 */
public class Entity {

	// unique identifier and name shared by every entity
	protected long id;
	protected String name;

	/**
	 * Hide the default constructor so an entity can't be made
	 * without an id and a name.
	 */
	protected Entity() {
	}

	/**
	 * Constructor with an identifier and name
	 *
	 * @param id   the unique identifier
	 * @param name the name of the entity
	 */
	public Entity(long id, String name) {
		this();
		this.id = id;
		this.name = name;
	}

	/**
	 * @return the id
	 */
	public long getId() {
		return id;
	}

	/**
	 * @return the name
	 */
	public String getName() {
		return name;
	}

	@Override
	public String toString() {
		return "Entity [id=" + id + ", name=" + name + "]";
	}
}
