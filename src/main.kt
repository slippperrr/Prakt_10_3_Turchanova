import java.time.Year

fun main() {
    println("WAREHOUSE PROGRAM")
    println("Current year: ${Year.now().value}")
    println()

    println("--- BASE CLASS (Product) ---")
    val product1 = Product("Laptop", 75000.0, 10)
    val product2 = Product("Mouse", 1500.0, 50)
    val product3 = Product()

    product1.showInfo()
    product2.showInfo()
    product3.showInfo()

    println("\n--- CHILD CLASS (DatedProduct) ---")
    val datedProduct1 = DatedProduct("Smartphone", 45000.0, 15, 2023)
    val datedProduct2 = DatedProduct("Tablet", 30000.0, 8, 2022)
    val datedProduct3 = DatedProduct()

    datedProduct1.showInfo()
    datedProduct2.showInfo()
    datedProduct3.showInfo()

    println("\n--- QUALITY COMPARISON ---")
    val regular = Product("TV", 50000.0, 10)
    val old = DatedProduct("TV (old)", 50000.0, 10, 2019)
    val fresh = DatedProduct("TV (fresh)", 50000.0, 10, 2025)

    println("Regular product (no year): ${"%.2f".format(regular.calculateQuality())}")
    println("Old product (2019): ${"%.2f".format(old.calculateQuality())}")
    println("Fresh product (2025): ${"%.2f".format(fresh.calculateQuality())}")


    val report = WarehouseReport()
    report.printReport(product1, datedProduct1, datedProduct2)

    println("\n--- CONSTRUCTOR DEMONSTRATION ---")
    val defaultProduct = Product()
    val defaultDated = DatedProduct()
    println("Default product created:")
    defaultProduct.showInfo()
    println("Default dated product created:")
    defaultDated.showInfo()
}