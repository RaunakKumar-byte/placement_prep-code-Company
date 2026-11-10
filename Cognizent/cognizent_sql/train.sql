SELECT td.train_id, td.train_name
FROM train_details_tbl td
JOIN train_stations_tbl ts
    ON td.train_to = ts.station_id
WHERE td.train_name LIKE 'M%'
  AND ts.station_name = 'PUNE';