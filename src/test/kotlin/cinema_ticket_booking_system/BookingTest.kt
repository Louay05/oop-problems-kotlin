package cinema_ticket_booking_system

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import java.time.LocalDateTime

class BookingTest {
    @Test
    fun `booking exposes its screening seats ID and calculated price`() {
        val screening = Screening(
            Movie("Dune"), Auditorium.A3, LocalDateTime.of(2099, 8, 10, 20, 0)
        )
        val seats = intArrayOf(7, 8, 9)
        val booking = Booking(screening, seats, TariffType.STUDENT)

        assertSame(screening, booking.getScreening())
        assertArrayEquals(seats, booking.getReservedSeats())
        assertEquals(15.0, booking.calculatePrice())
    }
}
