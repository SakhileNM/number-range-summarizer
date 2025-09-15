# Number Range Summarizer

## Overview

This project implements the **`NumberRangeSummarizer`** interface that was provided.
The task is to take a comma-separated list of numbers and produce a comma-delimited string where sequential numbers are grouped into ranges.

**Example:**
Input: `1,3,6,7,8,12,13,14,15,21,22,23,24,31`
Output: `1, 3, 6-8, 12-15, 21-24, 31`

The solution follows Object-Oriented Design principles and clean code practices.
Assumptions made in the implementation are explicitly expressed and tested through unit tests.

---

## Requirements

* Java (minimum version 8)
* Implement the provided interface `NumberRangeSummarizer` (see `src/main/java/numberrangesummarizer/NumberRangeSummarizer.java`)
* Provide a working implementation (`NumberRangeSummarizerImpl`)
* Include valid unit tests (`NumberRangeSummarizerImplTest`)
* Code must be hosted in GitHub
* Build and test with Maven

---

## Design Decisions

* Input is a comma-separated string of integers, whitespace allowed.
* Duplicates are collapsed (removed).
* Input may be unsorted; the collected result is sorted in ascending order.
* Null input to `collect` throws `IllegalArgumentException`.
* Invalid tokens (non-integers or empty tokens) throw `NumberFormatException`.
* Empty input (empty string or whitespace only) results in an empty collection from `collect` and an empty string from `summarizeCollection`.
* `summarizeCollection` is null-safe and throws `NullPointerException` if called with `null`.

All of these cases are covered by unit tests.

---

## Project Structure

```
src/
 ├── main/
 │    └── java/
 │         └── numberrangesummarizer/
 │              ├── NumberRangeSummarizer.java
 │              └── NumberRangeSummarizerImpl.java
 └── test/
      └── java/
           └── numberrangesummarizer/
                └── NumberRangeSummarizerImplTest.java
```

---

## Testing

Unit tests validate both correctness and the documented assumptions. They cover:

* Example input producing the expected summary.
* Unsorted input with duplicates.
* Empty input.
* Invalid tokens.
* Null inputs to both `collect` and `summarizeCollection`.

An additional test method logs **example inputs and outputs** to CI logs for visibility.

**Run locally:**

```
mvn test
```

**Continuous Integration:**
GitHub Actions workflow (`.github/workflows/maven.yml`) ensures that on every push or pull request:

* The project is compiled.
* All tests are executed.
* Example input/output is printed in CI logs.

---


Do you want me to also add a **sample output block from the CI logs** (with the actual example input/output you saw) into the README, or should we keep it descriptive only?
