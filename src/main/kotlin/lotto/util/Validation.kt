package lotto.util

import kotlin.coroutines.Continuation

object Validation {

    fun validatePurchaseAmount(input: String?): Int {
        require(!input.isNullOrBlank()) { "[ERROR] 구입 금액을 입력해야 합니다." }

        val amount = input.toIntOrNull()
        require(amount != null) {
            "[ERROR] 구입 금액은 숫자여야 합니다."
        }

        require(amount > 0) {
            "[ERROR] 구입 금액은 0보다 커야 합니다."
        }
        require(amount % Constants.LOTTO_PRICE == 0) {
            "[ERROR] 구입 금액은 ${Constants.LOTTO_PRICE}원 단위여야 합니다."
        }
        return amount
    }

    fun validateWinningNumbers(input: String?): List<Int> {
        require(!input.isNullOrBlank()) { "[ERROR] 당첨 번호를 입력해야 합니다." }

        val numberStrings = input.split(",").map { it.trim() }
        require(numberStrings.size == Constants.LOTTO_NUMBER_COUNT) {
            "[ERROR] 당첨 번호는 ${Constants.LOTTO_NUMBER_COUNT}개여야 합니다."
        }
        val numbers = numberStrings.map { it.toIntOrNull() }
        require(numbers.all { it != null }) {
            "[ERROR] 당첨 번호는 숫자와 쉼표(,)로만 입력해야 합니다."
        }
        val validNumbers = numbers.map { it!! }
        require(validNumbers.toSet().size == Constants.LOTTO_NUMBER_COUNT) {
            "[ERROR] 당첨 번호는 중복될 수 없습니다."
        }
        validateNumberRange(validNumbers)
        return validNumbers
    }

    fun validateBonusNumber(input: String?, winningNumbers: List<Int>): Int {
        require(!input.isNullOrBlank()) { "[ERROR] 보너스 번호를 입력해야 합니다." }

        val bonusNumber = input.toIntOrNull()
        require(bonusNumber != null) {
            "[ERROR] 보너스 번호는 숫자여야 합니다."
        }
        validateNumberRange(listOf(bonusNumber))
        require(bonusNumber !in winningNumbers) {
            "[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다."
        }
        return bonusNumber
    }

    private fun validateNumberRange(numbers: List<Int>) {
        require(numbers.all { it in Constants.LOTTO_NUMBER_MIN..Constants.LOTTO_NUMBER_MAX }) {
            "[ERROR] 로또 번호는 ${Constants.LOTTO_NUMBER_MIN}부터 ${Constants.LOTTO_NUMBER_MAX} 사이의 숫자여야 합니다."
        }
    }
}
