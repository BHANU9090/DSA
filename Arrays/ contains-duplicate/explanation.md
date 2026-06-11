# Contains Duplicate

## Problem

Given an integer array `nums`, return `true` if any value appears at least twice in the array, and return `false` if every element is distinct.

---

# Approach 1: Brute Force (Nested Loops)

## Idea

Compare every element with every other element.

For each element:
- Check all elements after it.
- If any two elements are equal, return `true`.
- If no duplicates are found after all comparisons, return `false`.


## Time Complexity

- Outer loop: `O(n)`
- Inner loop: `O(n)`

Overall: **O(n²)**

## Space Complexity

**O(1)**

---

# Approach 2: Sorting

## Idea

If the array is sorted:

- Duplicate values will become adjacent.
- Sort the array first.
- Traverse once and compare the current element with the next element.
- If two adjacent elements are equal, return `true`.
- Otherwise return `false`.

## Methods Used

- Array sorting 
- Single traversal after sorting

## Time Complexity

- Sorting: `O(n log n)`
- Traversal: `O(n)`

Overall: **O(n log n)**

## Space Complexity

Depends on the sorting algorithm used.

Typically: **O(1)** to **O(n)**

---

# Approach 3: HashSet

## Idea

Store every element in a HashSet while traversing the array.

For each element:

- Check whether it already exists in the HashSet.
- If it exists, a duplicate is found → return `true`.
- Otherwise add it to the HashSet and continue.

If traversal completes, return `false`.

## HashSet Methods Used

### `contains(element)`

Checks whether the element already exists in the set.

Returns:
- `true` → element exists
- `false` → element does not exist

### `add(element)`

Adds the element to the set.

- Duplicate values are not stored again.
- Only unique values are maintained.

## Why HashSet?

HashSet provides average **O(1)** lookup and insertion.

This allows us to detect duplicates in a single pass.

## Time Complexity

- Traversal: `O(n)`
- `contains()` and `add()` are average `O(1)`

Overall: **O(n)**

## Space Complexity

HashSet may store all elements.

**O(n)**

---

# Complexity Summary

| Approach | Time Complexity | Space Complexity |
|-----------|----------------|------------------|
| Brute Force (Nested Loops) | O(n²) | O(1) |
| Sorting | O(n log n) | O(1) to O(n) |
| HashSet | O(n) | O(n) |

---

# Interview Progression

1. Start with **Brute Force** → O(n²)
2. Improve using **Sorting** → O(n log n)
3. Optimal solution using **HashSet** → O(n)

The HashSet approach is generally preferred because it achieves linear time complexity.