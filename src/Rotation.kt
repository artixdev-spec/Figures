// Экранные координаты: X направлена вправо, Y — вниз.
internal fun rotatePoint(x: Int, y: Int, direction: RotateDirection,
                         centerX: Int, centerY: Int): Pair<Int, Int> {
    val dx = x - centerX
    val dy = y - centerY
    return when (direction) {
        RotateDirection.Clockwise -> Pair(centerX - dy, centerY + dx)
        RotateDirection.CounterClockwise -> Pair(centerX + dy, centerY - dx)
    }
}

// После поворота новый левый верхний угол определяется по вершинам.
internal fun rotatedTopLeft(x: Int, y: Int, width: Int, height: Int,
                            direction: RotateDirection,
                            centerX: Int, centerY: Int): Pair<Int, Int> {
    val corners = listOf(
        Pair(x, y), Pair(x + width, y),
        Pair(x, y + height), Pair(x + width, y + height)
    ).map { (px, py) -> rotatePoint(px, py, direction, centerX, centerY) }
    return Pair(corners.minOf { it.first }, corners.minOf { it.second })
}
