package com.example.unscramble

import com.example.unscramble.data.MAX_NO_OF_WORDS
import com.example.unscramble.ui.GameViewModel
import org.junit.Assert.*
import org.junit.Test

class GameViewModelTest {
    @Test fun respuestaIncorrectaNoSumaPuntos() {
        val vm = GameViewModel()
        vm.updateUserGuess("___")
        vm.checkUserGuess()
        assertTrue(vm.uiState.value.isGuessedWordWrong)
        assertEquals(0, vm.uiState.value.score)
        assertEquals("", vm.userGuess)
    }

    @Test fun saltarTerminaLaPartidaYReiniciarLimpiaElEstado() {
        val vm = GameViewModel()
        assertFalse(vm.uiState.value.isGameOver)
        assertTrue(vm.uiState.value.currentScrambledWord.isNotBlank())
        repeat(MAX_NO_OF_WORDS) { vm.skipWord() }
        assertTrue(vm.uiState.value.isGameOver)
        vm.resetGame()
        assertFalse(vm.uiState.value.isGameOver)
        assertEquals(0, vm.uiState.value.score)
        assertEquals(1, vm.uiState.value.currentWordCount)
    }
}
