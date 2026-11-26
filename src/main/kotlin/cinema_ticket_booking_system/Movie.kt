package cinema_ticket_booking_system

class Movie(private val name: String) : Identifiable {
    private val movieID: String = generateID()

    companion object IDGenerator {
        var id = 1

        @JvmStatic
        fun generateID() = "M${id++.toString().padStart(4, '0')}"
    }

    override fun getID() = movieID

    fun getName() = name
}