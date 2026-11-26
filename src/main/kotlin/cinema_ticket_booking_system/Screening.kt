package cinema_ticket_booking_system

import java.time.LocalDateTime

class Screening(
    private val movie: Movie,
    private val auditorium: Auditorium,
    private val screeningTime: LocalDateTime
) : Identifiable {
    /**
     * Represents seat availability using a BooleanArray.
     *
     * Each element represents one seat:
     * - `true`: The seat is available.
     * - `false`: The seat is reserved.
     *
     * The array uses zero-based indexing, while seat numbers start at 1:
     * - Index `0` represents seat number `1`.
     * - Index `1` represents seat number `2`.
     * - And so on.
     */
    private val seats: BooleanArray = BooleanArray(auditorium.numberOfSeats) { true }

    /** Screening identifier is generated on this form:
     *
     *  S-<Movie-ID>-<Auditorium-Name>-<Hour-Of-Screening>
     */
    private val screeningID = "S-${movie.getID()}-${auditorium.name}-${screeningTime.hour}"

    override fun getID() = screeningID

    fun getMovieName() = movie.getName()

    fun getAuditoriumNo() = auditorium.name

    fun hasStarted() = screeningTime.isBefore(LocalDateTime.now())

    fun existedAvailableSeats() = seats.indexOf(true) != -1

    fun getAvailableSeats(): List<Int> {
        val availableSeats: MutableList<Int> = mutableListOf()
        for ((ind, value) in seats.withIndex()) {
            if (value) availableSeats.add(ind + 1)
        }
        return availableSeats.toList()
    }

    fun getMaxSeat() = auditorium.numberOfSeats

    fun getTime() = screeningTime

    fun isSeatAvailable(seatNumber: Int) = seats[seatNumber - 1]

    /**
     *  Toggles the availability of a group of seats
     *
     *  The caller is responsible for the validation of seats before proceeding to the toggling process.
     */
    fun changeSeatsAvailability(seatsToBeChanged: IntArray) {
        for (i in seatsToBeChanged) {
            seats[i - 1] = !seats[i - 1]
        }
    }
}