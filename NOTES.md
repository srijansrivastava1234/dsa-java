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

# Study Notes — 2026-12-18 (Day 6)

## What I Did Today

- Blind-verified (Copilot OFF): **LC 242 Valid Anagram** (`AnagramBlind.java`) & **LC 1 Two Sum** (`TwoSumBlind.java`).
- Solved with hints (re-solve due 2026-12-19): **LC 49 Group Anagrams** (`GroupAnagram.java`), **Prefix Sum** (`PrefixSum.java`).
- SQL Day 1 (PostgreSQL, LeetCode SQL 50): **LC 1757**, **LC 584**, **LC 595**, **LC 1148**.

## Patterns & Concepts Learned

- **LC 49 — Group Anagrams (`HashMap<String, List<String>>`):** Time is **`O(n * k log k)`** _(corrected from `O(n log n)`)_ because we have `n` words and sort each length-`k` word (`O(k log k)`). Adding `key` instead of `s` would print the sorted strings (`[[aet, aet]]`) instead of the original words.
- **Prefix Sum (`Range Sum`):** Subtract `prefix[l - 1]` instead of `prefix[l]` so `nums[l]` _(corrected from `prefix[l]`)_ stays included. Handle `l == 0` separately (`return prefix[r]`) because `prefix[-1]` crashes.
- **SQL `NULL` (LC 584):** `NULL` is a missing/unknown value, so `referee_id != 2` evaluates to **`UNKNOWN`** and `WHERE` drops it — add `OR referee_id IS NULL`. _(corrected)_
- **SQL Keywords (LC 1148):** `DISTINCT` = remove duplicate rows; `AS` = rename output column; `ORDER BY` = sort ascending/descending. _(added)_

## Mistakes I Made Today

- Tried jumping into code before understanding the logic (LC 49 & Prefix Sum).
- Misclicked Shift in LC 595 (`area >+3000000` instead of `>= 3000000`), silently dropping exact `3,000,000` boundary cases.
- Forgot `prefix[0] = nums[0];` and wrote `O(n)` for LC 49 without tracing `Arrays.sort`.

# Study Notes — 2026-12-22 (Day 9)

- **LC 121 (Buy & Sell Stock):** Blind-verified; Time = `O(N)`, Space = `O(1)` (ony 3 (constant space used)).
- **LC 704 (Binary Search):** Why `while (l <= r)` and `l = mid + 1` / `r = mid - 1`? Time = `O(logn)`.
- **SQL LC 596 (`GROUP BY` / `HAVING`):** Why `HAVING COUNT(*) >= 5` instead of `WHERE`?(WHERE can not group)
- **Mistakes today:** Said O(N) space for LC 121 (actually O(1) — only 3 ints) and O(N) time for Binary Search (actually O(log n)).
  Initially wrote l = mid / r = mid (infinite loop on {5, 7}) and while (l < r) (skips {7}).
  Put mid = (l + r) / 2 outside the while loop, wrote = instead of ==, and returned mid instead of -1.
  Typos (BinarySerarch, nums[min]).

# Study Notes — 2026-12-24 (Day 10)

- **LC 704 (Binary Search):** Why `l + (r - l) / 2` instead of `(l + r) / 2`? Java int max is 2,147,483,647 (~2.14 × 10^9). Suppose l = 1.5 × 10^9 and r = 2.0 × 10^9:

(l + r) / 2 adds l + r = 3.5 × 10^9 first → overflows int into a negative number → nums[mid] crashes!
l + (r - l) / 2 subtracts first (0.5 × 10^9, never overflows!), halves it (0.25 × 10^9), adds to l → 1.75 × 10^9 safely

- **LC 35 (Search Insert):** Why does `return l;` give the insert index when target is missing? so we know the number smaller then the target present in the array
- **SQL LC 1378 (`LEFT JOIN` vs `INNER JOIN`):**
  INNER JOIN: keeps only rows that match in both tables.
  LEFT JOIN: keeps every row from the left table, filling NULL when the right table has no match.
- **Mistakes today:** typed `r - 1` instead of `r - l`, `SerarchInsert` typo.

## 2026-12-25 (Day 11)

- **LC 35 Search Insert Position (Blind):** `O(log n)` time, `O(1)` space. Watch `r = mid - 1` when `nums[mid] > target` and `l = mid + 1` when `nums[mid] < target`.
- **LC 74 Search a 2D Matrix:** `O(log(m * n))` time, `O(1)` space. Virtual 1D index: `row = mid / n`, `col = mid % n`.
- **SQL 50 — LC 1581:** `LEFT JOIN` + `WHERE t.transaction_id IS NULL` + `GROUP BY v.customer_id`.
- **SQL 50 — LC 197:** Self-join `Weather w1 JOIN Weather w2` on `w1.recordDate = w2.recordDate + INTERVAL '1 day'` (PostgreSQL) / `DATEDIFF = 1` (MySQL).

