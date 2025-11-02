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

    private fun getValidPurchaseAmount(): Int {
        while (true) {
            try {
                LottoView.promptPurchaseAmount()
                val input = LottoView.readPurchaseAmount()
                return Validation.validatePurchaseAmount(input)
            } catch (e: IllegalArgumentException) {
                LottoView.printError(e.message)
            }
        }
    }

    private fun getValidWinningLotto(): WinningLotto {
        val winningNumbers = getValidWinningNumbers()
        val bonusNumber = getValidBonusNumber(winningNumbers)
        return WinningLotto(Lotto(winningNumbers), bonusNumber)
    }

    private fun getValidWinningNumbers(): List<Int> {
        while (true) {
            try {
                LottoView.promptWinningNumbers()
                val input = LottoView.readWinningNumbers()
                return Validation.validateWinningNumbers(input)
            } catch (e: IllegalArgumentException) {
                LottoView.printError(e.message)
            }
        }
    }

    private fun getValidBonusNumber(winningNumbers: List<Int>): Int {
        while (true) {
            try {
                LottoView.promptBonusNumber()
                val input = LottoView.readBonusNumber()
                return Validation.validateBonusNumber(input, winningNumbers)
            } catch (e: IllegalArgumentException) {
                LottoView.printError(e.message)
            }
        }
    }
}
