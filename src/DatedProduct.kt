import java.time.Year

class DatedProduct : AbstractProduct {

    val productionYear: Int
    constructor(name: String, price: Double, quantity: Int, productionYear: Int) :
            super(name, price, quantity) {
        this.productionYear = productionYear
    }
    constructor() : this("Unknown product", 0.0, 0, 2020)

    // Qp
    override fun calculateQuality(): Double {
        val base = if (quantity > 0) price / quantity else 0.0
        val currentYear = Year.now().value
        return base + 0.5 * (currentYear - productionYear)
    }

    override fun showInfo() {
        super.showInfo()
        println("Production year: $productionYear")
    }
}