## 2026-12-26 (Day 12)

- **LC 875 Koko Eating Bananas (Guided — blind re-solve due 2026-12-28):** `O(n log M)` time (`M = max(piles)`), `O(1)` space. Binary search on answer `l = 1..max(piles)`; `long hours += (p + mid - 1L) / mid`.
- **1-Week Blind Reviews Cleared:** `LC 1 Two Sum` (`TwoSumReview.java`, `O(n)` / `O(n)`) & `LC 242 Valid Anagram` (`AnagramReview.java`, `O(n)` / `O(k)`).
- **Networking Stage 1 (0 -> Basics):** Packets, Client/Server, MAC (local hop) vs IP (end-to-end), Private (`192.168/10/172.16-31`) vs Public + ISP CGNAT, DNS (`53`), Ports, TCP (reliable: HTTP/login/downloads) vs UDP (fast: live voice/gaming), 3-way handshake (`SYN`, `SYN-ACK`, `ACK`), 4-layer TCP/IP model, CIDR (`/24` = 256/254, `/20` = 4096/4094).
- **Linux / WSL2 Setup Done:** Installed Ubuntu in WSL2 + `iproute2`, `dnsutils`, `traceroute`, `nmap 7.98`, `tcpdump`, `curl`. Ran live `tracert`, `curl.exe -I`, `ip -brief addr`, `ss -tulpn`, `dig`, `nmap -sT` (`127.0.0.1` vs `127.0.0.53:53`), and `tcpdump` ICMP capture.


## 2026-12-27 (Day 13)
- **LC 20 Valid Parentheses:** `O(n)` time, `O(n)` space. `ArrayDeque<Character>` stack; return `stack.isEmpty()` to catch unclosed brackets like `"(("`.
- **LC 153 Find Min in Rotated Sorted Array:** `O(log n)` time, `O(1)` space. `while (l < r)` prevents infinite loop when `r = mid`; `nums[mid] > nums[r]` -> `l = mid + 1`, else `r = mid`.
- **Networking Stage 2:** Captured live `~/capture.pcap` (12 packets, 0 dropped). `[S]`=SYN, `[S.]`=SYN-ACK, `[.]`=ACK, `[F.]`=FIN-ACK. Plain HTTP (80) shows full headers/HTML in plaintext; HTTPS (443) encrypts payload via TLS.
- **SQL 50 (PostgreSQL):** LC 577 (`LEFT JOIN` + `OR b.bonus IS NULL`, 21/21) & LC 1661 (self-join + `ROUND(AVG(...)::numeric, 3)`, 9/9) -> 10 Accepted total.

