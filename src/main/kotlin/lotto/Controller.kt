package lotto

import lotto.util.Validation

object Controller {
    fun run() {
        val purchaseMoney = getValidPurchaseAmount()
        val lottos = LottoMachine.purchaseLottos(purchaseMoney)
        LottoView.printPurchasedLottos(lottos)

        val winningLotto = getValidWinningLotto()
        val statistics = Statistics(lottos, winningLotto)

        val results = statistics.results
        LottoView.printStatistics(results)

        val profitRate = statistics.calculateProfitRate(purchaseMoney)
        LottoView.printProfitRate(profitRate)
    }

    private fun <T> getValidInput(validationLogic: () -> T): T {
        while (true) {
            try {
                return validationLogic()
            } catch (e: IllegalArgumentException) {
                LottoView.printError(e.message)
            }
        }
    }

    private fun getValidPurchaseAmount(): Int {
        return getValidInput {
            val input = LottoView.readPurchaseAmount()
            Validation.validatePurchaseAmount(input)
        }
    }

    private fun getValidWinningLotto(): WinningLotto {
        val winningNumbers = getValidWinningNumbers()
        val bonusNumber = getValidBonusNumber(winningNumbers)
        return WinningLotto(Lotto(winningNumbers), bonusNumber)
    }

    private fun getValidWinningNumbers(): List<Int> {
        return getValidInput {
            val input = LottoView.readWinningNumbers()
            Validation.validateWinningNumbers(input)
        }
    }

    private fun getValidBonusNumber(winningNumbers: List<Int>): Int {
        return getValidInput {
            val input = LottoView.readBonusNumber()
            Validation.validateBonusNumber(input, winningNumbers)
        }
    }
}
