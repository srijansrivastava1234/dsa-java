# Study Notes — 2026-12-17 (Day 5)

## What I Did Today

- Blind re-solve (zero hints): **LC 217 Contains Duplicate** (`ContainsDuplicateBlind.java`) — all 6 tests passed in one run.
- Re-attempt (needs clean re-solve with autocomplete off): **LC 242 Valid Anagram** (`AnagramBlind.java`).
- Solved with hints: **LC 1 Two Sum** (`TwoSum.java`) — all 6 tests passed in one run.
- Core Java OOP practice: `BankAccount.java` (`private balance`, `static totalAccounts`, `==` vs `.equals()`).
- Linux practice in Git Bash: `head`, `tail`, `grep -v`, `wc -l`, `find`, `chmod`.

## Patterns & Concepts Learned

- **LC 217 — `HashSet` (Seen-Set Lookup):** Use when we only need to check whether an element has already appeared (return `true` immediately on a repeat, else `false`). `O(n)` **average** time, `O(n)` space.
- **LC 242 — `HashMap` (Frequency Count):** Check `s.length() != t.length()` first — if lengths differ, they cannot be anagrams (otherwise a shorter string whose letters exist in a longer one can wrongly pass Loop 2, e.g. `"dogbaddog"` vs `"dagbo"`).
- **LC 1 — `HashMap` (`value -> index`):** Since we need the **indices** of a pair summing to `target`, compute `need = target - nums[i]` and check `containsKey(need)` **before** calling `put(nums[i], i)`. Otherwise, when `need == nums[i]` (e.g. `{3, 2, 4}`, `target = 6` at `i = 0`), it wrongly matches index `0` with itself `[0, 0]`.
- **OOP (`BankAccount`):**
  - _Instance_ field/method = each object gets its own copy (`a.balance` vs `b.balance`). _(corrected)_
  - _`static`_ field/method = one shared copy owned by the class (`BankAccount.totalAccounts`). _(corrected)_
  - `==` compares memory addresses; `.equals()` compares string/object content.
  - `private` protects fields so changes only go through validated `public` methods.
- **Linux commands (Git Bash):**
  - `head -n N` / `tail -n N`: first / last `N` **lines** of a file. _(corrected)_
  - `grep -v "word" file`: **hides** lines containing `"word"` and prints the rest; add `| wc -l` to count them. _(corrected)_
  - `find path -name "*.java"`: finds **files by name** inside folders (unlike `grep`, which searches text inside files). _(corrected)_
  - `chmod 700` = `rwx------` (owner only); `chmod 600` = `rw-------` (owner read/write, e.g. SSH keys). On Windows NTFS, Git Bash only simulates `chmod` (`run.sh` stayed `-rw-r--r--`).

## Mistakes I Made Today

- Wrote `nums[i] - target` instead of `target - nums[i]` in LC 1 notes and explanation.
- Missed closing braces (`}` before `getBalance()`, empty `try{}` in `BankAccount.java`).
- Left autocomplete-assisted lines (`!containsKey`, `remove`) in `AnagramBlind.java` without knowing what they did — queued clean re-solve for `2026-12-18`.
- Mixed up `static` (thought "changes over time"), `grep -v` (typed `grep vi`), and `find` vs `grep`.

## Next (2026-12-18)

- Blind re-solves (autocomplete OFF): **LC 242**, **LC 1**.
- Start SQL (`sqlite3` install or LeetCode SQL 50).
