class Shop
   {
    var name = " ";
    var products = 0;
    var open = false;

    fun open() {
        open = true
        println("$name Открыт")

    }

    fun close() {
        open = false
        println("$name Закрыт!")
    }

    fun info() {
        val stat = if (open) "Открыт" else "Закрыт!"
        println("Название - $name | Товаров на складе - $products | Магазин - $stat")

    }
}