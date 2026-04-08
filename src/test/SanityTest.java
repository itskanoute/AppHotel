package test;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Permet à {@code mvn test} d'exécuter au moins un test JUnit.
 * Les classes {@code TestDB}, {@code TestChambreDAO}, etc. restent des {@code main} à lancer à la main ou via l'IDE.
 */
class SanityTest {

    @Test
    void mavenSurefireDetectsTests() {
        assertTrue(true);
    }
}
