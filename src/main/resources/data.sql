--data for M3 demo

INSERT INTO users (email, password_hash, first_name, m_init, last_name, sex, birthdate)
VALUES ('patient1@example.com', 'demo', 'Pat', NULL, 'One', 'F', '2000-01-01');

INSERT INTO providers (email, password_hash, first_name, m_init, last_name, specialty)
VALUES ('doc1@example.com', 'demo', 'Sam', NULL, 'Provider', 'General Practice');

INSERT INTO services (name, price, min_duration)
VALUES
  ('General Consultation', 120.00, 30),
  ('Follow-up Visit', 80.00, 20);

--demo purposes, create a few slots for provider_id=1
INSERT INTO availability_slots (start_time, end_time, status, provider_id)
VALUES
  ('2026-03-12T09:00:00', '2026-03-12T09:30:00', 'AVAILABLE', 1),
  ('2026-03-12T10:00:00', '2026-03-12T10:30:00', 'AVAILABLE', 1),
  ('2026-03-12T11:00:00', '2026-03-12T11:30:00', 'AVAILABLE', 1);