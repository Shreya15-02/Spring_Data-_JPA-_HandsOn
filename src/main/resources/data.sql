INSERT INTO Patient (name, gender, birth_date, email, blood_group)
VALUES
       ('Aarav Sharma', 'MALE', '1985-03-10', 'aarav@gmail.com', 'A_POSITIVE'),
        ('Diva Patel', 'FEMALE', '1992-11-25', 'diva@gmail.com', 'B_NEGATIVE'),
        ('Aary Sethi', 'FEMALE', '2001-01-09', 'Aary@gmail.com', 'B_NEGATIVE'),
        ('Neha Singh', 'FEMALE', '2000-07-08', 'neha@gmail.com', 'AB_POSITIVE');

INSERT INTO doctor (name,specialization, email)
VALUES
      ('Dr. Rakesh Maheta' ,'Cardiology','rakesh@gmail.com'),
      ('Dr. Sneha Gupta' ,'Dermatology','sneha@gmail.com'),
      ('Dr. Arjun Kapoor' ,'Orthopedics','arjun@gmail.com');

INSERT INTO appointment (appointment_time, reason, doctor_id,patient_id)
VALUES
      ('2025-11-01 14:00:00', 'All Well', 1, 2),
      ('2025-11-02 10:30:00', 'Routine Check', 2, 3),
      ('2025-11-03 09:00:00', 'Follow-up', 3, 1);