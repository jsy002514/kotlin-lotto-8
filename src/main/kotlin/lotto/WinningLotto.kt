package lotto

class WinningLotto(private val winningLotto: Lotto, private val bonusNumber: Int) {
    init {
        require(!winningLotto.contains(bonusNumber)) {
            "[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다."
        }
    }

    fun calculateRank(lotto: Lotto): LottoRank {
        val matchCount = lotto.getSortedNumbers().count { winningLotto.contains(it) }
        val bonusMatch = lotto.contains(bonusNumber)
        return LottoRank.of(matchCount, bonusMatch)
    }
}
