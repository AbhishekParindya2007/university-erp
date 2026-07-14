-- Microsoft Azure SQL schema. Hibernate can also create/update these tables automatically.
CREATE TABLE app_users (
 id BIGINT IDENTITY(1,1) PRIMARY KEY, full_name VARCHAR(100) NOT NULL,
 email VARCHAR(150) NOT NULL, password_hash VARCHAR(100) NOT NULL,
 role VARCHAR(20) NOT NULL DEFAULT 'ADMIN', created_at DATETIME2 NOT NULL DEFAULT SYSUTCDATETIME(),
 CONSTRAINT UQ_AppUser_Email UNIQUE(email)
);
CREATE TABLE students (
 id BIGINT IDENTITY(1,1) PRIMARY KEY, student_id VARCHAR(50) NOT NULL,
 full_name VARCHAR(150) NOT NULL, email VARCHAR(150) NOT NULL,
 faculty VARCHAR(100), year_of_study VARCHAR(30), phone_number VARCHAR(30),
 CONSTRAINT UQ_Student_ID UNIQUE(student_id), CONSTRAINT UQ_Student_Email UNIQUE(email)
);
CREATE TABLE courses (
 id BIGINT IDENTITY(1,1) PRIMARY KEY, course_name VARCHAR(150) NOT NULL,
 course_code VARCHAR(50), description VARCHAR(500), credits INT DEFAULT 3,
 faculty VARCHAR(100), start_date DATE, end_date DATE, is_active BIT DEFAULT 1,
 CONSTRAINT UQ_Course_Code UNIQUE(course_code)
);
CREATE TABLE exams (
 id BIGINT IDENTITY(1,1) PRIMARY KEY, exam_code VARCHAR(50), course_name VARCHAR(150),
 exam_type VARCHAR(50), max_marks INT, exam_date DATE, duration INT,
 venue VARCHAR(150), status VARCHAR(30), CONSTRAINT UQ_Exam_Code UNIQUE(exam_code)
);
CREATE TABLE attendance (
 id BIGINT IDENTITY(1,1) PRIMARY KEY, student_id VARCHAR(50), student_name VARCHAR(150),
 course_name VARCHAR(150), attendance_date DATE, status VARCHAR(30), remarks VARCHAR(255)
);
