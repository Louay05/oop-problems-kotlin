package cinema_ticket_booking_system

import io.mockk.mockk
import io.mockk.every
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class RepositoriesTest {
    @Test
    fun `movie repository adds and finds movies by ID and name`() {
        val repository = MovieRepository()
        val movie = Movie("Interstellar")

        val id = repository.add(movie)

        assertEquals(movie.getID(), id)
        assertSame(movie, repository.getByID(id))
        assertSame(movie, repository.getByName("Interstellar"))
    }

    @Test
    fun `movie repository returns null when no movie matches`() {
        val repository = MovieRepository()

        assertNull(repository.getByID("missing"))
        assertNull(repository.getByName("missing"))
        assertNull(repository.getByName(null))
    }

    @Test
    fun `booking repository removes the requested booking`() {
        val repository = BookingRepository()
        val booking = mockk<Booking>()
        every { booking.getID() } returns "B00001"

        repository.add(booking)
        repository.remove(booking.getID())

        assertNull(repository.getByID(booking.getID()))
    }
}
