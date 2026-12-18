interface Transforming {
    // Масштабирование с сохранением позиции и пропорций.
    fun resize(zoom: Int)

    // Поворот на 90 градусов вокруг заданной точки.
    fun rotate(direction: RotateDirection, centerX: Int, centerY: Int)
}

enum class RotateDirection {
    Clockwise, CounterClockwise
}
