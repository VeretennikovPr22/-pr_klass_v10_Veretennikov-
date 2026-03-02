fun main() {
        val magaz = Array(3) { Shop() }
        for ( i in 0..2)
        {
                println("¬ведите название магазина")
                magaz[i].name = readln()!!.toString()
                println("¬ведите кол-во продуктов")
                magaz[i].products = readln()!!.toInt()
                println("¬ведите открыт ли магазин")
                magaz[i].open = readln()!!.toBoolean()
        }
        for (i in 0..2) {
                val shop1 = Shop()
                shop1.products
                shop1.open()
                shop1.info()
        }
    }
