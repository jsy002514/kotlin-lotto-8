package lotto

import org.junit.jupiter.api.Test
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ValueSource
import lotto.util.Validation

class InputTest {
    @Test
    fun `구입 금액이 숫자가 아닌 문자가 있으면 예외가 발생한다`(){
        assertThatThrownBy{ Validation.validatePurchaseAmount("천원")}
            .isInstanceOf(IllegalArgumentException::class.java)
            .hasMessageContaining("[ERROR] 구입 금액은 숫자여야 합니다.")
    }

    @Test
    fun `구입 금액이 1000원 단위가 아니면 예외가 발생한다`(){
        assertThatThrownBy { Validation.validatePurchaseAmount("2025")}
            .isInstanceOf(IllegalArgumentException::class.java)
            .hasMessageContaining("[ERROR] 구입 금액은 1000원 단위여야 합니다.")
    }

    @Test
    fun `구입 금액이 1000원 미만이면 예외가 발생한다`(){
        assertThatThrownBy { Validation.validatePurchaseAmount("0") }
            .isInstanceOf(IllegalArgumentException::class.java)
            .hasMessageContaining("[ERROR] 구입 금액은 0보다 커야 합니다.")
    }

    @Test
    fun `당첨 번호에 중복이 있으면 예외가 발생한다`(){
        assertThatThrownBy { Validation.validateWinningNumbers("1,2,3,4,5,5") }
            .isInstanceOf(IllegalArgumentException::class.java)
            .hasMessageContaining("[ERROR] 당첨 번호는 중복될 수 없습니다.")
    }

    @Test
    fun `보너스 번호가 당첨 번호와 중복되면 예외가 발생한다`(){
        val winningNumbers = listOf(1,2,3,4,5,6)
        assertThatThrownBy { Validation.validateBonusNumber("6", winningNumbers) }
            .isInstanceOf(IllegalArgumentException::class.java)
            .hasMessageContaining("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.")
    }

    @Test
    fun `번호가 1~45 범위를 벗어나면 예외가 발생한다`(){
        assertThatThrownBy { Validation.validateWinningNumbers("0,1,2,3,4,5") }
            .isInstanceOf(IllegalArgumentException::class.java)
            .hasMessageContaining("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.")

        assertThatThrownBy { Validation.validateBonusNumber("46", listOf(0,1,2,3,4,5))}
            .isInstanceOf(IllegalArgumentException::class.java)
            .hasMessageContaining("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.")
    }
}
