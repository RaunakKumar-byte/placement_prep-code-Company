SELECT
in.instructor_name as instructor_name,
COUNT(DISTINCT e.enrollment_id) as total_Enrollments,
ROUND(AVG(cf.rating),2) as Average ratings,
SUM(p.amount) as total revenue
FROM
instructors IN
join
courses C 
on in.instructor_id=c.instructor_id
join
enrollments  e  
ON c.course_id=e.course_id
JOIN
payments P
on e.enrollment_id=p.enrollment_id
JOIN
Course_Feedback as cf
on
p.enrollment_id=cf.enrollment_id

where YEAR(e.enrollment_date)=2025 AND p.payment_status="sucess"
GROUP BY 
in.instructor_name,
in.instructor_id,
HAVING
count(DISTINCT enrollment_id)>=20 AND
AVG(cf.rating)>=4.5
order by total_revenue DESC,
instructor_name ASC
LIMIT 5;




