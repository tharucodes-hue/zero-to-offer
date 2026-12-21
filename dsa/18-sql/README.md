# 18. SQL

**Priority:** P2

## What the Pattern Is

SQL interview problems test relational querying: joins, grouping (`GROUP BY` + `HAVING`), NULL-safe filtering, self-joins, CTEs (`WITH`), and window functions (`ROW_NUMBER`, `RANK`, `DENSE_RANK`, `LAG`, `LEAD`).

## When to Use It

- Top-N per group or Nth highest value (`DENSE_RANK()` / `ROW_NUMBER()` over `PARTITION BY`).
- Detecting consecutive rows or comparing adjacent dates (`LAG`/`LEAD` or `JOIN` with date interval).
- Aggregating rates/ratios with conditional `SUM(CASE WHEN ... THEN 1 ELSE 0 END)`.

## Standard Template in Java

```sql
-- Top-N per department using CTE + DENSE_RANK
WITH ranked AS (
    SELECT
        e.name,
        e.salary,
        d.name AS department,
        DENSE_RANK() OVER (
            PARTITION BY e.departmentId
            ORDER BY e.salary DESC
        ) AS rnk
    FROM Employee e
    JOIN Department d ON e.departmentId = d.id
)
SELECT department, name, salary
FROM ranked
WHERE rnk <= 3;
```

*(Store SQL solutions in `solutions/` as `.sql` files, or write JDBC/SQL notes alongside DBMS practice.)*

## Common Mistakes

- Confusing `RANK()` (leaves gaps on ties: 1, 1, 3) with `DENSE_RANK()` (no gaps: 1, 1, 2) and `ROW_NUMBER()`.
- Filtering `WHERE` instead of `HAVING` on aggregated values, or filtering the right-hand table of a `LEFT JOIN` in `WHERE` (turning it into an `INNER JOIN`).
- Returning `NULL` vs an empty set on `Second Highest Salary` (wrap in `MAX(...)` or outer `SELECT (...)`).

## 3 Interview Tips

1. State the difference between `WHERE` (filters rows before grouping) and `HAVING` (filters groups after aggregation).
2. Always check what happens when a group has ties or zero matching rows (`LEFT JOIN` + `COALESCE`).
3. Prefer readable CTEs (`WITH ...`) over deeply nested subqueries.
