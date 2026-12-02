import org.example.StateMachine;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class StateMachineTest {

    private final StateMachine sm = new StateMachine();

    @ParameterizedTest
    @CsvSource({
            "'', S",
            "abc, S",
            "test, S",
            "T, 1",
            "abcT, 1",
            "TE, 2",
            "abcTE, 2",
            "TES, 3",
            "abcTES, 3",
            "TEST, F",
            "abcTESTabc, F",
            "TEST123, F",
            "123TEST, F",
            "TESTTEST, F",
            "TTEST, F",
            "TTTEST, F",
            "TETEST, F",
            "abcTETESTxyz, F",
            "TETTETEST, F",
            "TTES, 3",
            "TETE, 2"
    })
    void testStateMachine(String input, String expected) {
        assertEquals(expected, sm.process(input));
    }
}
