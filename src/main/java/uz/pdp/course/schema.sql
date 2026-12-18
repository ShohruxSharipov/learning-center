CREATE TABLE IF NOT EXISTS courses
(
    id              SERIAL PRIMARY KEY,
    name            VARCHAR(255)     NOT NULL,
    level           VARCHAR(20)      NOT NULL,
    price           DOUBLE PRECISION NOT NULL,
    duration_months INT              NOT NULL,
    image           VARCHAR(255)
);

INSERT INTO courses (name, level, price, duration_months)
VALUES ('Java Backend', 'ADVANCED', 1200000, 8),
       ('Python Basics', 'BEGINNER', 800000, 4),
       ('Frontend React', 'INTERMEDIATE', 1000000, 6),
       ('Java Core', 'BEGINNER', 900000, 5);
