package cinema_ticket_booking_system

open class BookingViewer {
    companion object {
        @JvmStatic
        fun view(booking: Booking): String {
            val screening = booking.getScreening()
            return "Booking ID: ${booking.getID()}" +
                    "Movie: ${screening.getMovieName()}" +
                    "Auditorium: ${screening.getAuditoriumNo()}" +
                    "Seats: ${booking.getReservedSeats().joinToString(",")}+" +
                    "Price: ${booking.calculatePrice()}" +
                    "Time: ${screening.getTime()}"
        }
    }
}