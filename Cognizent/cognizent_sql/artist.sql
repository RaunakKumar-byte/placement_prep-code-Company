SELECT
ar.artist_name,
COLESCE(count(f.follower_id),0) as no_of_followers
from
artists ar 
left JOIN
follower f
on ar.artist_id=f.artist_id

and Year(f.follow_date)>=2018
GROUP BY 
ar.artist_id,
ar.artist_name
order  BY
ar.artist_name;