# number-range-summarizer

Input string to collect(String input) contains integers separated by commas (e.g. 1,3,6,7,8), optional whitespace is allowed.

Duplicate numbers in the input will be ignored (i.e., will be collapsed).

Input may be unsorted : collect will sort numbers ascending before summarizing.

Non-integer tokens will result in NumberFormatException; unit tests will include an example and expectation.

Single-number ranges are represented as the number alone (e.g. 1) and multi-number consecutive ranges use start-end (e.g. 6-8).

The output uses comma + space as delimiter: "1, 3, 6-8" (matches sample).
