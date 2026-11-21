package cinema_ticket_booking_system

import java.time.LocalDateTime
import java.time.format.DateTimeParseException

// I- Initializing the repositories, which will play the role of local database in our codebase.
val movieRepo = MovieRepository()
val screenRepo = ScreeningRepository()
val bookingRepo = BookingRepository()

// II- IMPLEMENTATIONS OF FUNCTIONS THAT DISPLAY THE MENU
fun defaultMenu() {
    // Storing instructions inside a Map to be accessed easily from the menu.
    val instructions = mapOf(
        1 to { manageMoviesAndScreenings() },
        2 to { manageBookings() },
        0 to { println("GOOD BYE!") }
    )

    var choice: Int
    do {
        choice = handleUserChoice(
            2, "1- Manage Movies and Screenings \n" +
                    "2- Manage Bookings \n" +
                    "0- Exit the menu"
        )
        instructions[choice]?.invoke()
    } while (choice > 0)
}

fun manageMoviesAndScreenings() {
    val instructions = mapOf(
        1 to { addMovie() },
        2 to { addScreening() },
        0 to { } // There's nothing to do :)
    )

    val choice = handleUserChoice(
        2, "1- Add a new movie \n" +
                "2- Add a new screening for an existing movie \n" +
                "0- Go back to the previous menu"
    )
    instructions[choice]?.invoke()
}

fun manageBookings() {
    val instructions = mapOf(
        1 to { addBooking() },
        2 to { viewBooking() },
        3 to { cancelBooking() },
        0 to { } // There's nothing to do :)
    )
    val choice = handleUserChoice(
        2, "1- Add a new movie \n" +
                "2- Add a new screening for an existing movie \n" +
                "0- Go back to the previous menu"
    )
    instructions[choice]?.invoke()

}

// Function that take control of the user input process to avoid the DRY violation.
fun handleUserChoice(numberOfInstructions: Int, messageToBePrinted: String): Int {
    var choice: Int? = null
    println(messageToBePrinted)
    println("Type your choice: ")
    choice = readln().toIntOrNull()
    while (choice == null || choice !in 0..numberOfInstructions) {
        println("Invalid input! Type a value between 0 and $numberOfInstructions.")
        choice = readln().toIntOrNull()
    }
    return choice
}

// III- IMPLEMENTATIONS OF INSTRUCTIONS
fun addMovie() {
    val movieName = movieNameInput() ?: return
    if (movieRepo.getByName(movieName) == null) {
        val movieID = movieRepo.add(Movie(movieName))
        print("The movie $movieName is successfully added with the ID: $movieID!\n Do you want to add screenings of it? (Y/N)")
        val answer = readln().uppercase()
        if (answer == "Y") {
            addScreening(movieID)
        } else if (answer != "N") {
            println("Invalid answer!")
        }
    } else {
        println("The movie already existed! If they released a new season please precise its number.")
    }
}

fun addScreening(id: String = "") {
    val movieID: String
    if (id == "") {
        movieID = idInput("movie") ?: return
        if (movieRepo.getByID(movieID) == null) {
            println("Movie ID is not found in the database!")
            return
        }
    } else movieID = id
    val screeningID = screenRepo.add(Screening(movieRepo.getByID(movieID)!!, auditoriumInput(), dateTimeInput()))
    println("The screening is successfully added with ID: $screeningID")
}

fun addBooking() {

}

fun viewBooking() {

}

fun cancelBooking() {

}

// IV - IMPLEMENTATION OF USER INPUT CONTROL FUNCTIONS
fun movieNameInput(): String? {

    print("Enter the movie name: ")
    val input = readln().trim()
    if (input.isBlank()) {
        println("Invalid name!")
        return null
    }
    return input
}

fun idInput(what: String): String? {
    print("Enter the $what ID: ")
    val input = readln().trim()

    // Here, we can add more advanced input verification, but I chose to make it sample.
    if (input.isBlank() || what[0] != input[0]) {
        println("Invalid ID!")
        return null
    }
    return input
}

fun auditoriumInput(): Auditorium {
    var audiNo: Int? = null
    val maxNo = Auditorium.entries.size + 1
    while (audiNo == null || audiNo !in 1..maxNo) {
        print("Type the Auditorium no. (1-$maxNo")
        audiNo = readln().toIntOrNull()
    }
    return Auditorium.entries[audiNo - 1]
}

fun dateTimeInput(): LocalDateTime {
    while(true){
        println("Type the date/time of screening: \nRespect this form: YYYY-MM-DDTHH:MM\nExample given:     2011-12-03T10:15")
        try{
            return LocalDateTime.parse(readln())
        }catch(e: DateTimeParseException){
            println("Invalid input! Please try again.\n")
        }
    }
}

// V - PROGRAM ENTRY POINT
fun main() {
    println("THE CINEMA BOOKING SYSTEM IS READY FOR YOUR INSTRUCTIONS!")
    defaultMenu()
}
