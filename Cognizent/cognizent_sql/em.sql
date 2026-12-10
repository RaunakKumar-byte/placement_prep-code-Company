SELECT
    empid, empName,join_Date
    from employees
    WHERE
    join_Date>= DATE_SUB(CURDATE(), INTERVAL 2 MONTH)
    OR
    MONTH(join_Date) BETWEEN 1 AND 3;