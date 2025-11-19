package fr.einfolearning.tp2.metiers;

import fr.einfolearning.tp2.metiers.exceptions.EmacsKillRingOverflowException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests unitaires de la classe TextEditor (tests simples – mocks à venir)")
class TextEditorTest {

    @Test
    @DisplayName("Constructeur initialise correctement le buffer et le curseur à 0")
    void should_initialize_buffer_and_cursor_at_zero_on_construction() {
        // Arrange & Act
        TextEditor editor = new TextEditor("hello world");

        // Assert
        assertEquals("hello world", editor.getTextBuffer().toString());
        assertEquals(0, editor.getCursor());
        assertEquals(-1, editor.getMark()); // marque inactive au départ
    }

    @Test
    @DisplayName("setCursor() et getCursor() fonctionnent correctement")
    void should_move_cursor_and_return_its_position() {
        TextEditor editor = new TextEditor("abc");

        editor.setCursor(2);
        assertEquals(2, editor.getCursor());

        editor.setCursor(10); // hors limites → doit rester dans le buffer
        assertTrue(editor.getCursor() >= 0 && editor.getCursor() <= 3);
    }

    // =================================================================
    // Les tests suivants nécessiteront Mockito (prochain TP)
    // =================================================================
    // @Test void should_call_killRing_add_when_killSection_is_called() { ... }
    // @Test void should_insert_yanked_text_at_cursor_position() { ... }
    // etc.
}