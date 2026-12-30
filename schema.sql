CREATE TABLE IF NOT EXISTS users(
    user_id VARCHAR(20) PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    department VARCHAR(50) NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    role VARCHAR(20) NOT NULL CHECK (role IN ('STUDENT','ALUMNI','FACULTY')),
    skills TEXT DEFAULT '',
    degrees TEXT DEFAULT '',
);

CREATE TABLE IF NOT EXISTS student_profiles(
    user_id VARCHAR(20) PRIMARY KEY REFERENCES users(user_id) ON DELETE CASCADE,
    batch VARCHAR(20),
    cgpa DOUBLE PRECISION DEFAULT 0.0,
    completed_courses TEXT DEFAULT '',
    research_interests TEXT DEFAULT ''

);

CREATE TABLE IF NOT EXISTS alumni_profiles(
    user_id VARCHAR(20) PRIMARY KEY REFERENCES users(user_id) ON DELETE CASCADE,
    graduation_year INT,
    current_organization VARCHAR(100),
    country VARCHAR(50),
    available_for_mentorship BOOLEAN DEFAULT TRUE

    );
CREATE TABLE IF NOT EXISTS faculty_profiles(
    user_id VARCHAR(20) PRIMARY KEY REFERENCES users(user_id) ON DELETE CASCADE,
    designation VARCHAR(100),
    research_domains TEXT DEFAULT '',
    supervision_available BOOLEAN DEFAULT TRUE

);

CREATE TABLE IF NOT EXISTS bio_collections (
    entry_id SERIAL PRIMARY KEY,
    user_id VARCHAR(20) REFERENCES users(user_id) ON DELETE CASCADE,
    cowoker_id VARCHAR(150) NOT NULL,
    status VARCHAR(20) NOT NULL CHECK (status IN ('ONGOING','COMPLETED'))
);