select 
e.emp_id,
elt.leave_type,
elt.total_leaves
from employee_info as e 
JOIN
emp_leave_info as elt 
ON
e.emp_id=elt.emp_id

where (elt.leave_type='Medical Leave'
OR
elt.leave_type='Casual leave')
AND elt.total_leaves>10;
