// Utilisation nominale des classes fr.einfolearning.tp2.metiers.TextBuffer,
// fr.einfolearning.tp2.metiers.EmacsKillRing et fr.einfolearning.tp2.metiers.TextEditor
// (version 2023 avec yank() / yankPop() / killSection() / killRingBackup())

import fr.einfolearning.tp2.metiers.EmacsKillRing;
import fr.einfolearning.tp2.metiers.TextBuffer;
import fr.einfolearning.tp2.metiers.TextEditor;
import fr.einfolearning.tp2.metiers.exceptions.EmacsKillRingOverflowException;
import fr.einfolearning.tp2.utilitaires.EmacsAnalyze;

public class App {

    public static void main(String[] args)
            throws EmacsKillRingOverflowException, IllegalAccessException {

        System.out.println("=== UTILISATION NOMINALE DE L'ÉDITEUR (Question 1) ===\n");

        // 1. Instanciation de l'éditeur avec le texte initial
        TextEditor editor = new TextEditor("je suis un editeur de texte");
        EmacsAnalyze.dumpTextEditor(editor, true, true);

        // 2. On sauvegarde "suis" dans le kill-ring (équivalent copy)
        editor.setCursor(7);           // après le 's' de "suis "
        editor.setMark(3);             // début de "suis"
        editor.killRingBackup();       // ← ajoute dans le kill-ring SANS couper
        System.out.println("\nAprès avoir sauvegardé \"suis\" (killRingBackup)");
        EmacsAnalyze.dumpTextEditor(editor, true, true);

        // 3. On coupe "edite"
        editor.setCursor(16);          // après le 'e' de "edite" dans "editeur"
        editor.setMark(11);           // début de "editeur"
        editor.killSection();          // ← coupe + sauvegarde dans le kill-ring
        System.out.println("\nAprès avoir coupé \"edite\" (killSection)");
        EmacsAnalyze.dumpTextEditor(editor, true, true);

        // 4. On se place en position 3 (avant " un") et on colle
        editor.setCursor(3);
        editor.yank();                 // ← colle la tête du kill-ring ("edite")
        System.out.println("\nAprès yank() → collage de \"edite\"");
        EmacsAnalyze.dumpTextEditor(editor, true, true);

        // 5. On remplace le texte collé par l'entrée précédente ("suis")
        editor.yankPop();              // ← tourne dans le ring et remplace
        System.out.println("\nAprès yankPop() → remplacé par \"suis\"");
        EmacsAnalyze.dumpTextEditor(editor, true, true);

        // 6. Insertions successives au même endroit (début du buffer)
        editor.setCursor(0);
        editor.yank();                 // colle encore "suis"
        editor.yank();                 // et encore une fois
        System.out.println("\nAprès deux yank() supplémentaires au début");
        EmacsAnalyze.dumpTextEditor(editor, true, true);

        // Résumé final
        System.out.println("\n=== RÉSUMÉ FINAL ===");
        System.out.println("Buffer final     : " + editor.getTextBuffer());
        System.out.println("Kill-ring contenu: " + editor.getBuffer().split("\"")[2]);
    }
}