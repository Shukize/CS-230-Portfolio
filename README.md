# CS 230 – The Gaming Room: Draw It or Lose It

**Brian Robinson** · SNHU CS 230: Operating Platforms

This repository holds my work for CS 230. The main piece is the software design document I wrote for The Gaming Room, and the rest is the Java code and the smaller assignments I did along the way.

## Final submission

- [CS_230_Project_Three_Software_Design_Brian_Robinson.docx](CS_230_Project_Three_Software_Design_Brian_Robinson.docx) - completed software design document (version 1.2)

## Everything else in this repo

| Folder | What's in it |
|--------|--------------|
| [`Draw-It-or-Lose-It/Prototype`](Draw-It-or-Lose-It/Prototype) | The finished Java prototype for The Gaming Room (Eclipse project): singleton `GameService`, an iterator for the unique-name checks, and `Entity` as the base class for `Game`, `Team`, and `Player`. Includes the UML class diagram. |
| [`Draw-It-or-Lose-It/Project-One-Milestone`](Draw-It-or-Lose-It/Project-One-Milestone) | The Module Two milestone version of the same code (before `Entity` was added) with its UML diagram. |
| [`Draw-It-or-Lose-It/Software-Design-Document-Earlier-Versions`](Draw-It-or-Lose-It/Software-Design-Document-Earlier-Versions) | Version 1.0 and 1.1 of the design document, so you can see how it grew. |
| [`Module-One-UML-Class-Diagram`](Module-One-UML-Class-Diagram) | Module One: a UML class diagram write-up plus the `Vehicle` / `TwoWheeled` / `Bicycle` inheritance code it's based on. |
| [`Module-Two-Chat-Away-Design`](Module-Two-Chat-Away-Design) | Module Two: a software design document for a different client, Chat Away, for a mobile app. |
| [`Module-Four-Journal`](Module-Four-Journal) | Module Four journal on the client-server pattern, plus `gameauth-server`, the Dropwizard REST service with Basic Authentication and role-based access. |
| [`Module-Six-Memory-and-Storage`](Module-Six-Memory-and-Storage) | Module Six: memory and storage management for Draw It or Lose It. |

### Running the prototype

Open `Draw-It-or-Lose-It/Prototype` in Eclipse (or any Java 8+ setup) and run `com.gamingroom.ProgramDriver`. From a terminal:

```
cd Draw-It-or-Lose-It/Prototype
javac -d bin src/com/gamingroom/*.java
java -cp bin com.gamingroom.ProgramDriver
```

It adds some games, teams, and players, tries a few duplicate names to show they get rejected, and then proves there's only one `GameService`.

### Running gameauth-server

It needs Maven and Java. In `Module-Four-Journal/gameauth-server`, run `mvn clean install`, then `java -jar target/gameauth-0.0.1-SNAPSHOT.jar server config.yml`. The health check is at `http://localhost:8081/healthcheck`.

## Reflection

The Gaming Room was the client. They had an Android-only game called Draw It or Lose It and wanted to grow it into a web-based version that could run on multiple platforms. The game has teams of players guessing what's being drawn in timed rounds, so the requirements were things like supporting multiple teams with multiple players each, making sure game, team, and player names are unique, and keeping only one instance of the game service running in memory at a time. I think I did best at turning those requirements into a clear design: the domain model, using the singleton pattern for the game service, using an iterator to check for duplicate names, and comparing Linux, Windows, macOS, and mobile platforms so the client could see why I recommended Linux. Working through the design document first helped a lot when I got to the code, because I already knew how the classes connected and why each pattern was there, so I wasn't guessing while I wrote it. If I could revise one part, it would be the Distributed Systems and Networks recommendation. I'd go further on running the game across multiple cloud servers, since the singleton and the in-memory name checks only work inside one server, so I'd move the unique name checks into the database and explain exactly how players on different servers stay in sync during a timed round.

To understand the user's needs, I started with what the players actually experience and worked backward. Players on different devices need to join the same game and not run into duplicate names or out-of-sync rounds, so those became hard requirements in the design instead of something to fix later. Thinking about the user matters because software can be technically right and still fail if it doesn't fit how people use it, and fixing that after it's built costs way more than designing for it up front. My approach was to break the problem into requirements, model the pieces with UML, pick design patterns that fit the constraints, and then evaluate platforms against what the client actually needed instead of what was popular. In the future I'd keep that same process and add some earlier prototyping and load testing, so I could check things like scaling and cost before locking in a recommendation.
