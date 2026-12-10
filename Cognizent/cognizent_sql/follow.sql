SELECT
u.user_id,
u.first_name,
u.last_name,
COUNT(f.following_id) as following_count
FROM
user u 
 JOIN
follow_table f 
on u.user_id=f.follower_id 
group by 
u.user_id,u.first_name,u.last_name
HAVING
COUNT(f.following_id)>=5
order BY
following_count desc;

