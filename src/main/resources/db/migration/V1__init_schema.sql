

CREATE TABLE IF NOT EXISTS courses (
    id VARCHAR(36) PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    description TEXT
);

CREATE TABLE IF NOT EXISTS offerings (
    id VARCHAR(36) PRIMARY KEY,
    course_id VARCHAR(36) NOT NULL,
    teacher_id VARCHAR(36) NOT NULL,
    title VARCHAR(255) NOT NULL,
    capacity INT NOT NULL,
    booked_count INT DEFAULT 0,
    FOREIGN KEY (course_id) REFERENCES courses(id)
);

CREATE TABLE IF NOT EXISTS sessions (
    id VARCHAR(36) PRIMARY KEY,
    offering_id VARCHAR(36) NOT NULL,
    teacher_id VARCHAR(36) NOT NULL,
    start_time DATETIME NOT NULL,
    end_time DATETIME NOT NULL,
    FOREIGN KEY (offering_id) REFERENCES offerings(id)
);

CREATE TABLE IF NOT EXISTS bookings (
    id VARCHAR(36) PRIMARY KEY,
    offering_id VARCHAR(36) NOT NULL,
    parent_id VARCHAR(36) NOT NULL,
    booked_at DATETIME NOT NULL,
    FOREIGN KEY (offering_id) REFERENCES offerings(id),
    UNIQUE KEY unique_parent_offering (parent_id, offering_id)
);

CREATE INDEX idx_sessions_time ON sessions (start_time, end_time);
CREATE INDEX idx_bookings_parent ON bookings (parent_id);
