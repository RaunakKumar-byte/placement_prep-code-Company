SELECT
ch.channel_name,
count(p.program_id) as total_program
from
channels ch 
join
programmes p 
on ch.channel_id=p.channel_id
group by 
ch.channel_id,
ch.channel_name;