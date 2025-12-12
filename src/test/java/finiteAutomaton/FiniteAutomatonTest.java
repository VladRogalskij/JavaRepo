package finiteAutomaton;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.assertEquals;

class FiniteAutomatonTest {

    private final FiniteAutomaton automaton = new FiniteAutomaton();

    @ParameterizedTest
    @CsvSource({

            // Успішні сценарії
            "TEST,          F",
            "abcTESTabc,    F",
            "TESTabc,       F",
            "abcTEST,       F",
            "TeSTEST,       F",

            // Часткові співпадіння
            "abcT,          T_DETECTED",   // Зупинились на стані 1
            "abcTE,         TE_DETECTED",  // Зупинились на стані 2
            "abcTES,        TES_DETECTED", // Зупинились на стані 3

            //  Сценарії скидання
            "abcTAX,        S",
            "abcTEZ,        S",
            "abcTESZ,       S",
            "random text,   S",

            //Граничні випадки
            ",              S",
            "'',            S",
            "TES,           TES_DETECTED"
    })
    void testAutomatonTransitions(String input, State expectedState)
    {
        State actualState = automaton.process(input);
        assertEquals(expectedState, actualState);
    }
}