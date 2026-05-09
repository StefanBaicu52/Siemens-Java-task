# Train Ticketing System

A command-line Java application for managing train bookings, routes and schedules. Built with plain Java 17, no frameworks.

## Architecture

```
domain/      - core entities: Station, Train, Route, Schedule, Booking, Journey
repository/  - in-memory storage, all implement IRepository<T, ID>
service/     - business logic
exception/   - custom exceptions
ui/          - interactive console menu
```

Dependencies are wired manually through constructors in `Main.java`. No IoC container.

## How I implemented it

**Repository pattern** - `IRepository<T, ID>` defines the contract for data access. Each entity has its own repository backed by a `LinkedHashMap` to preserve insertion order.

**Dependency Injection** - every service receives its dependencies through the constructor. `Main.java` wires everything together.

**Separation of concerns** - `EmailService` handles only notifications. `BookingService` handles only booking logic. If real SMTP email is needed later, only `EmailService` needs to change.

**Routing** - `JourneyService` first looks for direct connections, then for routes with one transfer. For transfers it checks that the second train departs after the first one arrives.

## How to run

```bash
# Compile
find src/main/java -name "*.java" > sources.txt
javac --release 17 -d target/classes @sources.txt

# Run
java -cp target/classes com.trainticket.Main
```

Or with Maven:
```bash
mvn package -DskipTests
java -jar target/train-ticketing.jar
```

## Pre-loaded data

| Station ID | Name | City |
|---|---|---|
| BUC | Bucharest Nord | Bucharest |
| PLO | Ploiesti Sud | Ploiesti |
| BRA | Brasov | Brasov |
| SIN | Sinaia | Sinaia |
| CLJ | Cluj-Napoca | Cluj-Napoca |
| DEJ | Dej | Dej |
| BIS | Bistrita | Bistrita |

| Train ID | Name | Seats |
|---|---|---|
| IR1535 | Intercity Carpati | 120 |
| R4021 | Regio Prahova | 80 |
| IC531 | Intercity Transilvania | 150 |

Routes: Bucharest→Ploiesti→Brasov, Brasov→Sinaia, Brasov→Cluj-Napoca, Cluj-Napoca→Dej→Bistrita

## Examples

### Find a direct journey

```
> 1 (Customer portal)
> 1 (Find journeys)

From: Bucharest Nord
To: Brasov

Found 2 journey(s):

[1] Bucharest Nord -> Brasov (Direct)
  Intercity Carpati      | Bucharest Nord     -> Brasov             | 07:00 -> 09:30

[2] Bucharest Nord -> Brasov (Direct)
  Intercity Carpati      | Bucharest Nord     -> Brasov             | 14:00 -> 16:30
```

### Find a journey with transfer

```
From: Bucharest Nord
To: Cluj-Napoca

Found 1 journey(s):

[1] Bucharest Nord -> Cluj-Napoca (Transfer required)
  Intercity Carpati      | Bucharest Nord     -> Brasov             | 07:00 -> 09:30
  Intercity Carpati      | Brasov             -> Cluj-Napoca        | 10:30 -> 14:00
```

### No route found

```
From: Cluj-Napoca
To: Bucharest Nord

Error: No route found between 'Cluj-Napoca' and 'Bucharest Nord'.
```

### Book tickets

```
> 2 (Book tickets)

Schedule ID: SCH001
Your name  : Ion Popescu
Your email : ion@example.com
Tickets    : 2

--- EMAIL TO: ion@example.com ---
Subject: Booking Confirmed - Ref#3F2A1B4C
Dear Ion Popescu,
Train  : Intercity Carpati
Route  : Bucharest - Brasov
Departs: 07:00
Tickets: 2
Ref#   : 3F2A1B4C
---

Booking confirmed! Ref#3F2A1B4C
```

### Overbooking prevented

```
Tickets: 200

Error: Cannot book 200 ticket(s), only 120 available.
```

### Admin - add a train

```
> 2 (Admin portal)
Password: admin123

> 1 (Manage trains)
> 2 (Add)

ID   : TGV01
Name : TGV Express
Seats: 200

TGV Express [TGV01] - 200 seats
```

### Admin - add a route with stations

```
> 2 (Manage routes & stations)
> 2 (Add route)

ID  : R5
Name: Bucharest - Constanta
```

```
> 4 (Add station to route)

Route ID  : R5
Station ID: BUC
Done.
```

### Admin - view bookings for a train

```
> 4 (View bookings)
> 2 (By train)

Train ID: IR1535

Ref#       Customer             Train                      Schedule   Tickets  Status
----------------------------------------------------------------------------------------
3F2A1B4C   Ion Popescu          Intercity Carpati          SCH001     2        CONFIRMED
```

### Admin - report a delay

```
> 5 (Report delay)

Schedule ID: SCH001
Delay (min): 45

--- DELAY EMAIL TO: ion@example.com ---
Train Intercity Carpati is delayed by 45 minutes.
New departure: 07:45
---

Delay reported. 1 passenger(s) notified.
```

## Running tests

```bash
mvn test
```

Tests cover: booking, overbooking prevention, direct journey, journey with transfer, time-feasibility of transfers, route management.

## Admin credentials

Password: `admin123`
