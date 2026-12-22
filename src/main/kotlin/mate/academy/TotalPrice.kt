package mate.academy

/*
    Calculate the products total price based on the provide price per product and products amount.
    If the price is not provided, use default price per product equal to 29.99
 */
private const val NULL_VALUE = 29.99

fun calculateTotalPrice(pricePerProduct: Double?, count: Int) : Double {
    var priceNull = pricePerProduct ?: NULL_VALUE
    var totalPrice = priceNull * count
    return totalPrice
}
