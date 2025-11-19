package fr.einfolearning.tp2.metiers;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Classe de test pour TextBuffer
 * Question demandée : un test simple de la méthode toString()
 */
class TextBufferTest {

    @Test
    void should_return_the_initial_text_when_toString_is_called() {
        // Arrange - Préparation
        String texteInitial = "Ceci est un texte de test";

        // Act - Action
        TextBuffer buffer = new TextBuffer(texteInitial);

        // Assert - Vérification
        assertEquals(texteInitial, buffer.toString(),
                "La méthode toString() doit retourner exactement le texte passé au constructeur");
    }
}