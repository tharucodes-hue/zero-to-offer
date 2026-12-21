# 10. Tries

**Priority:** P2

## What the Pattern Is

A Trie (prefix tree) stores strings character by character along tree edges so shared prefixes share nodes. Insert, search, and prefix queries run in O(L) time where `L` is the word length, independent of the dictionary size.

## When to Use It

- Prefix matching, autocomplete, or longest common prefix across many strings.
- Wildcard search (`.` matching any character) via DFS over Trie nodes.
- Grid word search (`Word Search II`) to prune invalid paths as soon as no dictionary word starts with the current prefix.

## Standard Template in Java

```java
class TrieNode {
    TrieNode[] children = new TrieNode[26];
    boolean isWord = false;
}

void insert(TrieNode root, String word) {
    TrieNode curr = root;
    for (char c : word.toCharArray()) {
        int idx = c - 'a';
        if (curr.children[idx] == null) {
            curr.children[idx] = new TrieNode();
        }
        curr = curr.children[idx];
    }
    curr.isWord = true;
}
```

## Common Mistakes

- Forgetting `isWord = true` (returning true for a prefix that wasn't inserted as a full word).
- Creating a `HashMap` per node when an array of size 26 suffices for lowercase ASCII letters.
- Re-matching the same word repeatedly in `Word Search II` instead of clearing `node.word = null` after finding it.

## 3 Interview Tips

1. Ask about the alphabet size: `TrieNode[26]` is fast and compact for lowercase `a-z`; `HashMap<Character, TrieNode>` handles general Unicode.
2. Compare Trie vs `HashSet`: `HashSet` handles exact lookup well, while Trie excels at prefix queries and backtracking pruning.
3. In `Word Search II`, storing the full `word` at terminal nodes avoids `StringBuilder` overhead during grid DFS.
