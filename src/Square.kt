class Square(var x: Int = 0, var y: Int = 0, side: Int = 1) :
    Figure(0), Movable, Transforming {

    var side: Int = side
        private set

    init {
        require(side > 0) { "Сторона должна быть положительной" }
    }

    override fun move(dx: Int, dy: Int) {
        x += dx
        y += dy
    }

    override fun resize(zoom: Int) {
        require(zoom > 0) { "Масштаб должен быть положительным" }
        side *= zoom
    }

    override fun rotate(direction: RotateDirection, centerX: Int, centerY: Int) {
        val (newX, newY) = rotatedTopLeft(x, y, side, side, direction, centerX, centerY)
        x = newX
        y = newY
    }

    override fun area(): Float = side.toFloat() * side

    override fun toString(): String = "Square(x=$x, y=$y, side=$side)"
}
