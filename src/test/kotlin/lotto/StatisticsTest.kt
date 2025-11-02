package lotto

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.DisplayName

class StatisticsTest {

    @Test
    @DisplayName("당첨 통계를 올바르게 계산한다 (1등~5등, 꽝 각각 1개)")
    fun `당첨 통계를 올바르게 계산한다`() {
        val winningLotto = WinningLotto(Lotto(listOf(1, 2, 3, 4, 5, 6)), 7)
        val purchasedLottos = listOf(
            Lotto(listOf(9, 10, 20, 30, 40, 45)), // 꽝 (MISS)
            Lotto(listOf(1, 2, 3, 10, 11, 12)),  // 5등 (FIFTH)
            Lotto(listOf(1, 2, 3, 4, 20, 21)),  // 4등 (FOURTH)
            Lotto(listOf(1, 2, 3, 4, 5, 22)),  // 3등 (THIRD)
            Lotto(listOf(1, 2, 3, 4, 5, 7)),   // 2등 (SECOND)
            Lotto(listOf(1, 2, 3, 4, 5, 6))    // 1등 (FIRST)
        )

        val statistics = Statistics(purchasedLottos, winningLotto)
        val results = statistics.results

        assertThat(results[LottoRank.FIFTH]).isEqualTo(1)
        assertThat(results[LottoRank.FOURTH]).isEqualTo(1)
        assertThat(results[LottoRank.THIRD]).isEqualTo(1)
        assertThat(results[LottoRank.SECOND]).isEqualTo(1)
        assertThat(results[LottoRank.FIRST]).isEqualTo(1)
        assertThat(results[LottoRank.MISS]).isEqualTo(1)
    }

    @Test // [추가] 누락되었던 @Test 어노테이션
    @DisplayName("복잡한 수익률을 올바르게 계산한다 (25394437.5%)")
    fun `수익률을 올바르게 계산한다`() {
        val winningLotto = WinningLotto(Lotto(listOf(1, 2, 3, 4, 5, 6)), 7)
        val purchasedLottos = listOf(
            Lotto(listOf(9, 10, 20, 30, 40, 45)),
            Lotto(listOf(1, 2, 3, 10, 11, 12)),
            Lotto(listOf(1, 2, 3, 4, 20, 21)),
            Lotto(listOf(1, 2, 3, 4, 5, 22)),
            Lotto(listOf(1, 2, 3, 4, 5, 7)),
            Lotto(listOf(1, 2, 3, 4, 5, 6))
        )
        val purchaseMoney = 8000 // 총 상금 2,031,555,000원
        val statistics = Statistics(purchasedLottos, winningLotto)

        val profitRate = statistics.calculateProfitRate(purchaseMoney)

        assertThat(profitRate).isEqualTo(25394437.5)
    }

    @Test // [추가] 요구사항의 기본 예시(62.5%) 테스트
    @DisplayName("요구사항 예시의 수익률을 올바르게 계산한다 (62.5%)")
    fun `요구사항 예시의 수익률을 올바르게 계산한다`() {

        val winningLotto = WinningLotto(Lotto(listOf(1, 2, 3, 4, 5, 6)), 7)
        val purchasedLottos = listOf(
            Lotto(listOf(8, 21, 23, 41, 42, 43)),
            Lotto(listOf(3, 5, 11, 16, 32, 38)),
            Lotto(listOf(7, 11, 16, 35, 36, 44)),
            Lotto(listOf(1, 8, 11, 31, 41, 42)),
            Lotto(listOf(13, 14, 16, 38, 42, 45)),
            Lotto(listOf(7, 11, 30, 40, 42, 43)),
            Lotto(listOf(2, 13, 22, 32, 38, 45)),
            Lotto(listOf(1, 3, 5, 14, 22, 45))
        )
        val purchaseMoney = 8000

        val statistics = Statistics(purchasedLottos, winningLotto)
        val profitRate = statistics.calculateProfitRate(purchaseMoney)

        assertThat(profitRate).isEqualTo(62.5)
    }
}
