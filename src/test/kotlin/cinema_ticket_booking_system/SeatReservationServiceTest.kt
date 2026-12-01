package cinema_ticket_booking_system

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import java.time.LocalDateTime

class SeatReservationServiceTest {
    @Test
    fun `reserves available seats and makes them unavailable`() {
        val screening = screening()
        val service = SeatReservationService(screening)

        assertTrue(service.areSeatsAvailable(intArrayOf(2, 4)))
        assertTrue(service.reserveSeats(intArrayOf(2, 4)))
        assertFalse(service.areSeatsAvailable(intArrayOf(2)))
        assertEquals((1..100).toList() - listOf(2, 4), screening.getAvailableSeats())
        assertTrue(service.hasAvailableSeats())
    }

    @Test
    fun `does not reserve a group containing an unavailable seat`() {
        val screening = screening()
        val service = SeatReservationService(screening)
        service.reserveSeats(intArrayOf(5))

        assertFalse(service.reserveSeats(intArrayOf(6, 5)))
        assertTrue(screening.isSeatAvailable(6))
        assertFalse(screening.isSeatAvailable(5))
    }

    @Test
    fun `unreserves seats before screening starts`() {
        val screening = screening()
        val service = SeatReservationService(screening)
        service.reserveSeats(intArrayOf(1, 2))

        assertTrue(service.unreserveSeats(intArrayOf(1, 2)))
        assertTrue(screening.isSeatAvailable(1))
        assertTrue(screening.isSeatAvailable(2))
    }

    @Test
    fun `cannot unreserve seats after screening has started`() {
        val screening = Screening(
            Movie("Started"), Auditorium.A1, LocalDateTime.now().minusMinutes(1)
        )
        screening.changeSeatsAvailability(intArrayOf(1))

        assertFalse(SeatReservationService(screening).unreserveSeats(intArrayOf(1)))
        assertFalse(screening.isSeatAvailable(1))
    }

    private fun screening() = Screening(
        Movie("Test"), Auditorium.A1, LocalDateTime.now().plusDays(1)
    )
}
