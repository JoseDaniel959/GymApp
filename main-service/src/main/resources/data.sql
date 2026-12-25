INSERT INTO users (id, first_name, last_name, username, password, is_active) VALUES
(1,  'John',   'Smith',    'John.Smith',    '$2a$10$42bQTub3bPCqRkYxU6Gww.puRUwudLaph.8hSaFSo1jaFlfLQfnf6', true),
(2,  'Emma',   'Johnson',  'Emma.Johnson',  '$2a$10$42bQTub3bPCqRkYxU6Gww.puRUwudLaph.8hSaFSo1jaFlfLQfnf6', true),
(3,  'Carlos', 'Ramirez',  'Carlos.Ramirez','$2a$10$42bQTub3bPCqRkYxU6Gww.puRUwudLaph.8hSaFSo1jaFlfLQfnf6', true),
(4,  'Sofia',  'Martinez', 'Sofia.Martinez','$2a$10$42bQTub3bPCqRkYxU6Gww.puRUwudLaph.8hSaFSo1jaFlfLQfnf6', false),
(5,  'Liam',   'Brown',    'Liam.Brown',    '$2a$10$42bQTub3bPCqRkYxU6Gww.puRUwudLaph.8hSaFSo1jaFlfLQfnf6', true),
(6,  'Olivia', 'Davis',    'Olivia.Davis',  '$2a$10$42bQTub3bPCqRkYxU6Gww.puRUwudLaph.8hSaFSo1jaFlfLQfnf6', true),
(7,  'Noah',   'Wilson',   'Noah.Wilson',   '$2a$10$42bQTub3bPCqRkYxU6Gww.puRUwudLaph.8hSaFSo1jaFlfLQfnf6', true),
(8,  'Ava',    'Garcia',   'Ava.Garcia',    '$2a$10$42bQTub3bPCqRkYxU6Gww.puRUwudLaph.8hSaFSo1jaFlfLQfnf6', true),
(9,  'Lucas',  'Lopez',    'Lucas.Lopez',   '$2a$10$42bQTub3bPCqRkYxU6Gww.puRUwudLaph.8hSaFSo1jaFlfLQfnf6', false),
(10, 'Mia',    'Anderson', 'Mia.Anderson',  '$2a$10$42bQTub3bPCqRkYxU6Gww.puRUwudLaph.8hSaFSo1jaFlfLQfnf6', true);


INSERT INTO training_type (id, trainig_type_name   ) VALUES
(1, 'Fitness'),
(2, 'Yoga'),
(3, 'Zumba'),
(4, 'Stretching'),
(5, 'Resistance');

INSERT INTO trainer (id, user_id, specialization_id) VALUES
(1, 1, 1),
(2, 2, 2),
(3, 3, 3),
(4, 4, 5);

INSERT INTO trainee (id, user_id, date_of_birth, address) VALUES
(1, 5,  '1995-03-14', '12 Main St, Medellín'),
(2, 6,  '1990-07-22', '45 Oak Ave, Envigado'),
(3, 7,  '2000-11-05', '78 Pine Rd, Sabaneta'),
(4, 8,  NULL,         NULL),
(5, 9,  '1988-01-30', '9 Elm St, Bello'),
(6, 10, '1998-09-18', '33 Cedar Ln, Itagüí');


INSERT INTO trainerxtrainee (trainer_id, trainee_id) VALUES
(1, 1),
(1, 2),
(1, 3),
(2, 2),
(2, 4),
(3, 3),
(3, 5),
(3, 6),
(4, 1),
(4, 6);


-- INSERT INTO training (id, training_name , training_date, training_duration , trainer_id, trainee_id, training_type_id) VALUES
-- (1,  'Morning Cardio',      '2025-01-10', 60, 1, 1, 1),
-- (2,  'Strength Basics',     '2025-01-12', 45, 1, 2, 1),
-- (3,  'Power Session',       '2025-01-15', 90, 1, 3, 1),
-- (4,  'Sunrise Yoga',        '2025-01-11', 60, 2, 2, 2),
-- (5,  'Relaxing Flow',       '2025-01-18', 45, 2, 4, 2),
-- (6,  'Zumba Party',         '2025-01-13', 60, 3, 3, 3),
-- (7,  'Dance Cardio',        '2025-01-20', 50, 3, 5, 3),
-- (8,  'Zumba Evening',       '2025-01-22', 60, 3, 6, 3),
-- (9,  'Heavy Lifting',       '2025-01-14', 75, 4, 1, 5),
-- (10, 'Resistance Circuit',  '2025-01-25', 60, 4, 6, 5);


SELECT setval(
    pg_get_serial_sequence('users', 'id'),
    (SELECT MAX(id) FROM users)
);

SELECT setval(
    pg_get_serial_sequence('training_type', 'id'),
    (SELECT MAX(id) FROM training_type)
);

SELECT setval(
    pg_get_serial_sequence('trainer', 'id'),
    (SELECT MAX(id) FROM trainer)
);

SELECT setval(
    pg_get_serial_sequence('trainee', 'id'),
    (SELECT MAX(id) FROM trainee)
);


-- SELECT setval(
--     pg_get_serial_sequence('training', 'id'),
--     (SELECT MAX(id) FROM training)
-- );

