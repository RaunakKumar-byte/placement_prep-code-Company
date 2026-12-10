SELECT
    m.movie_name,
    m.language,
    COUNT( b.booking_id) as Total Booking,
    SUM(b.total_amount) as total_revenue
FROM
movies m 
JOIN
shows s 
on m.movie_id=s.movie_id
JOIN
Bookings b 
on s.show_id=b.show_id
where
year(s.show_date)=2025 
group by  
m.movie_name,
m.movie_id,
m.language
HAVING
SUM(b.total_amount)>100000
order by 
total_revenue desc;

