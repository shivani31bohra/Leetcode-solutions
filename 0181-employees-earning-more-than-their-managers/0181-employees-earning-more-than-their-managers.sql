# Write your MySQL query statement below
select e.name AS Employee
From Employee e
Join Employee m
ON e.managerId = m.id 
where
e.salary> m.salary;