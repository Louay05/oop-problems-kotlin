# Cinema Ticket Booking System

The Cinema Ticket Booking System is a Kotlin command-line and an object-oriented programming exercise that simulates a
cinema ticket booking process.

## Table of Contents

- [Problem Description](#problem-description)
- [Requirements](#requirements)
- [Use Cases and Examples](#use-cases-and-examples)
- [OOP Concepts Applied](#oop-concepts-applied)
- [Design Overview](#design-overview)
- [Project Structure](#project-structure)
- [How to Run](#how-to-run)
- [Testing](#Testing)
- [Limitations and Future Improvements](#limitations-and-future-improvements)

## Problem Description

Design and implement a cinema ticket booking system that manages movies, auditoriums, screenings, seats, and bookings.

The system allows customers to choose a specific movie and its screening, select seats, create bookings, and manage
ticket reservations. Also, it allows cinema owner to add movies and screenings.

The system should prevent customers from booking unavailable seats and ensure that booking operations follow the defined
business rules.

The implementation focuses on organizing the system into classes with clear responsibilities and appropriate
relationships

## Requirements

### Functional Requirements

The implemented program supports these operations:

1. Add a movie, rejecting a duplicate movie name through the menu flow.
2. Add screenings for movies in an auditorium.
3. List the available seat numbers for a screening and reserve selected seats.
4. Reject a reservation if any requested seat is already reserved.
5. Calculate a booking price from the number of reserved seats and the selected tariff.
6. Display booking details.
7. Cancel a booking before its screening starts and make its seats available again.

Each screening has its own seat-availability state. A reservation for one screening does not reserve the same numbered
seat in another screening, even if both screenings use the same auditorium.

### Technical Requirements

- Implement the system using Kotlin.
- Apply appropriate OOP concepts.
- Encapsulate internal object state.
- Organize the implementation into meaningful classes.
- Include unit tests for important behaviors.

## Use Cases and Examples

### Use Case 1: Add a movie

**Scenario:**
The owner wants to add a movie.

**Expected process:**

1. Type the movie name.
2. The system verifies that no movie with the same name already exists.
3. The system creates the movie.
4. Receive success message and the movie ID.
5. The system asks if a screening of the added movie want to be added . If answered yes, it goes to the step 2
   of [Use Case 2](#use-case-2-add-a-screening).

### Use Case 2: Add a screening

1. Select a movie.
2. Select an auditorium.
3. Type a date/time.
4. The system create a new screening.
5. Receive screening information.

### Use Case 3: Book Tickets

**Scenario:**
A customer wants to book two seats for a movie.

**Expected process:**

1. Select a movie.
2. Select a screening.
3. View available seats.
4. Select two available seats.
5. Receive booking information.

### Use Case 4: Attempt to Book an Unavailable Seat

**Scenario:**
A customer attempts to book a seat that has already been reserved.

**Expected result:**
The system rejects the booking operation and reports the appropriate error.

### Use Case 5: Cancel a Booking

**Scenario:**
A customer attempts to cancel an existing booking.

**Expected result:**
The system checks the booking and cancellation rules before processing the request.

## OOP Concepts Applied

| Concept             | Purpose                                                       | Example of application                                                                                                                                    |
|:--------------------|---------------------------------------------------------------|-----------------------------------------------------------------------------------------------------------------------------------------------------------|
| Classes and Objects | Represent system entities and their instances.                | `Movie`, `Screening`, and `Booking` instances represent stored cinema data.                                                                               |
| Encapsulation       | Protect internal state.                                       | The `Screening` class keeps its seat-availability array private and exposes methods to check and modify seat availability.                                |
| Inheritance         | Reuse and specialize behavior where appropriate.              | `Movie`, `Screening`, and `Booking` implement `Identifiable`; repository classes implement `ItemRepository<T>`.                                           |
| Abstraction         | Define essential contracts and hide implementation details.   | `SeatReservationService` provides reservation operations.                                                                                                 |
| Interfaces          | Define behavior contracts between components.                 | The `Identifiable` and `ItemRepository` interfaces define common behavior for identifiable entities and their repositories.                               |
| Enum Classes        | Represent fixed sets of values.                               | The instances of `Auditorium` and `TariffType` and its properties are known in advance.                                                                   |
| Generics            | Reuse implementations with different types, when appropriate. | Define a generic interface `ItemRepository` from which the repositories classes inherit, to share a common behavior and store items with different types. |

### Additional Kotlin Features

- **Companion objects:** Generate an ID for `Movie` and `Booking` instances and ensure that two or more items can't have
  the same
  ID.
- **Extension functions:** Implement `CharSequence.isNumeric()` to check if a sequence (string) is composed
  only of digits (0–9). This provides a reusable function without modifying the original CharSequence class.
- **Nullability:** Functions use nullable return values to represent missing data or rejected input.
- **Collections:** Repositories use hash maps, and available seat numbers are stored in lists.
- **Exception handling:** `DateTimeParseException` is caught when trying to parse a non-valid date/time from the user
  input.

## Design Overview

### Class Responsibilities

| Class                  | Responsibility                                                      |
|------------------------|---------------------------------------------------------------------|
| Movie                  | Stores movie information.                                           |
| Auditorium             | Stores auditorium name and no. of seats.                            |
| Screening              | Represents a movie screening at a particular time.                  |
| Booking                | Represents a customer's reservation information.                    |
| BookingViewer          | Displays details of a booking.                                      |
| Identifiable           | Represents an item that can be identified by an ID.                 |
| ItemRepository         | Defines a repository for storing and retrieving identifiable items. |
| MovieRepository        | Stores agroup of movies.                                            |
| BookingRepository      | Stores agroup of bookings.                                          |
| MovieRepository        | Stores agroup of movies.                                            |
| SeatReservationService | Handles a screening's seats following a reservation request.        |

### Class Relationships

```mermaid
classDiagram
    class Identifiable {
        <<interface>>
        +getID() String
    }
    class ItemRepository~T~ {
        <<interface>>
        +add(item) String
        +getByID(id) T
    }
    class Movie
    class Screening
    class Booking
    class MovieRepository
    class ScreeningRepository
    class BookingRepository
    class SeatReservationService
    class BookingViewer
    class Auditorium {
        <<enum>>
    }
    class TariffType {
        <<enum>>
    }

    Identifiable <|.. Movie
    Identifiable <|.. Screening
    Identifiable <|.. Booking
    ItemRepository~T~ <|.. MovieRepository
    ItemRepository~T~ <|.. ScreeningRepository
    ItemRepository~T~ <|.. BookingRepository
    Screening --> Movie
    Screening --> Auditorium
    Booking --> Screening
    Booking --> TariffType
    SeatReservationService --> Screening
    BookingViewer ..> Booking
```

## Project Structure

```text
main/kotlin/cinema_ticket_booking_system/
    │   ├── Auditorium.kt
    │   ├── Booking.kt
    │   ├── BookingViewer.kt
    │   ├── Main.kt
    │   ├── Movie.kt
    │   ├── Repositories.kt
    │   ├── Screening.kt
    │   ├── SeatReservationService.kt
    │   ├── TariffType.kt
    │   ├── README.md
    └── test/kotlin/cinema_ticket_booking_system/
        ├── BookingTest.kt
        ├── RepositoriesTest.kt
        ├── ScreeningTest.kt
        └── SeatReservationServiceTest.kt
```

## How to Run

1. Ensure that you followed the steps listed in [Root README](README.md#getting-started).
2. If you are using:  <br>
   - **IntelliJ IDEA** or **Android Studio**: Run the `main()` function in `Main.kt`. <br>  
   - **Visual Studio Code**: Open `Main.kt`, use the `Run code` feature of
   the [Code Runner](https://marketplace.visualstudio.com/items?itemName=formulahendry.code-runner) extension. <br>  
   - **Any other IDE (the mentioned above are included)**: Open the IDE built-in terminal and launch this command-line:

```shell
kotlinc src/main/kotlin/cinema_ticket_booking_system/*.kt -include-runtime -d Main.jar && java -jar Main.jar
```

## Testing

1. Ensure that you followed the steps listed in [Root README](README.md#getting-started).
2. Open a terminal and launch this command-line:

```shell
./gradlew test
```

If you're using **IntelliJ IDEA** or **Android Studio**, you can also go to `src/test/kotlin/` to visualize and run
specific tests.

## Limitations and Future Improvements

This project is one of my first experiences developing and publishing
a complete Kotlin project on GitHub. As a learning project, it has
some limitations that I will address as I gain more experience
and work on it in the future projects.

Possible improvements include:

- Overall improvements:
    - Improving code organization and applying software design principles.
    - Separating the user input verification from the business logic through exceptions.
    - Adopting a more consistent development workflow, including smaller,
      more focused commits and clearer commit messages.


- Project-specific improvements:
    - Adding a persistent database storage.
    - Managing concurrent booking operations.
    - Enriching some classes with additional information.
    - Creating a `Customer` class, paves the way for adding other use cases such as: rejecting a booking if a customer's
      age is under the movie audience target minimum age.