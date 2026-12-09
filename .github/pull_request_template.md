## Summary
<!-- Describe what changed and why. Keep the scope focused. -->

## Change type
- [ ] New DSA solution or fundamentals exercise
- [ ] Bug fix
- [ ] Regression test or CI improvement
- [ ] Documentation or repository maintenance

## Problem and implementation
<!-- For LeetCode work: provide the official problem number/link and explain the pattern or invariant. -->
<!-- For fixes: explain the previous failure and the new behavior. -->

## Correctness and complexity
- [ ] Preconditions, edge cases, and mutation behavior are explained.
- [ ] Time and auxiliary-space complexity are accurate, including recursion/stack costs.
- [ ] Boundary cases (empty, singleton, duplicates, extremes) are covered where relevant.
- [ ] A brute-force oracle or invariant-based check is included when useful.

## Verification
- [ ] `python scripts/validate_repository.py`
- [ ] `python scripts/verify_java.py`
- [ ] Relevant edge cases covered by assertion-based regression tests
- [ ] Generated indexes updated (if catalog/topics changed)
- [ ] Existing implementations and notes preserved

**Test evidence:**
<!-- Include exact commands and results. Mark unrun checks explicitly; do not claim LeetCode Accepted without evidence. -->

## Review checklist
- [ ] Java 17+ compatibility and clear naming
- [ ] No duplicate canonical LeetCode ID or invented problem number
- [ ] No unrelated file changes or generated build artifacts
- [ ] No secrets or personal data added
- [ ] Relevant README links resolve
- [ ] CI passes before merge

## Notes for reviewers
<!-- Mention limitations, intentionally unchanged behavior, follow-ups, and relevant dry runs. -->