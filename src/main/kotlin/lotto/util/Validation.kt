package lotto.util

import kotlin.coroutines.Continuation

object Validation {

    fun validatePurchaseAmount(input: String?): Int {
        val amount = parseAndValidateNumeric(
            input,
            "[ERROR] 구입 금액을 입력해야 합니다.",
            "[ERROR] 구입 금액은 숫자여야 합니다."
        )
        validatePurchaseRules(amount)
        return amount
    }

    fun validateWinningNumbers(input: String?): List<Int> {
        val numbers = parseLottoNumbers(input)
        validateLottoNumberRules(numbers)
        return numbers
    }

    fun validateBonusNumber(input: String?, winningNumbers: List<Int>): Int {
        val bonusNumber = parseAndValidateNumeric(
            input,
            "[ERROR] 보너스 번호를 입력해야 합니다.",
            "[ERROR] 보너스 번호는 숫자여야 합니다."
        )
        validateBonusRules(bonusNumber, winningNumbers)
        return bonusNumber
    }

    private fun parseAndValidateNumeric(input: String?, errorOnBlank: String, errorOnNotNumeric: String): Int {
        require(!input.isNullOrBlank()) { errorOnBlank }
        val number = input.toIntOrNull()
        require(number != null) { errorOnNotNumeric }
        return number
    }

    private fun validatePurchaseRules(amount: Int) {
        require(amount > 0) { "[ERROR] 구입 금액은 0보다 커야 합니다." }
        require(amount % Constants.LOTTO_PRICE == 0) {
            "[ERROR] 구입 금액은 ${Constants.LOTTO_PRICE}원 단위여야 합니다."
        }
    }

    private fun parseLottoNumbers(input: String?): List<Int> {
        require(!input.isNullOrBlank()) { "[ERROR] 당첨 번호를 입력해야 합니다." }

        val numberStrings = input.split(",").map { it.trim() }
        require(numberStrings.size == Constants.LOTTO_NUMBER_COUNT) {
            "[ERROR] 당첨 번호는 ${Constants.LOTTO_NUMBER_COUNT}개여야 합니다."
        }

        val numbers = numberStrings.map { it.toIntOrNull() }
        require(numbers.all { it != null }) {
            "[ERROR] 당첨 번호는 숫자와 쉼표(,)로만 입력해야 합니다."
        }
        return numbers.map { it!! }
    }

    private fun validateLottoNumberRules(numbers: List<Int>) {
        require(numbers.toSet().size == Constants.LOTTO_NUMBER_COUNT) {
            "[ERROR] 당첨 번호는 중복될 수 없습니다."
        }
        validateNumberRange(numbers)
    }

    private fun validateBonusRules(bonusNumber: Int, winningNumbers: List<Int>) {
        validateNumberRange(listOf(bonusNumber))
        require(bonusNumber !in winningNumbers) {
            "[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다."
        }
    }

    private fun validateNumberRange(numbers: List<Int>) {
        require(numbers.all { it in Constants.LOTTO_NUMBER_MIN..Constants.LOTTO_NUMBER_MAX }) {
            "[ERROR] 로또 번호는 ${Constants.LOTTO_NUMBER_MIN}부터 ${Constants.LOTTO_NUMBER_MAX} 사이의 숫자여야 합니다."
        }
    }
}
