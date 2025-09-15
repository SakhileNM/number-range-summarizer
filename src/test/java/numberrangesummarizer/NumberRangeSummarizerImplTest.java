package numberrangesummarizer;

import org.junit.Test;

import java.util.Collection;

import static org.hamcrest.CoreMatchers.is;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThat;

/**
 * Unit tests for NumberRangeSummarizerImpl.
 *
 * The tests include assumptions used by the implementation:
 * - whitespace is allowed
 * - duplicates collapsed
 * - unsorted input is accepted (collect sorts)
 * - invalid token -> NumberFormatException
 * - null input -> IllegalArgumentException
 */
public class NumberRangeSummarizerImplTest {

    private final NumberRangeSummarizer summarizer = new NumberRangeSummarizerImpl();

    @Test
    public void exampleInputProducesExpectedSummary() {
        String input = "1,3,6,7,8,12,13,14,15,21,22,23,24,31";
        Collection<Integer> collected = summarizer.collect(input);
        String result = summarizer.summarizeCollection(collected);
        assertThat(result, is("1, 3, 6-8, 12-15, 21-24, 31"));
    }

    @Test
    public void unsortedInputWithDuplicatesIsHandled() {
        String input = "8,7,6,6,3,1,15,14,13,12,24,23,22,21,31";
        Collection<Integer> collected = summarizer.collect(input);
        // collect() sorts & deduplicates
        String summary = summarizer.summarizeCollection(collected);
        assertEquals("1, 3, 6-8, 12-15, 21-24, 31", summary);
    }

    @Test
    public void emptyStringReturnsEmptyCollectionAndEmptySummary() {
        Collection<Integer> collected = summarizer.collect("   ");
        assertEquals(0, collected.size());
        assertEquals("", summarizer.summarizeCollection(collected));
    }

    @Test(expected = NumberFormatException.class)
    public void invalidNumberTokenThrowsNumberFormatException() {
        summarizer.collect("1, 2, foo, 4");
    }

    @Test(expected = IllegalArgumentException.class)
    public void nullInputToCollectThrows() {
        summarizer.collect(null);
    }

    @Test(expected = NullPointerException.class)
    public void nullInputToSummarizeThrows() {
        summarizer.summarizeCollection(null);
    }

    /**
     * Logging helper.
     * Intentionally no assertions — prints example input -> collect() -> summarizeCollection()
     * so the outputs are visible in CI logs.
     */
    @Test
    public void printExampleInputsAndOutputs_Integrated() {
        String[] examples = new String[] {
            "1,3,6,7,8,12,13,14,15,21,22,23,24,31",
            "8,7,6,6,3,1,15,14,13,12,24,23,22,21,31",
            "   ",                // empty/whitespace input
            "1,2,foo,4"           // invalid token (will show NumberFormatException)
        };

        for (String input : examples) {
            System.out.println("=== Example input ===");
            System.out.println(input);
            try {
                Collection<Integer> collected = summarizer.collect(input);
                System.out.println("--- collect() result (sorted, deduped) ---");
                System.out.println(collected);
                System.out.println("--- summarizeCollection(...) output ---");
                System.out.println(summarizer.summarizeCollection(collected));
            } catch (Exception e) {
                System.out.println("+++ Threw exception: " + e.getClass().getSimpleName() + " - " + e.getMessage());
            }
            System.out.println();
        }
    }

}
