package cinema_ticket_booking_system

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import java.time.LocalDateTime

class ScreeningTest {
    @Test
    fun `screening exposes its details and generated ID`() {
        val movie = Movie("Arrival")
        val time = LocalDateTime.of(2099, 4, 5, 16, 30)
        val screening = Screening(movie, Auditorium.A2, time)

        assertEquals("S-${movie.getID()}-A2-16", screening.getID())
        assertEquals("Arrival", screening.getMovieName())
        assertEquals("A2", screening.getAuditoriumNo())
        assertEquals(time, screening.getTime())
        assertEquals(75, screening.getMaxSeat())
        assertFalse(screening.hasStarted())
    }

    @Test
    fun `screening reports available seats and toggles their state`() {
        val screening = screening()

        assertTrue(screening.existedAvailableSeats())
        assertEquals((1..100).toList(), screening.getAvailableSeats())
        assertTrue(screening.isSeatAvailable(1))

        screening.changeSeatsAvailability(intArrayOf(1, 3))

        assertFalse(screening.isSeatAvailable(1))
        assertTrue(screening.isSeatAvailable(2))
        assertFalse(screening.isSeatAvailable(3))
        assertEquals((2..100).toList() - 3, screening.getAvailableSeats())
    }

    @Test
    fun `screening identifies a past start time`() {
        val screening = Screening(
            Movie("Past"), Auditorium.A1, LocalDateTime.now().minusMinutes(1)
        )

        assertTrue(screening.hasStarted())
    }

    private fun screening() = Screening(
        Movie("Test"), Auditorium.A1, LocalDateTime.of(2099, 1, 1, 12, 0)
    )
}
