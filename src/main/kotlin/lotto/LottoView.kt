package lotto

import camp.nextstep.edu.missionutils.Console
import lotto.Lotto
import lotto.LottoRank

object LottoView {
    fun readPurchaseAmount(): String? {
        println("구입금액을 입력해 주세요.")
        return Console.readLine()
    }

    fun printPurchasedLottos(lottos: List<Lotto>) {
        println("\n${lottos.size}개를 구매했습니다.")
        lottos.forEach {
            println(it.getSortedNumbers())
        }
    }

    fun readWinningNumbers(): String? {
        println("\n당첨 번호를 입력해 주세요.")
        return Console.readLine()
    }

    fun readBonusNumber(): String? {
        println("\n보너스 번호를 입력해 주세요.")
        return Console.readLine()
    }

    fun printStatistics(result: Map<LottoRank, Int>) {
        println("\n당첨 통계")
        println("---")
        LottoRank.getStatisticsRanks().forEach { rank ->
            val count = result.getOrDefault(rank, 0)
            println("${rank.description} (${rank.formattedPrize}원) - ${count}개")
        }
    }

    fun printProfitRate(rate: Double) {
        val formattedRate = String.format("%.1f", rate)
        println("총 수익률은 ${formattedRate}%입니다.")
    }

    fun printError(message: String?) {
        if (message != null && message.startsWith("[ERROR]")) {
            println(message)
        }
    }
}
