package lotto

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class StatisticsTest {

    @Test
    fun `당첨 통계를 올바르게 계산한다`(){
        val winningLotto = WinningLotto(Lotto(listOf(1,2,3,4,5,6)), 7)
        val purchasedLottos = listOf(
            Lotto(listOf(9,10,20,30,40,45)),
            Lotto(listOf(1,2,3,10,11,12)),
            Lotto(listOf(1,2,3,4,20,21)),
            Lotto(listOf(1,2,3,4,5,22)),
            Lotto(listOf(1,2,3,4,5,7)),
            Lotto(listOf(1,2,3,4,5,6))
        )

        val statistics = LottoStatistics(purchasedLottos, winningLotto)

        val results = statistics.getResults()

        assertThat(results[LottoRank.FIFTH]).isEqualTo(1)
        assertThat(results[LottoRank.FOURTH]).isEqualTo(1)
        assertThat(results[LottoRank.THIRD]).isEqualTo(1)
        assertThat(results[LottoRank.SECOND]).isEqualTo(1)
        assertThat(results[LottoRank.FIRST]).isEqualTo(1)
        assertThat(results[LottoRank.MISS]).isEqualTo(1)
    }

    fun`수익률을 올바르게 계산한다`(){
        val winningLotto = WinningLotto(Lotto(listOf(1,2,3,4,5,6)),7)
        val purchasedLottos = listOf(
            Lotto(listOf(9,10,20,30,40,45)),
            Lotto(listOf(1,2,3,10,11,12)),
            Lotto(listOf(1,2,3,4,20,21)),
            Lotto(listOf(1,2,3,4,5,22)),
            Lotto(listOf(1,2,3,4,5,7)),
            Lotto(listOf(1,2,3,4,5,6))
        )
        val purchaseMoney = 8000
        val statistics = LottoStatistics(purchasedLottos, winningLotto)

        //(5,000+50,000+1,500,000+30,000,000+2,000,000,000)/8,000 * 100 = 25,394,437.5%
        val profitRate = statistics.calculateProfitRate(purchaseMoney)

        assertThat(profitRate).isEqualTo(25,394,437.5)
    }
}
