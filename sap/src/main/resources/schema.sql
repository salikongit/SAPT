-- -------------------------------------------
-- Student Analytics Platform canonical schema
-- Run manually on a fresh database if you want
-- to guarantee referential integrity from day 1.
-- -------------------------------------------

CREATE TABLE IF NOT EXISTS users (
    user_id      BIGINT PRIMARY KEY AUTO_INCREMENT,
    name         VARCHAR(120)      NOT NULL,
    email        VARCHAR(150)      NOT NULL UNIQUE,
    password     VARCHAR(255)      NOT NULL,
    role         VARCHAR(20)       NOT NULL,
    created_at   TIMESTAMP         DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS subjects (
    subject_id   BIGINT PRIMARY KEY AUTO_INCREMENT,
    subject_name VARCHAR(80) NOT NULL UNIQUE
);

CREATE TABLE IF NOT EXISTS courses (
    course_id    BIGINT PRIMARY KEY AUTO_INCREMENT,
    code         VARCHAR(50)  NOT NULL UNIQUE,
    name         VARCHAR(120) NOT NULL,
    description  VARCHAR(500)
);

CREATE TABLE IF NOT EXISTS course_subjects (
    course_id  BIGINT NOT NULL,
    subject_id BIGINT NOT NULL,
    PRIMARY KEY (course_id, subject_id),
    CONSTRAINT fk_course_subject_course
        FOREIGN KEY (course_id) REFERENCES courses(course_id)
        ON DELETE CASCADE,
    CONSTRAINT fk_course_subject_subject
        FOREIGN KEY (subject_id) REFERENCES subjects(subject_id)
        ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS students (
    student_id BIGINT      NOT NULL,
    roll_no    VARCHAR(20) NOT NULL UNIQUE,
    course_id  BIGINT      NOT NULL,
    phone      VARCHAR(15),
    address    VARCHAR(255),
    PRIMARY KEY (student_id),
    CONSTRAINT fk_students_user
        FOREIGN KEY (student_id) REFERENCES users(user_id)
        ON DELETE CASCADE,
    CONSTRAINT fk_students_course
        FOREIGN KEY (course_id) REFERENCES courses(course_id)
        ON DELETE RESTRICT
);

CREATE INDEX IF NOT EXISTS idx_students_course ON students(course_id);

CREATE TABLE IF NOT EXISTS marks (
    marks_id   BIGINT PRIMARY KEY AUTO_INCREMENT,
    student_id BIGINT NOT NULL,
    subject_id BIGINT NOT NULL,
    marks      DOUBLE NOT NULL,
    CONSTRAINT uk_marks_student_subject UNIQUE (student_id, subject_id),
    CONSTRAINT fk_marks_student FOREIGN KEY (student_id)
        REFERENCES students(student_id) ON DELETE CASCADE,
    CONSTRAINT fk_marks_subject FOREIGN KEY (subject_id)
        REFERENCES subjects(subject_id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS attendance (
    attendance_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    student_id    BIGINT      NOT NULL,
    subject_id    BIGINT      NOT NULL,
    attendance_date DATE      NOT NULL,
    status        VARCHAR(1)  NOT NULL,
    CONSTRAINT uk_attendance UNIQUE (student_id, subject_id, attendance_date),
    CONSTRAINT fk_attendance_student FOREIGN KEY (student_id)
        REFERENCES students(student_id) ON DELETE CASCADE,
    CONSTRAINT fk_attendance_subject FOREIGN KEY (subject_id)
        REFERENCES subjects(subject_id) ON DELETE CASCADE
);

