# Two Sum - Revision Notes

## 1. Brute Force

### Idea

Check every possible pair in the array.

### Complexity

* Time: **O(n²)**
* Space: **O(1)**

### Why?

For each element, compare it with all remaining elements.

```text
n + (n-1) + (n-2) + ... + 1
≈ O(n²)
```

---

## 2. Sorting + Binary Search

### Idea

1. Sort the array.
2. For each element, find:

```text
target - currentElement
```

using Binary Search.

### Complexity

* Sorting: **O(n log n)**
* Binary Search for every element: **O(n log n)**

Overall:

```text
O(n log n)
```

### Why?

```text
Sort once -> O(n log n)

For every element:
    Binary Search -> O(log n)

n × O(log n) = O(n log n)
```

---

## 3. HashMap

### Idea

Store:

```text
key   = element
value = index
```

Example:

```text
Array: [2, 7, 11, 15]

Map:
2  -> 0
7  -> 1
11 -> 2
15 -> 3
```

For each element:

```text
complement = target - nums[i]
```

Check if the complement already exists in the map.

If yes:

```text
return [map.get(complement), i]
```

If no:

```text
map.put(nums[i], i)
```

### HashMap Operations

```java
containsKey(key) // checks if key exists
get(key)         // returns value (index)
put(key, value)  // stores element -> index
```

### Complexity

* Time: **O(n)**
* Space: **O(n)**

### Why?

For every element:

```java
containsKey()
get()
put()
```

are average **O(1)** operations.

```text
n × O(1) = O(n)
```

---

## Summary

| Approach                | Time       | Space |
| ----------------------- | ---------- | ----- |
| Brute Force             | O(n²)      | O(1)  |
| Sorting + Binary Search | O(n log n) | O(n)  |
| HashMap                 | O(n)       | O(n)  |
