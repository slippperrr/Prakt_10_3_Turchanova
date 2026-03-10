import java.time.Year

class Product : AbstractProduct {
    constructor(name: String, price: Double, quantity: Int) :
            super(name, price, quantity)
    constructor() : super()

    // Q = price / quantity
    override fun calculateQuality(): Double {
        return if (quantity > 0)
            price / quantity
        else
            0.0
    }
}