class Rect(var x: Int, var y: Int, width: Int, height: Int) :
    Figure(0), Movable, Transforming {

    var width: Int = width
        private set
    var height: Int = height
        private set

    var color: Int = -1
    lateinit var name: String

    init {
        require(width > 0 && height > 0) { "Размеры должны быть положительными" }
    }

    constructor(rect: Rect) : this(rect.x, rect.y, rect.width, rect.height)

    override fun move(dx: Int, dy: Int) {
        x += dx
        y += dy
    }

    override fun resize(zoom: Int) {
        require(zoom > 0) { "Масштаб должен быть положительным" }
        width *= zoom
        height *= zoom
    }

    override fun rotate(direction: RotateDirection, centerX: Int, centerY: Int) {
        val (newX, newY) = rotatedTopLeft(x, y, width, height, direction, centerX, centerY)
        x = newX
        y = newY
        val oldWidth = width
        width = height
        height = oldWidth
    }

    override fun area(): Float = width.toFloat() * height

    override fun toString(): String =
        "Rect(x=$x, y=$y, width=$width, height=$height)"
}
