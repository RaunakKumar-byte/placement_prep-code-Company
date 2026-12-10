SELECT
u.user_id,
u.first_name,
u.last_name,
count(DISTINCT f.following_id) as following_count
from users u 
join
followss as f 
ON
u.user_id=f.follower_id
group by 
u.user_id,
u.first_name,
u.last_name
HAVING
count(f.following_id)>=5;