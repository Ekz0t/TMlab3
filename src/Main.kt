interface IntHorse {
    fun makeNoise(noise: String)
    fun runspeed(speed_h: Int)
}

interface IntEagle {
    fun flightAltitude(altitude: Int)
    fun flightSpeed(speed_e: Int)
}

class Horse(var food: String, var location: String) : IntHorse {
    override fun makeNoise(noise: String) {
        println("Звук: $noise")
    }

    override fun runspeed(speed_h: Int) {
        println("Скорость: $speed_h км/ч")
    }
}


class Eagle(var size: Int, var wingLength: Int) : IntEagle {
    override fun flightAltitude(altitude: Int) {
        println("Высота: $altitude м")
    }

    override fun flightSpeed(speed_e: Int) {
        println("Скорость полёта: $speed_e км/ч")
    }
}

class Pegasus(val name: String, h: IntHorse, e: IntEagle) : IntHorse by h, IntEagle by e

fun main() {
    val horse = Horse("Овёс", "Сатурн")
    val eagle = Eagle(7, 12)
    val pegasus = Pegasus("Бурушка", horse, eagle)
    pegasus.makeNoise("Игого")
    pegasus.runspeed(80)
    pegasus.flightAltitude(75)
    pegasus.flightSpeed(130)
}
