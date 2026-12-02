import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
class FirstUniqueBadgeTest {
    @Test void specExample()      { assertEquals('D', FirstUniqueBadge.nonRepeatChar("AABBCDCE")); }
    @Test void lastCharUnique()   { assertEquals('C', FirstUniqueBadge.nonRepeatChar("AABBCD")); }
    @Test void firstCharRepeats() { assertEquals('B', FirstUniqueBadge.nonRepeatChar("ABCA")); }
    @Test void emptyInput()       { assertEquals('#', FirstUniqueBadge.nonRepeatChar("")); }
    @Test void noUnique()         { assertEquals('#', FirstUniqueBadge.nonRepeatChar("AABB")); }


}