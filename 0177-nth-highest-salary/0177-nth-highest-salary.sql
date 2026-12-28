CREATE FUNCTION getNthHighestSalary(N INT) RETURNS INT
BEGIN  SET N = N-1;
  RETURN (
  
        SELECT DISTINCT salary from Employee 
        ORDER BY salary  desc 
        limit 1 offset N
     
  );
END