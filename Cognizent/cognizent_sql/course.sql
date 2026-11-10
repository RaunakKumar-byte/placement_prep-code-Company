select 
c.courses_id as "Course ID",
c.name as "Course Name",
s.day as "Day",
s.starttime as "Start Time"
FROM
course as c
join
section as sc
on c.course_id=s.course_id
JOIN
schedule as s
on sc.schedule_id=s.schedule_id
where s.day='wed';
