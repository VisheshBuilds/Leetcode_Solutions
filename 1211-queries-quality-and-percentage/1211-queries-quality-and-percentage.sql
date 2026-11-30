# Write your MySQL query statement below
Select query_name,
ROUND(AVG(rating/position),2)
as quality,
-- ROUND(SUM(CASE WHEN rating<3 THEN 1 ELSE 0 END )*100/COUNT(*),2)
ROUND(AVG(rating<3)*100,2)
as poor_query_percentage
From Queries as q
Group By query_name