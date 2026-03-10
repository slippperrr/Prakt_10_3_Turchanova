interface ProductInterface {
    val name: String //название
    val price: Double //цена
    val quantity: Int //кол-во

    fun calculateQuality(): Double
    fun showInfo()
}