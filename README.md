# DSA in Java (NeetCode 150 Track)

Personal practice repo for core DSA patterns (Java), SQL 50 (PostgreSQL), Networking & Linux (WSL2), Core Java/OOP, and daily study notes (`NOTES.md`).

## How to Run
```bash
javac FileName.java
java FileName
```
*(Or click `Run` above `main()` with RedHat Java in VS Code.)*

---

## Progress Summary (as of 2027-01-01 | Day 18, Week 3)
- **Blind-Verified DSA (15):**
  - `LC 217` — Contains Duplicate (`ContainsDuplicateBlind.java`)
  - `LC 242` — Valid Anagram (`AnagramBlind.java`, 1-wk CLEARED)
  - `LC 1` — Two Sum (`TwoSumBlind.java`, 1-wk CLEARED)
  - `LC 49` — Group Anagrams (`GroupAnagramBlind.java`)
  - `Prefix Sum` — Range Sum Query (`PrefixSumBlind.java`)
  - `LC 121` — Best Time to Buy and Sell Stock (`BuySellStockBlind.java`, 1-wk CLEARED)
  - `LC 704` — Binary Search (`BinarySearchBlind.java`, 1-wk CLEARED)
  - `LC 35` — Search Insert Position (`SearchIndexBlind.java`)
  - `LC 875` — Koko Eating Bananas (`KokoBananaBlind.java`) — *Medium*
  - `LC 20` — Valid Parentheses (`ValidParenthesisBlind.java`)
  - `LC 153` — Find Min in Rotated Sorted Array (`FindMinRotatedBlind.java`) — *Medium*
  - `LC 155` — Min Stack (`MinStackBlind.java`) — *Medium*
  - `LC 11` — Container With Most Water (`MaxArea.java`) — *Medium*
  - `LC 33` — Search in Rotated Sorted Array (`SearchRotatedBlind.java`) — *Medium*
  - `LC 3` — Longest Substring Without Repeating Characters (`LongestSubstringBlind.java`) — *Medium*
- **Accepted / Guided DSA (1):**
  - `LC 74` — Search a 2D Matrix (`Search2DMatrix.java`) — *Accepted on LeetCode (0 ms)*
- **SQL 50 (18):** `LC 1757`, `584`, `595`, `1148`, `596`, `1378`, `1581`, `197`, `577`, `1661`, `1280`, `1934` (Med), `620`, `1075`, `1251`, `1633`, `1211`, `1193` (Med)
- **Networking, Linux & Security Labs (WSL2 Ubuntu):**
  - Stage 1 Foundations: packets, IP/MAC, private/public + CGNAT, DNS, ports, TCP/UDP, 3-way handshake, TCP/IP model, CIDR.
  - Stage 2 Tools: `ip`, `ss`, `dig`, `nmap 7.98`, `tcpdump` (`.pcap` capture), `tshark` (Wireshark-syntax filters).
  - OverTheWire Bandit: Levels `0 -> 13` cleared (SSH port `2220`).
- **Core Java / OOP:** `BankAccount.java`, `FindMax` (`practice.java`)
- **Baseline Arrays / Two Pointers:** `Palindrome.java`, `zero.java`, `pair.java`, `Slidingwindow.java`, `Duplicate.java`

---

## Day-by-Day Log
- **Days 1–4:** Baseline arrays, 2P, OOP (`BankAccount.java`), blind `LC 217`, `LC 242`, `LC 1`.
- **Day 5 (`2026-12-18`):** `LC 49`, `PrefixSum`, SQL `LC 1757`, `584`, `595`, `1148`.
- **Days 6–8 (`2026-12-19` to `2026-12-20`):** Blind `LC 49` & `PrefixSum`, `LC 121`, `LC 1742`.
- **Days 9–10 (`2026-12-22`, `2026-12-24`):** Blind `LC 121`, `LC 704`, `LC 35`, SQL `LC 596`, `1378`.
- **Day 11 (`2026-12-25`):** Blind `LC 35`, `LC 74` (Accepted `0 ms`), SQL `LC 1581`, `197`.
- **Day 12 (`2026-12-26`):** `LC 875`, 1-wk reviews `LC 1` & `LC 242`, WSL2 Ubuntu + toolkit, Networking Stage 1, `nmap` & `tcpdump` labs.
- **Day 13 (`2026-12-27`):** `LC 20`, `LC 153`, live `capture.pcap` handshake/HTTP inspection, SQL `LC 577`, `1661`.
- **Day 14 (`2026-12-28`):** Blind `LC 875` (#9), `tshark` filters, SQL `LC 1280`, `1934` (Med), `620`, Bandit `0 -> 3`.
- **Day 15 (`2026-12-29`):** Blind `LC 20` (#10) & `LC 153` (#11, Med), `LC 155 MinStack`, SQL `LC 1075` & `1251` (`NULLIF`), Bandit `4 -> 6`.
- **Day 16 (`2026-12-30`):** 1-wk review `LC 121`, `LC 33` (Med), `LC 3` (Med), SQL `LC 1633` & `1211`, Bandit `7 -> 10`.
- **Day 17 (`2026-12-31`):** 1-wk review `LC 704`, blind `LC 155` (#12, Med) & `LC 11` (#13, Med, 100% solo), SQL `LC 1193` (Med), Bandit `10 -> 12`.
- **Day 18 (`2027-01-01`):** Blind `LC 33` (#14, Med) & `LC 3` (#15, Med), Bandit `12 -> 13` (nested compression forensics).