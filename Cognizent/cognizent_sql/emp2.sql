select 
e.emp_id,
e.emp_name,
d.dept_name,
sl.basic
from 
employee_info as e 
JOIN
dept_info as d 
on 
e.dept_id=d.dept_id 
JOIN
e.employee_category=s.employee_category
where d.dept_name='HR';