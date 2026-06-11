CREATE DATABASE studentdbs;
USE studentdbs;
CREATE TABLE students (
    rollno INT PRIMARY KEY,
    name VARCHAR(50),
    marks INT
);
INSERT INTO students VALUES (1,'Swathinath',95);
INSERT INTO students VALUES (2,'Arun',88);
SELECT * FROM students;


