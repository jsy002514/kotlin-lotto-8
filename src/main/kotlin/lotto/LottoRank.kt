package lotto

import java.text.NumberFormat

enum class LottoRank(
    val matchCount: Int,
    val needsBonus: Boolean,
    val prizeMoney: Long
) {
    FIRST(6, false, 2_000_000_000),
    SECOND(5, true, 30_000_000),
    THIRD(5, false, 1_500_000),
    FOURTH(4, false, 50_000),
    FIFTH(3, false, 5_000),
    MISS(0, false, 0);

    val formattedPrize: String
        get() = NumberFormat.getInstance().format(prizeMoney)

    val description: String
        get() = when (this) {
            FIRST -> "6개 일치"
            SECOND -> "5개 일치, 보너스 볼 일치"
            THIRD -> "5개 일치"
            FOURTH -> "4개 일치"
            FIFTH -> "3개 일치"
            MISS -> "낙첨"
        }

    companion object {
        fun of(matchCount: Int, bonusMatch: Boolean): LottoRank {
            return when {
                matchCount == FIRST.matchCount -> FIRST
                matchCount == SECOND.matchCount && bonusMatch -> SECOND
                matchCount == THIRD.matchCount -> THIRD
                matchCount == FOURTH.matchCount -> FOURTH
                matchCount == FIFTH.matchCount -> FIFTH
                else -> MISS
            }
        }

        fun getStatisticsRanks(): List<LottoRank> {
            return listOf(FIFTH, FOURTH, THIRD, SECOND, FIRST)
        }
    }
}
