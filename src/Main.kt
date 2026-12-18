import kotlin.math.abs
import java.util.Locale

private fun show(label: String, figure: Figure) {
    println("$label: $figure, S=" + String.format(Locale.US, "%.2f", figure.area()))
}

private fun verifyArea(figure: Figure, expected: Float) {
    check(abs(figure.area() - expected) < 0.001f)
}

private fun demonstrate(
    figure: Figure,
    moved: String,
    resized: String,
    rotated: String
) {
    val movable = figure as Movable
    val transforming = figure as Transforming
    val initialArea = figure.area()

    show("Исходная фигура", figure)

    movable.move(3, -2)
    check(figure.toString() == moved)
    verifyArea(figure, initialArea)
    show("Перемещение (3, -2)", figure)

    transforming.resize(2)
    check(figure.toString() == resized)
    verifyArea(figure, initialArea * 4)
    show("Масштабирование x2", figure)

    transforming.rotate(RotateDirection.Clockwise, 1, 1)
    check(figure.toString() == rotated)
    verifyArea(figure, initialArea * 4)
    show("Поворот по часовой (1, 1)", figure)

    transforming.rotate(RotateDirection.CounterClockwise, 1, 1)
    check(figure.toString() == resized)
    show("Обратный поворот (1, 1)", figure)

    repeat(4) { transforming.rotate(RotateDirection.Clockwise, 1, 1) }
    check(figure.toString() == resized)

    check(runCatching { transforming.resize(0) }.exceptionOrNull() is IllegalArgumentException)
    check(figure.toString() == resized)
    println("Проверки пройдены")
    println()
}

fun main() {
    demonstrate(
        Rect(2, 1, 4, 2),
        "Rect(x=5, y=-1, width=4, height=2)",
        "Rect(x=5, y=-1, width=8, height=4)",
        "Rect(x=-1, y=5, width=4, height=8)"
    )
    demonstrate(
        Circle(4, 1, 2),
        "Circle(x=7, y=-1, radius=2)",
        "Circle(x=7, y=-1, radius=4)",
        "Circle(x=3, y=7, radius=4)"
    )
    demonstrate(
        Square(1, 4, 2),
        "Square(x=4, y=2, side=2)",
        "Square(x=4, y=2, side=4)",
        "Square(x=-4, y=4, side=4)"
    )

    println("Все фигуры успешно прошли проверки.")
}
