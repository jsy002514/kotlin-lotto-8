package lotto

object Controller {
    fun run(){
        val purchaseMoney = getValidPurchaseAmount()
        val lottos = LottoMachine.purchaseLottos(purchaseMoney)
        LottoView.printPurchasedLottos(lottos)

        val winningLotto = getValidWinningLotto()
        val statistics = Statistics(lottos, winningLotto)

        val results = statistics.getResults()
        LottoView.printStatistics(results)

        val profitRate = statistics.calculateProfitRate(purchaseMoney)
        LottoView.printProfitRate(profitRate)
    }
}
