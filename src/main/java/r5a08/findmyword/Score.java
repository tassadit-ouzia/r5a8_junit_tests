package r5a08_findmyword;

import java.util.ArrayList;
import java.util.List;

public class Score {

    private final String word;
    private final List<Letter> results;

    public Score(String word) {
        this.word = word;
        this.results = new ArrayList<>();
    }

    /**
     * Évalue la lettre donnée à un index précis.
     */
    public void assess(int index, String attempt) {
        if (index >= attempt.length() || index >= word.length()) {
            results.add(Letter.INCORRECT);
            return;
        }

        char attemptChar = attempt.charAt(index);
        char correctChar = word.charAt(index);

        if (attemptChar == correctChar) {
            results.add(Letter.CORRECT);
        } else if (word.indexOf(attemptChar) >= 0) {
            results.add(Letter.PART_CORRECT);
        } else {
            results.add(Letter.INCORRECT);
        }
    }

    /**
     * Retourne le score d'une lettre par son index.
     */
    public Letter letter(int index) {
        if (index < results.size()) {
            return results.get(index);
        }
        return Letter.INCORRECT;
    }
}

