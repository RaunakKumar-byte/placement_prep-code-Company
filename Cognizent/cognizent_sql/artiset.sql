SELECT
a.artist_name as Artist,
COALESCE(COUNT(f.flower_id),0) as Followers
FROM
Artist a
LEFT JOIN
Follower f 
on a.artist_id=f.artist_Id
AND YEAR(f.follow_date)>=2028
GROUP BY 
a.artist_name
order  BY
a.artist_name;
