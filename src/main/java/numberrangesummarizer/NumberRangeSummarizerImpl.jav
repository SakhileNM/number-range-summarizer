package numberrangesummarizer;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.TreeSet;
import java.util.stream.Collectors;

/**
 * - Input to collect(String input) is a comma-separated list of integers (whitespace allowed).
 *   e.g. "1, 3,6,7,8, 12"
 * - Duplicates are ignored (collapsed).
 * - Input may be unsorted; collect(...) will sort ascending.
 * - Null input to collect(...) throws IllegalArgumentException.
 * - Non-integer token in input will throw NumberFormatException.
 * - Empty input (empty string or only whitespace) returns an empty Collection from collect()
 *   and an empty string from summarizeCollection(...).
 *
 * This class is stateless and therefore safe to use from multiple threads
 * as long as callers don't mutate the returned collections.
 */
public class NumberRangeSummarizerImpl implements NumberRangeSummarizer {

    /**
     * Parse the input comma-separated string into a sorted collection of unique integers.
     * @param input comma separated integers (e.g. "1,3,6,7,8")
     * @return sorted Collection<Integer> with unique values (ascending)
     * @throws IllegalArgumentException if input is null
     * @throws NumberFormatException if any token is not a valid integer
     */
    @Override
    public Collection<Integer> collect(String input) {
        if (input == null) {
            throw new IllegalArgumentException("Input must not be null");
        }

        String trimmed = input.trim();
        if (trimmed.isEmpty()) {
            return new ArrayList<>();
        }

        // Use TreeSet to sort and deduplicate
        NavigableSet<Integer> set = new TreeSet<>();
        String[] tokens = trimmed.split(",");
        for (String token : tokens) {
            String t = token.trim();
            if (t.isEmpty()) {
                // treat empty token (",,") as invalid
                throw new NumberFormatException("Empty token found in input");
            }
            // will throw NumberFormatException if invalid
            int val = Integer.parseInt(t);
            set.add(val);
        }

        // Return as a List to match typical Collection usage (immutable-ish for caller)
        return new ArrayList<>(set);
    }

    /**
     * Summarize a sorted collection of integers into comma-delimited ranges.
     * Example: [1,3,6,7,8,12] -> "1, 3, 6-8, 12"
     *
     * If input collection is null -> IllegalArgumentException.
     * If input is empty -> return empty string "".
     *
     * @param input a Collection<Integer> (does not need to be sorted by caller, but results are correct when input is sorted)
     * @return summary string
     */
    @Override
    public String summarizeCollection(Collection<Integer> input) {
        Objects.requireNonNull(input, "input collection must not be null");

        if (input.isEmpty()) {
            return "";
        }

        // Defensive copy and sort (in case caller provided an unordered collection)
        List<Integer> list = input.stream().distinct().sorted().collect(Collectors.toList());

        StringBuilder sb = new StringBuilder();
        Iterator<Integer> it = list.iterator();

        int rangeStart = it.next();
        int previous = rangeStart;

        while (it.hasNext()) {
            int current = it.next();
            if (current == previous + 1) {
                // continues the range
                previous = current;
            } else {
                // end the previous range and append
                appendRange(sb, rangeStart, previous);
                sb.append(", ");
                // start new range
                rangeStart = current;
                previous = current;
            }
        }
        // append final range
        appendRange(sb, rangeStart, previous);

        return sb.toString();
    }

    private void appendRange(StringBuilder sb, int start, int end) {
        if (start == end) {
            sb.append(start);
        } else {
            sb.append(start).append("-").append(end);
        }
    }
}
