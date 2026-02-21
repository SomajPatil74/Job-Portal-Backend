-- ===============================
-- Job Portal Database Schema
-- ===============================

-- ===============================
-- USERS TABLE
-- ===============================
CREATE TABLE users (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(20) NOT NULL
);

-- ===============================
-- JOBS TABLE
-- ===============================
CREATE TABLE jobs (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(255) NOT NULL,
    description TEXT NOT NULL,
    company VARCHAR(255) NOT NULL
);

-- ===============================
-- APPLICATIONS TABLE
-- ===============================
CREATE TABLE applications (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    job_id BIGINT NOT NULL,
    status VARCHAR(20) DEFAULT 'PENDING',

    CONSTRAINT fk_user
        FOREIGN KEY (user_id)
        REFERENCES users(id)
        ON DELETE CASCADE,

    CONSTRAINT fk_job
        FOREIGN KEY (job_id)
        REFERENCES jobs(id)
        ON DELETE CASCADE,

    CONSTRAINT unique_application
        UNIQUE (user_id, job_id)
);

CREATE INDEX idx_user_email ON users(email);
CREATE INDEX idx_job_title ON jobs(title);
CREATE INDEX idx_application_status ON applications(status);