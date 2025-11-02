package lotto

import camp.nextstep.edu.missionutils.Console
import lotto.Lotto
import lotto.LottoRank

object LottoView {
    fun promptPurchaseAmount(){
        println("구입금액을 입력해 주세요.")
    }

    fun readPurchaseAmount(): String = Console.readLine()

    fun printPurchasedLottos(lottos: List<Lotto>){
        println("\n${lottos.size}개를 구매했습니다.")
        lottos.forEach {
            println(it.getSortedNumbers())
        }
    }

    fun promptWinningNumbers(){
        println("\n당첨 번호를 입력해 주세요.")
    }

    fun readWinningNumbers():String {
        val winningnumbers = Console.readLine()
        return winningnumbers
    }

    fun promptBonusNumber(){
        println("\n보너스 번호를 입력해 주세요.")
    }

    fun readBonusNumber(): String{
        val bonusnumber = Console.readLine()
        return bonusnumber
    }

    fun printStatistics(result: Map<LottoRank, Int>){
        println("\n당첨 통계")
        println("---")
        LottoRank.getStatisticsRanks().forEach { rank->
            val count = result.getOrDefault(rank, 0)
            println("${rank.description} (${rank.getFormattedPrize()}원) - ${count}개")
        }
    }

    fun printProfitRate(rate: Double){
        println("총 수익률은 ${rate}%입니다.")
    }

    fun printError(message: String?){
        if (message != null && message.startsWith("[ERROR]")){
            println(message)
        }
    }
}
