package cinema_ticket_booking_system

interface Identifiable {
    fun getID(): String
}

interface ItemRepository<T : Identifiable> {
    val items: HashMap<String, T>

    /**
     *  Adds the specified `item` to the repository.
     *
     *  Replaces any existing item with the same ID.
     *
     *  @return the ID of the added `item`
     */
    fun add(item: T): String {
        val id = item.getID()
        items[id] = item
        return id
    }

    /**
     *  Returns the item associated with the specified ID.
     *  @return
     *  The corresponding item if found ; `null` if not.
     */
    fun getByID(id: String) = items[id]
}

class MovieRepository : ItemRepository<Movie> {
    override val items: HashMap<String, Movie> = hashMapOf()

    /**
     *  Searches in the repository the movie by its `name`.
     *  @return
     *  The corresponding element if found ; `null` if not.
     */
    fun getByName(name: String?): Movie? {
        name?.run {
            for (i in items.values) {
                if (i.getName() == this) return i
            }
        }
        return null
    }
}

class ScreeningRepository : ItemRepository<Screening> {
    override val items: HashMap<String, Screening> = hashMapOf()
}

class BookingRepository : ItemRepository<Booking> {
    override val items: HashMap<String, Booking> = hashMapOf()

    fun remove(bookingID: String) {
        items.remove(bookingID)
    }
}