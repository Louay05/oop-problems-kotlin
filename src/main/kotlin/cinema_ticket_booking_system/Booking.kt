package cinema_ticket_booking_system

class Booking(val screening: Screening, vararg val seatsReserved: Int,val tariff: TariffType) : Identifiable {
    companion object IDGenerator {
        var id = 0

        @JvmStatic
        fun generateID() = "M${id++.toString().padStart(6, '0')}"
    }

    val bookingID = generateID()

    override fun getID() = bookingID

    fun view() {
        println("Booking ID: $bookingID" +
                "Movie: ${screening.getMovieName()}" +
                "Auditorium: ${screening.getAuditoriumNo()}" +
                "Seats: ${seatsReserved.forEach { println(it) }}"
        )
    }

    fun calculate() = seatsReserved.size * tariff.price
}