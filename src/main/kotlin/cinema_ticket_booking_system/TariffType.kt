package cinema_ticket_booking_system

interface TariffType {
    val price: Double
}

class RegularTariff : TariffType{
    override val price = 7.0
}

class StudentTariff : TariffType{
    override val price = 5.0
}