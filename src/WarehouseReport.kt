class WarehouseReport {

    fun printReport(vararg products: ProductInterface) {
        println("\n========== WAREHOUSE REPORT ==========")

        for ((index, product) in products.withIndex()) {
            println("\nProduct #${index + 1}")
            product.showInfo()
        }

        val total = products.size
        println("\nTotal products: $total")
        println("========================================")
    }
}