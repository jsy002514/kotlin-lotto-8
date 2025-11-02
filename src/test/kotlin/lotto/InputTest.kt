package lotto

import org.junit.jupiter.api.Test
import org.assertj.core.api.Assertions.assertThatThrownBy
import lotto.util.Validation
import org.junit.jupiter.api.DisplayName
import lotto.util.Constants

class InputTest {
    @Test
    @DisplayName("구입 금액이 null이면 예외가 발생한다")
    fun `구입 금액이 null이면 예외가 발생한다`() {
        assertThatThrownBy { Validation.validatePurchaseAmount(null) }
            .isInstanceOf(IllegalArgumentException::class.java)
            .hasMessageContaining("[ERROR] 구입 금액을 입력해야 합니다.")
    }

    @Test
    @DisplayName("구입 금액이 공백이면 예외가 발생한다")
    fun `구입 금액이 공백이면 예외가 발생한다`() {
        assertThatThrownBy { Validation.validatePurchaseAmount("  ") }
            .isInstanceOf(IllegalArgumentException::class.java)
            .hasMessageContaining("[ERROR] 구입 금액을 입력해야 합니다.")
    }

    @Test
    @DisplayName("구입 금액이 숫자가 아닌 문자(천원)가 있으면 예외가 발생한다")
    fun `구입 금액이 숫자가 아닌 문자가 있으면 예외가 발생한다`() {
        assertThatThrownBy { Validation.validatePurchaseAmount("천원") }
            .isInstanceOf(IllegalArgumentException::class.java)
            .hasMessageContaining("[ERROR] 구입 금액은 숫자여야 합니다.")
    }

    @Test
    @DisplayName("구입 금액이 1000원 단위가 아니면(2025) 예외가 발생한다")
    fun `구입 금액이 1000원 단위가 아니면 예외가 발생한다`() {
        assertThatThrownBy { Validation.validatePurchaseAmount("2025") }
            .isInstanceOf(IllegalArgumentException::class.java)
            .hasMessageContaining("[ERROR] 구입 금액은 ${Constants.LOTTO_PRICE}원 단위여야 합니다.")
    }

    @Test
    @DisplayName("구입 금액이 1000원 미만(0)이면 예외가 발생한다")
    fun `구입 금액이 1000원 미만이면 예외가 발생한다`() {
        assertThatThrownBy { Validation.validatePurchaseAmount("0") }
            .isInstanceOf(IllegalArgumentException::class.java)
            .hasMessageContaining("[ERROR] 구입 금액은 0보다 커야 합니다.")
    }

    @Test
    @DisplayName("당첨 번호가 null이면 예외가 발생한다")
    fun `당첨 번호가 null이면 예외가 발생한다`() {
        assertThatThrownBy { Validation.validateWinningNumbers(null) }
            .isInstanceOf(IllegalArgumentException::class.java)
            .hasMessageContaining("[ERROR] 당첨 번호를 입력해야 합니다.")
    }

    @Test
    @DisplayName("당첨 번호가 공백이면 예외가 발생한다")
    fun `당첨 번호가 공백이면 예외가 발생한다`() {
        assertThatThrownBy { Validation.validateWinningNumbers("  ") }
            .isInstanceOf(IllegalArgumentException::class.java)
            .hasMessageContaining("[ERROR] 당첨 번호를 입력해야 합니다.")
    }

    @Test
    @DisplayName("당첨 번호가 6개가 아니면(5개) 예외가 발생한다")
    fun `당첨 번호 개수가 6개가 아니면 예외가 발생한다`() {
        assertThatThrownBy { Validation.validateWinningNumbers("1,2,3,4,5") }
            .isInstanceOf(IllegalArgumentException::class.java)
            .hasMessageContaining("[ERROR] 당첨 번호는 ${Constants.LOTTO_NUMBER_COUNT}개여야 합니다.")
    }

    @Test
    @DisplayName("당첨 번호에 숫자가 아닌 문자(a)가 있으면 예외가 발생한다")
    fun `당첨 번호에 숫자가 아닌 문자가 있으면 예외가 발생한다`() {
        assertThatThrownBy { Validation.validateWinningNumbers("1,2,3,4,5,a") }
            .isInstanceOf(IllegalArgumentException::class.java)
            .hasMessageContaining("[ERROR] 당첨 번호는 숫자와 쉼표(,)로만 입력해야 합니다.")
    }

    @Test
    @DisplayName("당첨 번호에 중복(5,5)이 있으면 예외가 발생한다")
    fun `당첨 번호에 중복이 있으면 예외가 발생한다`() {
        assertThatThrownBy { Validation.validateWinningNumbers("1,2,3,4,5,5") }
            .isInstanceOf(IllegalArgumentException::class.java)
            .hasMessageContaining("[ERROR] 당첨 번호는 중복될 수 없습니다.")
    }

    @Test
    @DisplayName("당첨 번호가 1~45 범위를 벗어나면(0) 예외가 발생한다")
    fun `당첨 번호가 1~45 범위를 벗어나면 예외가 발생한다`() {
        assertThatThrownBy { Validation.validateWinningNumbers("0,1,2,3,4,5") }
            .isInstanceOf(IllegalArgumentException::class.java)
            .hasMessageContaining("[ERROR] 로또 번호는 ${Constants.LOTTO_NUMBER_MIN}부터 ${Constants.LOTTO_NUMBER_MAX} 사이의 숫자여야 합니다.")
    }

    // --- 3. validateBonusNumber 테스트 ---

    @Test
    @DisplayName("보너스 번호가 null이면 예외가 발생한다")
    fun `보너스 번호가 null이면 예외가 발생한다`() {
        assertThatThrownBy { Validation.validateBonusNumber(null, listOf(1, 2, 3, 4, 5, 6)) }
            .isInstanceOf(IllegalArgumentException::class.java)
            .hasMessageContaining("[ERROR] 보너스 번호를 입력해야 합니다.")
    }

    @Test
    @DisplayName("보너스 번호가 숫자가 아니면(a) 예외가 발생한다")
    fun `보너스 번호가 숫자가 아니면 예외가 발생한다`() {
        assertThatThrownBy { Validation.validateBonusNumber("a", listOf(1, 2, 3, 4, 5, 6)) }
            .isInstanceOf(IllegalArgumentException::class.java)
            .hasMessageContaining("[ERROR] 보너스 번호는 숫자여야 합니다.")
    }

    @Test
    @DisplayName("보너스 번호가 당첨 번호와 중복(6)되면 예외가 발생한다")
    fun `보너스 번호가 당첨 번호와 중복되면 예외가 발생한다`() {
        val winningNumbers = listOf(1, 2, 3, 4, 5, 6)
        assertThatThrownBy { Validation.validateBonusNumber("6", winningNumbers) }
            .isInstanceOf(IllegalArgumentException::class.java)
            .hasMessageContaining("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.")
    }

    @Test
    @DisplayName("보너스 번호가 1~45 범위를 벗어나면(46) 예외가 발생한다")
    fun `보너스 번호가 1~45 범위를 벗어나면 예외가 발생한다`() {
        assertThatThrownBy { Validation.validateBonusNumber("46", listOf(1, 2, 3, 4, 5, 6)) }
            .isInstanceOf(IllegalArgumentException::class.java)
            .hasMessageContaining("[ERROR] 로또 번호는 ${Constants.LOTTO_NUMBER_MIN}부터 ${Constants.LOTTO_NUMBER_MAX} 사이의 숫자여야 합니다.")
    }
}
