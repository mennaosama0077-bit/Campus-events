# Campus Event Management System

**CSE336s Software Design Patterns, Fall 2026**

**Ain Shams University, Faculty of Engineering**

## Team 21

| Name | Student ID | Assigned contribution |
| --- | --- | --- |
| Ahmed Moataz | 2301040 | Integration and demo verification |
| Menna Osama | 2300515 | Registration management (Strategy, Observer) |
| Sama Gamal | 2300371 | Event management (MVC, State) |
| Malak Mamdoh | 2300428 | Participant management (Command, Facade) |

## Assigned scenario

A university needs to manage campus events with limited seats. This Java console application supports event and participant management, registration and cancellation, eligibility policies, waiting lists, and an activity log. When a registration is cancelled while registration is open, the service can promote the earliest eligible person from the waiting list.

The demonstration uses **AI Workshop (`E001`)**, dated **2026-12-20**, with **two seats**. The workshop and sample participants load at startup.

| ID | Sample participant | Type |
| --- | --- | --- |
| `P001` | Ahmed | Student |
| `P002` | Sara | Student |
| `P003` | Omar | Staff |
| `P004` | Nour | Student |

## Java version and run instructions

Use **JDK 17 or newer**. The project targets Java 17 and uses only the Java standard library. Records exist in memory for the current session and reset when the program restarts.

Clone the repository and open its root directory:

```text
git clone https://github.com/mennaosama0077-bit/Campus-events.git
cd Campus-events
```

**Windows PowerShell**

```powershell
New-Item -ItemType Directory -Path out -Force | Out-Null
$sources = Get-ChildItem -Path src -Recurse -Filter *.java
javac --release 17 -d out $sources.FullName
java -cp out main.Main
```

**macOS or Linux**

```sh
mkdir -p out
find src -name '*.java' -exec javac --release 17 -d out {} +
java -cp out main.Main
```

In an IDE, set `src` as the source root and run `main.Main`. Choose **0** to exit the console application.

## Exact demonstration sequence

Start a fresh run. Each value in the **Console input** column is entered on its own line, from left to right.

| Step | Console input | Observed result |
| ---: | --- | --- |
| 1 | `4`, `E001` | AI Workshop is `OPEN` with two available seats. |
| 2 | `11`, `E001`, `2` | Selects the student-only policy. |
| 3 | `7`, `P003`, `E001` | Rejects Omar, who is staff. |
| 4 | `7`, `P001`, `E001` | Registers Ahmed and prints a notification. |
| 5 | `4`, `E001` | The workshop is `OPEN` with one available seat. |
| 6 | `11`, `E001`, `1` | Switches to the open policy. |
| 7 | `7`, `P003`, `E001` | Registers Omar and prints a notification. |
| 8 | `4`, `E001` | The workshop is `FULL` with no available seats. |
| 9 | `7`, `P004`, `E001` | Waitlists Nour and prints a notification. |
| 10 | `9`, `E001` | Only Nour is on the waiting list. |
| 11 | `7`, `P001`, `E001` | Rejects Ahmed's duplicate registration. |
| 12 | `7`, `P004`, `E001` | Rejects Nour's duplicate waiting-list entry. |
| 13 | `8`, `P001`, `E001` | Cancels Ahmed's registration and promotes Nour. Both changes print notifications. |
| 14 | `10`, `E001` | Only Omar and Nour are registered. |
| 15 | `9`, `E001` | The waiting list is empty. |
| 16 | `14` | Shows exactly five successful activity entries in the order below. |
| 17 | `12`, `E001` | Closes registration. |
| 18 | `7`, `P002`, `E001` | Rejects Sara because registration is closed. |
| 19 | `8`, `P002`, `E001` | Rejects cancellation because Sara is not registered. |
| 20 | `4`, `E001` | The workshop remains `CLOSED` with no available seats. |
| 21 | `14` | Shows the same five activity entries. The rejected operations added none. |
| 22 | `0` | Prints `Goodbye!` and exits. |

The five activity entries, in order, are `REGISTERED` (Ahmed), `REGISTERED` (Omar), `WAITLISTED` (Nour), `CANCELLED` (Ahmed), and `PROMOTED` (Nour).

## Design patterns in the demo

| Pattern | Implementation | Where to see it |
| --- | --- | --- |
| MVC | `ConsoleView` handles input and output. `EventController` handles menu actions. Domain objects and services hold the data and rules. | Steps 1 and 14–16 display event, participant, and activity data. |
| Strategy | `Event` holds a `RegistrationPolicy`. `RegistrationService` checks it for registration and promotion. | Steps 2–7 show the same staff participant rejected under student-only registration and accepted under open registration. |
| Observer | `RegistrationService` publishes `RegistrationChange` to `NotificationService` and `ActivityLogger`. | Steps 4, 7, 9, and 13 produce five notifications. Steps 16 and 21 show five log entries. |
| State | `OpenState`, `FullState`, and `ClosedState` determine how registration behaves. | Steps 5, 8–9, and 17–20 show an available seat, waitlisting when full, and rejection when closed. |
| Command | `EventController` calls `Command.execute()` for create, register, cancel, and close actions. The commands delegate to `CampusEventFacade`. | The demo invokes `RegisterCommand`, `CancelCommand`, and `CloseEventCommand`. Menu option 1 invokes `CreateEventCommand`. |
| Facade | `CampusEventFacade` coordinates the event, participant, registration, and logging services. | Registration and cancellation pass IDs to the facade, which resolves the records before delegating to `RegistrationService`. |

## UML diagrams

| Diagram | PNG | PlantUML source |
| --- | --- | --- |
| Whole system | [Image](CampusEvents-UML-Diagrams/01-Whole-System-Class-Diagram.png) | [Source](CampusEvents-UML-Diagrams/01-Whole-System-Class-Diagram.puml) |
| MVC | [Image](CampusEvents-UML-Diagrams/02-MVC.png) | [Source](CampusEvents-UML-Diagrams/02-MVC.puml) |
| Strategy | [Image](CampusEvents-UML-Diagrams/03-Strategy.png) | [Source](CampusEvents-UML-Diagrams/03-Strategy.puml) |
| Observer | [Image](CampusEvents-UML-Diagrams/04-Observer.png) | [Source](CampusEvents-UML-Diagrams/04-Observer.puml) |
| State | [Image](CampusEvents-UML-Diagrams/05-State.png) | [Source](CampusEvents-UML-Diagrams/05-State.puml) |
| Command | [Image](CampusEvents-UML-Diagrams/06-Command.png) | [Source](CampusEvents-UML-Diagrams/06-Command.puml) |
| Facade | [Image](CampusEvents-UML-Diagrams/07-Facade.png) | [Source](CampusEvents-UML-Diagrams/07-Facade.puml) |
| Event lifecycle | [Image](CampusEvents-StateDiagram.png) | [Source](CampusEvents-StateDiagram.puml) |
