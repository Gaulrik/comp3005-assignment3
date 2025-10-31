-- db/01_schema.sql
-- Student table per assignment specs
CREATE TABLE IF NOT EXISTS students (
  student_id       SERIAL PRIMARY KEY,
  first_name       TEXT NOT NULL,
  last_name        TEXT NOT NULL,
  email            TEXT NOT NULL UNIQUE,
  enrollment_date  DATE
);
