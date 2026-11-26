package cinema_ticket_booking_system

class Booking(private val screening: Screening, private val seatsReserved: IntArray, private val tariff: TariffType) :
    Identifiable {
    companion object IDGenerator {
        var id = 1

        @JvmStatic
        fun generateID() = "B${id++.toString().padStart(6, '0')}"
    }

    val bookingID = generateID()

    override fun getID() = bookingID

    fun calculatePrice() = seatsReserved.size * tariff.price

    fun getScreening() = screening

    fun getReservedSeats() = seatsReserved
}