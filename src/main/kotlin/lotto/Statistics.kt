package lotto

import kotlin.math.round

class Statistics(
    private val purchasedLottos: List<Lotto>,
    private val winningLotto: WinningLotto) {

    private val results: Map<LottoRank, Int> by lazy{
        calculateResults()
    }

    private fun calculateResults():Map<LottoRank, Int>{
        val rankCounts = LottoRank.values().associateWith{0}.toMutableMap()
        purchasedLottos
            .map{winningLotto.calculateRank(it)}
            .forEach { rank->
                rankCounts[rank] = rankCounts.getOrDefault(rank, 0) + 1
            }
        return rankCounts
    }

    fun getResults() : Map<LottoRank, Int>{
        return results()
    }

    fun calculateProfitRate(purchaseMoney: Int): Double{
        val totalPrize = results.entries.sumOf{(rank, count) ->
            rank.prizeMoney * count
        }

        if (purchaseMoney == 0){
            return 0.0
        }

        val rate = (totalPrize.toDouble() / purchaseMoney.toDouble()) * 100.0

        return round(rate * 10) / 10.0
    }
}
