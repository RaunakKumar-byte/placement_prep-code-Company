SELECT
DATE_FORMATE(orderDate, '%b') as Months,
COUNT(OrderId) as order_in_month,
SUM(Amount) as Total_sales_Month
from
Orders 
group by 
DATE_FORMATE(orderDate,'%b'), MONTH(orderDate)
order by month(orderDate);