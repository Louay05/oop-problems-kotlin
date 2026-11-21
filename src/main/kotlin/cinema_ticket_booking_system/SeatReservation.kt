package cinema_ticket_booking_system

class SeatReservation(val screening: Screening) {
    fun reserveSeat(reservedSeats: IntArray) {
        screening.changeSeatsAvailability(reservedSeats)
    }

    fun unreserveSeat(unreservedSeats: IntArray) {
        screening.changeSeatsAvailability(unreservedSeats)
    }
}