package lotto

import java.text.NumberFormat

enum class LottoRank(
    val matchCount:Int,
    val needsBonus: Boolean,
    val prizeMoney: Long,
    val description: String
) {
  FIRST(6, false, 2_000_000_000, "6개 일치"),
  SECOND(5, true, 30_000_000, "5개 일치, 보너스 볼 일치"),
  THIRD(5, false, 1_500_000, "5개 일치"),
  FOURTH(4, false, 50_000, "4개 일치"),
  FIFTH(3, false, 5_000, "3개 일치"),
  MISS(0, false, 0, "낙첨");

    fun getFormattedPrize(): String{
        return NumberFormat.getInstance().format(prizeMoney)
    }

    companion object{
        fun of(matchCount: Int, bonusMatch: Boolean): LottoRank{
            if(matchCount == FIRST.matchCount){
                return LottoRank.FIRST
            }
            if(matchCount == SECOND.matchCount && bonusMatch){
                return LottoRank.SECOND
            }
            if(matchCount == THIRD.matchCount){
                return LottoRank.THIRD
            }
            if(matchCount == FOURTH.matchCount){
                return LottoRank.FOURTH
            }
            if(matchCount == FIFTH.matchCount){
                return LottoRank.FIFTH
            }
            return LottoRank.MISS
        }

        fun getStatisticsRanks(): List<LottoRank>{
            return listOf(LottoRank.FIFTH, LottoRank.FOURTH, LottoRank.THIRD, LottoRank.SECOND, LottoRank.FIRST)
        }
    }
}
