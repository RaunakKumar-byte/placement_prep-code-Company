select
empid as 'Employee ID',
emp_name as 'Employee Name'
from
employee_info
where yrs_of_exp > 5 AND
        joining_dt>'2001-01-01';