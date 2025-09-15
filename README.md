Number Range Summarizer
Overview

This project implements the NumberRangeSummarizer. The task is to take a comma-separated list of numbers and produce a comma-delimited string where sequential numbers are grouped into ranges. For example, input 1,3,6,7,8,12,13,14,15,21,22,23,24,31 produces output 1, 3, 6-8, 12-15, 21-24, 31.

The solution follows Object-Oriented Design principles and clean code practices. Assumptions made in the implementation are explicitly expressed and tested through unit tests.

Requirements

Language: Java (minimum version 8)

Implement the provided interface NumberRangeSummarizer (see src/main/java/numberrangesummarizer/NumberRangeSummarizer.java)

Include a working implementation (NumberRangeSummarizerImpl)

Include valid unit tests (NumberRangeSummarizerImplTest)

Code must be hosted in GitHub

Build and test with Maven

Assumptions and Design Decisions

Input is a comma-separated string of integers, whitespace allowed.

Duplicates are collapsed (removed).

Input may be unsorted; the collected result is sorted in ascending order.

Null input to collect throws IllegalArgumentException.

Invalid tokens (non-integers or empty tokens) throw NumberFormatException.

Empty input (empty string or whitespace only) results in an empty collection from collect and an empty string from summarizeCollection.

summarizeCollection is null-safe and throws NullPointerException if called with null.

All of these cases are covered by unit tests.

Project Structure

src/main/java/numberrangesummarizer/NumberRangeSummarizer.java — provided interface

src/main/java/numberrangesummarizer/NumberRangeSummarizerImpl.java — implementation

src/test/java/numberrangesummarizer/NumberRangeSummarizerImplTest.java — unit tests (JUnit 4)

Testing

Tests validate both correctness and the documented assumptions. They cover:

Example input producing the expected summary.

Unsorted input with duplicates.

Empty input.

Invalid tokens.

Null inputs to both collect and summarizeCollection.

An additional test method logs example inputs and outputs to CI logs for visibility.

Running the tests:

mvn test

CI configuration (.github/workflows/maven.yml) ensures that on every push or pull request, Maven compiles the project and runs all tests. The CI logs include both assertion results and example input/output traces.
