package cinema_ticket_booking_system

interface Identifiable {
    fun getID(): String
}

interface ItemRepository<T : Identifiable> {
    val items: HashMap<String, T>
    fun add(item: T): String {
        val id = item.getID()
        items[id] = item
        return id
    }

    fun getByID(id: String) = items[id]
}

class MovieRepository() : ItemRepository<Movie> {
    override val items: HashMap<String, Movie> = hashMapOf()

    fun getByName(name: String): Movie? {
        for (i in items.values) {
            if (i.getName() == name) return i
        }
        return null
    }
}

class ScreeningRepository() : ItemRepository<Screening> {
    override val items: HashMap<String, Screening> = hashMapOf()
}

class BookingRepository() : ItemRepository<Booking> {
    override val items: HashMap<String, Booking> = hashMapOf()
}