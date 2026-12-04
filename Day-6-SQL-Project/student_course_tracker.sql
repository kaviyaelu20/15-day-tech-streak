-- Project: Student Course Tracker

-- 1. Create Students table
CREATE TABLE Students (
    student_id INTEGER PRIMARY KEY,
    name TEXT NOT NULL,
    email TEXT UNIQUE,
    year INTEGER
);

-- 2. Create Courses table
CREATE TABLE Courses (
    course_id INTEGER PRIMARY KEY,
    course_name TEXT NOT NULL,
    duration_weeks INTEGER
);

-- 3. Create Enrollments table
CREATE TABLE Enrollments (
    enrollment_id INTEGER PRIMARY KEY,
    student_id INTEGER,
    course_id INTEGER,
    FOREIGN KEY (student_id) REFERENCES Students(student_id),
    FOREIGN KEY (course_id) REFERENCES Courses(course_id)
);

-- 4. Insert student records
INSERT INTO Students (student_id, name, email, year)
VALUES
(1, 'Kaviya', 'kaviya@example.com', 2),
(2, 'Hema', 'hema@example.com', 2),
(3, 'Arun', 'arun@example.com', 1),
(4, 'Priya', 'priya@example.com', 1),
(5, 'Rahul', 'rahul@example.com', 3);

-- 5. Insert course records
INSERT INTO Courses (course_id, course_name, duration_weeks)
VALUES
(101, 'SQL Foundations', 2),
(102, 'Web Development', 4),
(103, 'Python Programming', 3);

-- 6. Insert enrollment records
INSERT INTO Enrollments (enrollment_id, student_id, course_id)
VALUES
(1, 1, 101),
(2, 1, 103),
(3, 2, 102),
(4, 3, 101),
(5, 4, 103),
(6, 5, 102);

-- 7. Display all students
SELECT * FROM Students;

-- 8. Display only student names
SELECT name FROM Students;

-- 9. Display students in Year 2
SELECT * FROM Students
WHERE year = 2;

-- 10. Display students alphabetically
SELECT * FROM Students
ORDER BY name ASC;

-- 11. Display only the first two students
SELECT * FROM Students
LIMIT 2;

-- 12. Add a new student
INSERT INTO Students (student_id, name, email, year)
VALUES (6, 'Divya', 'divya@example.com', 2);

-- 13. Update a student's year
UPDATE Students
SET year = 3
WHERE student_id = 2;

-- 14. Delete a student record
DELETE FROM Students
WHERE student_id = 6;

-- 15. Verify the changes
SELECT * FROM Students;


-- 16. Count total students
SELECT COUNT(*) AS total_students
FROM Students;

-- 17. Calculate average student year
SELECT AVG(year) AS average_year
FROM Students;

-- 18. Find minimum student year
SELECT MIN(year) AS minimum_year
FROM Students;

-- 19. Find maximum student year
SELECT MAX(year) AS maximum_year
FROM Students;

-- 20. Count students in each year
SELECT year, COUNT(*) AS student_count
FROM Students
GROUP BY year
ORDER BY year;

-- 21. Join Students, Enrollments and Courses
SELECT Students.name, Courses.course_name
FROM Enrollments
INNER JOIN Students
    ON Enrollments.student_id = Students.student_id
INNER JOIN Courses
    ON Enrollments.course_id = Courses.course_id;
