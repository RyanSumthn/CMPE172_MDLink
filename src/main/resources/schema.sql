DROP TABLE IF EXISTS appointments;
DROP TABLE IF EXISTS availability_slots;
DROP TABLE IF EXISTS services;
DROP TABLE IF EXISTS providers;
DROP TABLE IF EXISTS users;

CREATE TABLE users (
  user_id        INTEGER PRIMARY KEY AUTOINCREMENT,
  email          TEXT NOT NULL UNIQUE,
  password_hash  TEXT NOT NULL,
  first_name     TEXT NOT NULL,
  m_init         TEXT,
  last_name      TEXT NOT NULL,
  sex            TEXT,
  birthdate      TEXT
);

CREATE TABLE providers (
  provider_id    INTEGER PRIMARY KEY AUTOINCREMENT,
  email          TEXT NOT NULL UNIQUE,
  password_hash  TEXT NOT NULL,
  first_name     TEXT NOT NULL,
  m_init         TEXT,
  last_name      TEXT NOT NULL,
  specialty      TEXT
);

CREATE TABLE services (
  service_id     INTEGER PRIMARY KEY AUTOINCREMENT,
  name           TEXT NOT NULL,
  price          REAL NOT NULL,
  min_duration   INTEGER NOT NULL
);

CREATE TABLE availability_slots (
  slot_id        INTEGER PRIMARY KEY AUTOINCREMENT,
  start_time     TEXT NOT NULL, --ISO-8601 string
  end_time       TEXT NOT NULL,
  status         TEXT NOT NULL,
  provider_id    INTEGER NOT NULL,
  FOREIGN KEY (provider_id) REFERENCES providers(provider_id)
);

CREATE TABLE appointments (
  appointment_id INTEGER PRIMARY KEY AUTOINCREMENT,
  creation_time  TEXT NOT NULL,
  status         TEXT NOT NULL,
  pt_user_id     INTEGER NOT NULL,
  slot_id        INTEGER NOT NULL,
  service_id     INTEGER NOT NULL,
  FOREIGN KEY (pt_user_id) REFERENCES users(user_id),
  FOREIGN KEY (slot_id) REFERENCES availability_slots(slot_id),
  FOREIGN KEY (service_id) REFERENCES services(service_id)
);

CREATE INDEX idx_slots_provider_time ON availability_slots(provider_id, start_time);
CREATE INDEX idx_appt_user ON appointments(pt_user_id);