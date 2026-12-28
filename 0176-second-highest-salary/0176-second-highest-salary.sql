# Write your MySQL query statement below
select (select DISTINCT salary  from Employee ORDER BY Salary desc limit 1 offset 1)As SecondHighestSalary;