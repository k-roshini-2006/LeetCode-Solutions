-- Write your PostgreSQL query statement below
select e.employee_id ,e.name,
count(x.reports_to) as reports_count,round(avg(x.age)::numeric) as average_age
from Employees e join Employees x on e.employee_id=x.reports_to 
group by e.employee_id,e.name 
order by e.employee_id;