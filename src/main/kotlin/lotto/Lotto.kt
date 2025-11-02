package lotto

import lotto.util.Constants

class Lotto(private val numbers: List<Int>) {
    init {
        require(numbers.size == Constants.LOTTO_NUMBER_COUNT) { "[ERROR] 로또 번호는 ${Constants.LOTTO_NUMBER_COUNT}개여야 합니다." }
        require(numbers.toSet().size == Constants.LOTTO_NUMBER_COUNT) { "[ERROR] 로또 번호는 중복될 수 없습니다." }
        require(numbers.all { it in Constants.LOTTO_NUMBER_MIN..Constants.LOTTO_NUMBER_MAX }) {
            "[ERROR] 로또 번호는 ${Constants.LOTTO_NUMBER_MIN}부터 ${Constants.LOTTO_NUMBER_MAX} 사이의 숫자여야 합니다."
        }
    }

    fun getSortedNumbers(): List<Int> {
        return numbers.sorted()
    }

    fun contains(number: Int): Boolean {
        return numbers.contains(number)
    }
}
