package mate.academy

/*
    Implement the function. The input String may contain number or be null.
    If the number is present, multiply it by 3, then add 10 and return the reminder of dividing by 11.
    If the number is not present return null
 */
private const val MULTIPLIER_VALUE = 3
private const val ADDITIONAL_VALUE = 10
private const val REMINDER_VALUE = 11

fun getReminder(numberStr: String?) : Int? {
    val number = numberStr?.toIntOrNull()
    if (number == null) {
        return null
    } else {
        var reminder = (number * MULTIPLIER_VALUE + ADDITIONAL_VALUE) % REMINDER_VALUE
        return reminder
    }
}
