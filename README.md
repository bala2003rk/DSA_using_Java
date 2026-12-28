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

The linked-list section also contains:

- [Linked_list/Doubly_Linked_list.java](Linked_list/Doubly_Linked_list.java): doubly linked list
- [Linked_list/Singly_Circular_Linked_list.java](Linked_list/Singly_Circular_Linked_list.java): singly circular linked list
- [Linked_list/Doubly_Circular_Linked_list.java](Linked_list/Doubly_Circular_Linked_list.java): doubly circular linked list

Each implementation provides the same core set of operations: beginning/end/position insertion and deletion, clear, node-value update, display, contains/search/position lookup, reverse, length, middle node, sort, and cycle detection. Circular lists use tail links that wrap back to `head`.

### Linked-list variants

| Variant | Each node links to | End behavior |
| --- | --- | --- |
| Singly linked | Next node | Last node points to `null` |
| Doubly linked | Previous and next nodes | Ends point to `null` |
| Singly circular | Next node | Last node points to `head` |
| Doubly circular | Previous and next nodes | Both ends wrap to the opposite end |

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

## Other Data Structure Families

The repository also contains Stack, Queue, Hash Table, Tree, Graph, and Trie sections. Queue includes queue variants such as array/circular queue, deque, and priority queue/heap.

| Folder | Contents |
| --- | --- |
| [Stack](Stack/) | Array and linked-stack implementations, plus important-problem index |
| [Queue](Queue/) | Array/circular queue, deque, and priority queue implementations |
| [Hash_Table](Hash_Table/) | Separate-chaining hash table implementation |
| [Tree](Tree/) | Binary search tree implementation |
| [Graph](Graph/) | Adjacency-list graph implementation |
| [Trie](Trie/) | Standard trie implementation |

Each family has an `Implementation` folder and an `Important_Problems` folder with 50 indexed interview topics. The initial problem files compile and provide runnable family demonstrations; implementations of each named algorithm can be expanded problem by problem.

Extra space used by the iterative reversal and cycle detection is O(1). Merge sort uses additional stack and node-allocation space associated with recursive sorting.
