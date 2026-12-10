select
u.name,
u.email,
count(d.delivary_id) as delivary_count,
ROUND(sum(d.delivary_fee),2 )as total_delivary_fee
FROM
USER u 
JOIN
orders o 
on
u.user_id=o.user_id

join
delivaeries d
u.order_id=d.order_id
group by 
u.user_id,
u.name,
u.email
HAVING
count(d.delivary_id)>=1;