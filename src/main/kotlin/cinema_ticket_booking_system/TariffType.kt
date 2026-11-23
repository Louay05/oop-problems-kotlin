package cinema_ticket_booking_system

enum class TariffType (val price: Double, val symbol: String){
    ADULT(8.0,"A"),
    STUDENT(5.0,"S"),
    PUPIL(4.0,"P")
}