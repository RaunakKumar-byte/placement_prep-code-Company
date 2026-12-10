SELECT
    r.restaurant_name,
    r.city,
    count(DISTINCT o.order_id) as total orders,
    AVG(ra.rating) as Average Ratings,
    SUM(O.order_amount) as total Revenue

    from resturants rt 
    join
    orders o 
    on rt.resturent_id=o.resturent_id
    JOIN
    payments P 
    ON
    o.order_id=p.order_id

    join ratings ra
    on p.order_id=r.order_id
    where p.payment_status="Sucesss" AND YEAR(o.order_date)=2025
    GROUP BY 
    r.restaurant_id,
    r.restaurant_name,
    r.city
    HAVING
    COUNT(DISTINCT o.order_id)>=10
    AND AVG(r.rating)>=4
    ORDER BY
    total_revenue DESC,
    resturant_name ASC
    LIMIT 5;




