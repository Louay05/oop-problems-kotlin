package cinema_ticket_booking_system

import java.time.LocalDateTime
import java.time.format.DateTimeParseException

// I- Repositories initialization
val movieRepo = MovieRepository()
val screenRepo = ScreeningRepository()
val bookingRepo = BookingRepository()

// II- Menu navigation
fun defaultMenu() {
    // Storing instructions inside a Map to be accessed easily by the instruction index (key).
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
        instructions[choice]!!.invoke()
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
    instructions[choice]!!.invoke()
}

fun manageBookings() {
    val instructions = mapOf(
        1 to { addBooking() },
        2 to { viewBooking() },
        3 to { cancelBooking() },
        0 to { } // There's nothing to do :)
    )
    val choice = handleUserChoice(
        3, "1- Add a new booking \n" +
                "2- Show more information about an existing booking \n" +
                "3- Cancel an existing booking \n" +
                "0- Go back to the previous menu"
    )
    instructions[choice]!!.invoke()
}

/**
 * Prompts the user until a valid menu choice is entered.
 *
 * @param numberOfInstructions The maximum accepted menu choice.
 * @param menuToBePrinted The menu text displayed to the user.
 * @return The validated menu choice.
 */
fun handleUserChoice(numberOfInstructions: Int, menuToBePrinted: String): Int {
    var choice: Int? = null
    println(menuToBePrinted)
    println("Type your choice: ")
    choice = readln().toIntOrNull()
    while (choice == null || choice !in 0..numberOfInstructions) {
        println("Invalid input! Type a value between 0 and $numberOfInstructions.")
        choice = readln().toIntOrNull()
    }
    return choice
}

// III- Movies, Screening and Bookings operations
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
    println("Screening added successfully with ID: $screeningID")
}

fun addBooking() {
    val screening = getScreening() ?: return
    val tariff = getTariff()
    val seats = getSeats(screening) ?: return
    val b = Booking(screening, seats, tariff)
    bookingRepo.add(b)
    println("Booking added successfully !\n${BookingViewer.view(b)}\nSEE YOU THERE!")
}

fun buildScreeningIdFromInput(): String? {
    var screeningID = "S-"
    screeningID += movieRepo.getByName(movieNameInput())?.getID() ?: return null
    screeningID += "-${auditoriumInput()}-${screeningHourInput()}"
    return screeningID
}

fun viewBooking() {
    val booking = bookingRepo.getByID(idInput("booking") ?: return)

    if (booking == null) {
        println("Booking ID is not found!")
        return
    }
    println(BookingViewer.view(booking))
}

fun cancelBooking() {
    val booking = bookingRepo.getByID(idInput("booking") ?: return)

    if (booking == null) {
        println("Booking ID is not found!")
        return
    } else {
        val c = SeatReservationService(booking.getScreening())
        if (c.unreserveSeats(booking.getReservedSeats())) {
            bookingRepo.remove(booking.getID())
            println("The booking has been removed successfully!")
        } else {
            println("A booking of a screening that has been started/finished cannot be removed!")
        }

    }
}

// IV- User input and validation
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

    // Validates the general ID format.
    // Screening IDs require additional format validation.
    if (input.isBlank() || (what[0] - input[0]) !in listOf(0, 32) || !input.subSequence(1, input.length).isNumeric()) {
        println("Invalid ID!")
        return null
    }
    return input
}

fun auditoriumInput(): Auditorium {
    val listOfAuditoriums = Auditorium.entries
    var audiNo: Int? = null
    val maxNo = listOfAuditoriums.size + 1
    while (audiNo == null || audiNo !in 1.until(maxNo)) {
        print("Type the Auditorium no. (1-${maxNo-1})")
        audiNo = readln().toIntOrNull()
    }
    return listOfAuditoriums[audiNo - 1]
}

fun dateTimeInput(): LocalDateTime {
    while (true) {
        println("Type the date/time of screening: \nRespect this form: YYYY-MM-DDTHH:MM\nExample given:     2011-12-03T10:15")
        try {
            return LocalDateTime.parse(readln())
        } catch (e: DateTimeParseException) {
            println("Invalid input! Please try again.\n")
        }
    }
}

fun getScreening(): Screening? {
    // Check the existence of Movie and Screening
    val screening = buildScreeningIdFromInput()?.let { screenRepo.getByID(it) }
    if (screening == null) {
        println("The booking operation cannot be done, please verify the screening details and try again.")
        return null
    }

    if (screening.hasStarted()) {
        println("The screening already started or has been finished.")
        return null
    }
    return screening
}

fun screeningHourInput(): Int {
    var hour: Int? = null
    while (hour == null || hour !in 0..23) {
        println("Type the hour of screening:")
        hour = readln().toIntOrNull()
    }
    return hour
}

fun getTariff(): TariffType {
    var answer = ""
    val entriesNames = TariffType.entries.map { it.name }
    val entriesSymbols = TariffType.entries.map { it.symbol }
    while (answer !in entriesSymbols) {
        println("Select the customer category: ")
        for (i in 0.until(entriesSymbols.size)) {
            println("${entriesSymbols[i]}: ${entriesNames[i]}")
        }
        answer = readln()
    }
    return TariffType.valueOf(entriesNames[entriesSymbols.indexOf(answer)])
}

fun getSeats(screening: Screening): IntArray? {
    val c = SeatReservationService(screening)
    if (!c.hasAvailableSeats()) {
        println("This screening is SOLD OUT!")
        return null
    }

    val reservedSeats: IntArray = seatsInput(screening.getMaxSeat(), screening.getAvailableSeats())
    if (reservedSeats.isEmpty()) {
        println("You didn't choose any seat!")
        return null
    }

    if (c.reserveSeats(reservedSeats)) {
        return reservedSeats
    } else {
        println("One or more seats from your choice are not available . Please try again!")
        return null
    }
}

fun seatsInput(max: Int, availableSeats: List<Int>): IntArray {
    val listOfSeats = mutableSetOf<Int>() // The set prevents storing duplicate seat numbers.
    val currentlyAvailableSeats = availableSeats.toMutableList()
    var seatInput = "."
    var seat: Int?
    while (seatInput.isNotBlank() && currentlyAvailableSeats.isNotEmpty()) {
        println("Available seats: $currentlyAvailableSeats")
        println("Type a Seat No. between 1 and $max. Leave it empty if you achieved your desired seats.")
        seatInput = readln()
        seat = seatInput.toIntOrNull()
        if (seatInput.isNotBlank()) {
            if (seat == null || seat !in 1..max) {
                println("Invalid seat choice! Please try again")
            } else {
                listOfSeats.add(seat)
                currentlyAvailableSeats.remove(seat)
            }
        }
    }
    return listOfSeats.toIntArray()
}

// V- Helper function(s)
fun CharSequence.isNumeric(): Boolean {
    val digits = '0'..'9'
    for (i in this) {
        if (i !in digits) return false
    }
    return true
}

// VI- Program entry point
fun main() {
    println("THE CINEMA BOOKING SYSTEM IS READY FOR YOUR INSTRUCTIONS!")
    defaultMenu()
}