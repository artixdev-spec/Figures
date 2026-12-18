import kotlin.math.PI

class Circle(var x: Int = 0, var y: Int = 0, radius: Int = 1) :
    Figure(0), Movable, Transforming {

    var radius: Int = radius
        private set

    init {
        require(radius > 0) { "Радиус должен быть положительным" }
    }

    override fun move(dx: Int, dy: Int) {
        x += dx
        y += dy
    }

    override fun resize(zoom: Int) {
        require(zoom > 0) { "Масштаб должен быть положительным" }
        radius *= zoom
    }

    override fun rotate(direction: RotateDirection, centerX: Int, centerY: Int) {
        val (newX, newY) = rotatePoint(x, y, direction, centerX, centerY)
        x = newX
        y = newY
    }

    override fun area(): Float = (PI * radius * radius).toFloat()

    override fun toString(): String = "Circle(x=$x, y=$y, radius=$radius)"
}
