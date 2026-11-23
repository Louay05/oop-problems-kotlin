package cinema_ticket_booking_system

import java.time.LocalDateTime

class SeatReservation(val screening: Screening) {
    fun reserveSeat(reservedSeats: IntArray): Boolean {
        if (checkReservationAvailability(reservedSeats)) {
            screening.changeSeatsAvailability(reservedSeats)
            return true
        }
        return false
    }

    fun unreserveSeat(unreservedSeats: IntArray): Boolean {
        if (screening.getTime() >= LocalDateTime.now()) {
            screening.changeSeatsAvailability(unreservedSeats)
            return true
        }
        return false
    }

    fun checkReservationAvailability() = screening.existedAvailableSeats()

    fun checkReservationAvailability(reservedSeats: IntArray): Boolean {
        var ind = 0
        while (ind < reservedSeats.size && screening.isSeatAvailable(reservedSeats[ind++])) {
        }
        return ind == reservedSeats.size
    }
}