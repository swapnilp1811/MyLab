INSERT INTO lab_patient (id, active, created_at, updated_at, patient_code, first_name, last_name, gender, date_of_birth, email, phone, alt_phone)
VALUES
  (1, true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'P2025-00001', 'Dnyaneshwar', 'Patil', 'MALE', '1985-01-11', 'dnyaneshwar@example.com', '+9198xxxxxx01', NULL),
  (2, true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'P2025-00002', 'Isha', 'Kulkarni', 'FEMALE', '2001-09-21', 'isha@example.com', '+9198xxxxxx02', NULL);

INSERT INTO lab_test (id, active, created_at, updated_at, code, name, description, list_price, tat_hours) VALUES
  (101, true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'CBC', 'Complete Blood Count', 'Pathology', 400.00, 6),
  (102, true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'FBS', 'Fasting Blood Sugar', 'Biochemistry', 200.00, 4);

INSERT INTO lab_test_parameter (id, active, created_at, updated_at, test_id, name, units, ref_range_min, ref_range_max) VALUES
  (1001, true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 101, 'Hemoglobin', 'G_DL', 13, 17),
  (1002, true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 101, 'WBC', 'CELLS_MM3', 4000, 11000),
  (1003, true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 102, 'Glucose', 'MG_DL', 70, 100);
