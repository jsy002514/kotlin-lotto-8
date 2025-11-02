package lotto

import camp.nextstep.edu.missionutils.Randoms
import lotto.util.Constants

object LottoMachine {

    fun purchaseLottos(money: Int): List<Lotto> {
        val count = money / Constants.LOTTO_PRICE
        return (1..count).map { generateLotto() }
    }

    private fun generateLotto(): Lotto {
        val numbers = Randoms.pickUniqueNumbersInRange(
            Constants.LOTTO_NUMBER_MIN,
            Constants.LOTTO_NUMBER_MAX,
            Constants.LOTTO_NUMBER_COUNT
        )
        return Lotto(numbers)
    }
}
