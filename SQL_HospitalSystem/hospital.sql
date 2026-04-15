CREATE DATABASE hospital_db;
USE hospital_db;

CREATE TABLE Patients (
    patient_id INT,
    name VARCHAR(50),
    age INT,
    gender VARCHAR(10)
);

CREATE TABLE Doctors (
    doctor_id INT,
    name VARCHAR(50),
    specialization VARCHAR(50)
);

CREATE TABLE Appointments (
    appointment_id INT,
    patient_id INT,
    doctor_id INT,
    date DATE
);

CREATE TABLE Treatments (
    treatment_id INT,
    patient_id INT,
    diagnosis VARCHAR(50),
    cost INT
);

INSERT INTO Patients VALUES (1, 'Ram', 30, 'Male');
INSERT INTO Patients VALUES (2, 'Priya', 25, 'Female');
INSERT INTO Patients VALUES (3, 'Arun', 40, 'Male');

INSERT INTO Doctors VALUES (1, 'Dr. Ravi', 'Cardiology');
INSERT INTO Doctors VALUES (2, 'Dr. Meena', 'Dermatology');

INSERT INTO Appointments VALUES (1, 1, 1, '2024-01-01');
INSERT INTO Appointments VALUES (2, 2, 1, '2024-01-02');
INSERT INTO Appointments VALUES (3, 3, 2, '2024-02-01');
INSERT INTO Appointments VALUES (4, 1, 1, '2024-02-05');

INSERT INTO Treatments VALUES (1, 1, 'Heart Issue', 5000);
INSERT INTO Treatments VALUES (2, 2, 'Skin Allergy', 2000);
INSERT INTO Treatments VALUES (3, 3, 'Skin Allergy', 1500);
INSERT INTO Treatments VALUES (4, 1, 'Heart Issue', 3000);

SELECT d.name, COUNT(a.appointment_id) AS total_visits
FROM Doctors d JOIN Appointments a ON d.doctor_id = a.doctor_id
GROUP BY d.name
ORDER BY total_visits DESC
LIMIT 1;

SELECT MONTH(date) AS month, SUM(t.cost) AS revenue
FROM Appointments a JOIN Treatments t ON a.patient_id = t.patient_id
GROUP BY MONTH(date);

SELECT diagnosis, COUNT(*) AS count
FROM Treatments
GROUP BY diagnosis
ORDER BY count DESC
LIMIT 1;

SELECT patient_id, COUNT(*) AS visits
FROM Appointments
GROUP BY patient_id;

SELECT d.name, COUNT(a.appointment_id) AS total_patients
FROM Doctors d JOIN Appointments a ON d.doctor_id = a.doctor_id
GROUP BY d.name;