## 2026-12-28 (Day 14)
- **LC 875 Koko Eating Bananas (BLIND-VERIFIED #9, Medium):** `O(n log M)` time (`M = max(piles)`), `O(1)` space. Bug caught & fixed: `l` must start at `1` (not `0`, avoids `/ by zero` on `{1}, h=8`).
- **LC 155 Min Stack:** Parked for 2026-12-29 fresh pass.
- **Networking Stage 2 (`tshark`):** Installed `tshark`; parsed `~/capture.pcap` (`-r` read, `-Y` Wireshark filter, `-T fields -e` columns). Extracted `http`, `tcp.flags.syn == 1` (both SYN and SYN-ACK; use `and tcp.flags.ack == 0` for initial SYN only), and `http.user_agent`.
- **SQL 50 (PostgreSQL):** LC 1280 (`CROSS JOIN` + `LEFT JOIN` + `COUNT(e.subject_name)`, 15/15), LC 1934 Medium (`LEFT JOIN` + `ROUND(AVG(CASE WHEN ...), 2)`, 14/14), LC 620 (`id % 2 = 1 AND description <> 'boring' ORDER BY rating DESC`).
- **OverTheWire Bandit:** Cleared Levels `0 -> 3` over SSH port `2220` (`cat readme`, `cat ./-`, `cat "./--spaces in this filename--"`). Passwords saved locally only.

## 2026-12-29 (Day 15)
- **LC 20 Valid Parentheses (BLIND-VERIFIED #10):** `O(n)` time, `O(n)` space. `ArrayDeque<Character>` stack; return `stack.isEmpty()`.
- **LC 153 Find Min in Rotated Sorted Array (BLIND-VERIFIED #11, Medium):** `O(log n)` time, `O(1)` space. `while (l < r)` prevents infinite loop when `r = mid`.
- **LC 155 Min Stack (Medium — blind re-solve due 2026-12-31):** `O(1)` time for all 4 ops, `O(n)` space. Two equal-height stacks (`stack`, `minStack`). Fixed Windows case-only filename mismatch (`minStack.java` -> `MinStack.java`).
- **OverTheWire Bandit:** Cleared Levels `4 -> 6` (`file ./-file*`, `find . -type f -size 1033c ! -executable`, `find / -user bandit7 -group bandit6 -size 33c 2>/dev/null`). Passwords saved locally only.
- **SQL 50 (PostgreSQL):** LC 1075 (`ROUND(AVG(...), 2)`, 8/8) & LC 1251 (`COALESCE(ROUND(... / NULLIF(SUM(u.units), 0), 2), 0)`, 19/19 — `NULLIF` prevents division by zero) -> 15 Accepted total.

## 2026-12-30 (Day 16)
- **LC 121 Best Time to Buy and Sell Stock (1-Week Blind Review CLEARED):** `BuySellStockReview.java`, `O(n)` time, `O(1)` space, 6/6 tests. Must buy before selling (`[7, 1, 5]` -> `4`, not `6`).
- **LC 33 Search in Rotated Sorted Array (Medium — blind re-solve due 2027-01-01):** `SearchRotated.java`, `O(log n)` time, `O(1)` space, 6/6 tests. At each `mid`, one half (`nums[l] <= nums[mid]`) is sorted.
- **LC 3 Longest Substring Without Repeating Characters (Medium — blind re-solve due 2027-01-01):** `SubstringWithoutDup.java`, `O(n)` time, `O(min(n, k))` space, 6/6 tests. Sliding window + `HashSet`; shrink `l` while duplicate exists.
- **OverTheWire Bandit:** Cleared Levels `7 -> 10` (`grep millionth data.txt`, `sort data.txt | uniq -u`, `strings data.txt | grep "=="`). Passwords saved locally only.
- **SQL 50 (PostgreSQL):** LC 1633 (`100.0 * COUNT(DISTINCT user_id) / (SELECT COUNT(*) FROM Users)`, 14/14) & LC 1211 (`rating::numeric / position`, `AVG(CASE WHEN rating < 3 THEN 100.0 ELSE 0 END)`, 14/14) -> 17 Accepted total.

## 2026-12-31 (Day 17)
- **Signatures & `main()` Template:** Return type from the final sentence (`int`, `boolean`, `int[]`, `List<...>`); `main()` runs inline tests + `try/catch` for `null`.
- **LC 704 Binary Search (1-Week Review CLEARED):** `BinarySearchReview.java`, `O(log n)` time, `O(1)` space. Fixed `r = nums.length - 1` + `while (l <= r)` (caught first-element miss `{1,2,3}/1`).
- **LC 155 Min Stack (BLIND-VERIFIED #12, Medium):** `MinStackBlind.java`, `O(1)` all 4 ops, `O(n)` space.
- **LC 11 Container With Most Water (BLIND-VERIFIED #13, Medium):** `MaxArea.java`, `O(n)` time, `O(1)` space, written 100% independently (signature + body + `main()`). Move shorter wall inward (`l++` if `height[l] < height[r]`).
- **OverTheWire Bandit:** Reached `bandit12` (`base64 -d`, `tr` ROT13). Going forward: solve without spoon-fed commands.
- **SQL 50 (PostgreSQL):** LC 1193 Monthly Transactions I (Medium, 16/16, `TO_CHAR` + `SUM(CASE WHEN ... ELSE 0 END)`) -> 18 Accepted total.

## 2027-01-01 (Day 18)
- **LC 33 Search in Rotated Sorted Array (BLIND-VERIFIED #14, Medium):** `SearchRotatedBlind.java`, `O(log n)` time, `O(1)` space, 6/6 tests.
- **LC 3 Longest Substring Without Repeating Characters (BLIND-VERIFIED #15, Medium):** `LongestSubstringBlind.java`, `O(n)` time, `O(min(n, k))` space, 6/6 tests.
- **OverTheWire Bandit `12 -> 13`:** Unwrapped nested binary archive (`xxd -r`, `file`, `gunzip`, `bunzip2`, `tar -xf`) to reach `bandit13`.
- **Recall fixes:** `LC 11` is `O(n)` time / `O(1)` space; `CASE WHEN` without `ELSE 0` returns `NULL`; `LC 35` returns letter `l` (not digit `1`).
- *(SQL skipped today by choice — at `18 / 50`. Planned day off tomorrow `2027-01-02`.)*
