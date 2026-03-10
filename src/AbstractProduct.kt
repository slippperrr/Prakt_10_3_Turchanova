abstract class AbstractProduct(
    override val name: String,
    override val price: Double,
    override val quantity: Int
) : ProductInterface {

    // вторичный конструктор
    constructor() : this("Unknown product", 0.0, 0)

    //информация на экран
    override fun showInfo() {
        println("----------------------")
        println("Product: $name")
        println("Price: $$price")
        println("Quantity: $quantity pcs")
        println("Quality: ${"%.2f".format(calculateQuality())}")
    }
}