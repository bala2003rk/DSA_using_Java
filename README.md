# DSA_using_Java

This repository contains Java implementations of important data structure and algorithm concepts.

## Singly Linked List

A singly linked list is a linear data structure made of nodes. Each node stores:

- `data`: the value stored in the node
- `next`: a reference to the next node

The `head` reference points to the first node. The last node's `next` reference is `null`, and an empty list has `head == null`.

Unlike an array, nodes are not stored in contiguous memory locations. To reach a node, traversal starts at `head` and follows each `next` reference.

The implementation in [Linked_list/Singly_Linked_list.java](Linked_list/Singly_Linked_list.java) includes:

- Insertions at the beginning, end, or a position
- Deletions from the beginning, end, or a position
- Clearing the list and updating a node value
- Display, search, contains, and position lookup
- Length and middle-node operations
- Iterative reversal
- Ascending merge sort
- Cycle detection using Floyd's slow and fast pointers

### Complexity

| Operation | Time complexity |
| --- | --- |
| Insert at beginning | O(1) |
| Insert at end | O(n) |
| Insert/delete at a position | O(n) |
| Delete from beginning | O(1) |
| Delete from end | O(n) |
| Search/traverse | O(n) |
| Reverse | O(n) |
| Find length/middle | O(n) |
| Merge sort | O(n log n) |
| Cycle detection | O(n) |

Extra space used by the iterative reversal and cycle detection is O(1). Merge sort uses additional stack and node-allocation space associated with recursive sorting.
