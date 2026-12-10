SELECT
u.name as customer_name,
u.email,
count(DISTINCT o.order_id) as Order_Count,
coalesce(count(r.user_id),0)as review_count
FROM
users u
LEFT JOIN
orders o
on u.user_id=o.user_id
LEFT join
reviews r 
ON u.user_id=r.user_id
group by 
u.user_id,
u.email,
u.name

order by u.name ASC