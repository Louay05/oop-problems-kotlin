package cinema_ticket_booking_system

import java.time.LocalDateTime

class SeatReservationService(val screening: Screening) {

    /**
     *  Create a reservation of `reservedSeats` after checking their availability
     *
     *  @return True if the requested reservation is applied ; false otherwise
     */
    fun reserveSeats(reservedSeats: IntArray): Boolean {
        if (areSeatsAvailable(reservedSeats)) {
            screening.changeSeatsAvailability(reservedSeats)
            return true
        }
        return false
    }

    /**
     *  Cancels a reservation after checking that the screening did not start yet.
     *
     *  @return True if the requested cancellation is applied ; false otherwise
     */
    fun unreserveSeats(unreservedSeats: IntArray): Boolean {
        if (screening.getTime() >= LocalDateTime.now()) {
            screening.changeSeatsAvailability(unreservedSeats)
            return true
        }
        return false
    }

    fun hasAvailableSeats() = screening.existedAvailableSeats()

    fun areSeatsAvailable(reservedSeats: IntArray): Boolean {
        var ind = 0
        while (ind < reservedSeats.size && screening.isSeatAvailable(reservedSeats[ind++])) { }
        return ind == reservedSeats.size
    }
}