# College-Level Problem Code Style

The important-problem files use explicit Java loops and standard library imports so they are easier to read in a classroom or interview-preparation setting.

When studying a file:

1. Read the problem title and Javadoc-style comment.
2. Identify the input, output, and invariant.
3. Trace the example in `run()` or `main()`.
4. Rewrite the method with your own variable names before memorizing it.
5. Check empty, one-element, duplicate, and maximum/minimum cases.

The files prefer readable names and direct loops over streams and lambdas. `ArrayDeque` is used for stack/deque operations where appropriate because it is a standard, allocation-efficient Java collection.
