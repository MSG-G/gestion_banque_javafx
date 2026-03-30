-- PostgreSQL Database Schema
-- Digital Banking Application
-- Converted from MySQL

-- ============================================
-- Database creation (if needed, run manually)
-- ============================================
-- CREATE DATABASE digital_banking_db;

-- ============================================
-- Tables
-- ============================================

-- Table: clients
CREATE TABLE clients (
  id SERIAL PRIMARY KEY,
  nom VARCHAR(45) NOT NULL,
  prenom VARCHAR(65) NOT NULL,
  email VARCHAR(80) NOT NULL UNIQUE
);

-- Table: users
CREATE TABLE users (
  id SERIAL PRIMARY KEY,
  username VARCHAR(30) NOT NULL UNIQUE,
  password VARCHAR(250) NOT NULL
);

-- Table: comptes
CREATE TABLE comptes (
  id SERIAL PRIMARY KEY,
  numero VARCHAR(200) NOT NULL UNIQUE,
  balance NUMERIC(10,2) NOT NULL DEFAULT 5000,
  type VARCHAR(20) DEFAULT 'COURANT',
  statut VARCHAR(20) DEFAULT 'ACTIF',
  created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  client_id INTEGER NOT NULL REFERENCES clients(id) ON DELETE CASCADE
);

-- Table: operations
CREATE TABLE operations (
  id SERIAL PRIMARY KEY,
  date_op TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  montant NUMERIC(10,2) NOT NULL,
  type VARCHAR(20) NOT NULL CHECK(type IN ('DEPOT','RETRAIT','VERSEMENT')),
  compte_id INTEGER NOT NULL REFERENCES comptes(id) ON DELETE CASCADE
);

-- ============================================
-- Indexes
-- ============================================
CREATE INDEX idx_comptes_client_id ON comptes(client_id);
CREATE INDEX idx_operations_compte_id ON operations(compte_id);
CREATE INDEX idx_operations_date ON operations(date_op DESC);

-- ============================================
-- Sample Data (Optional)
-- ============================================
-- INSERT INTO clients (nom, prenom, email) VALUES ('Diallo', 'Abou', 'abou@example.com');
-- INSERT INTO users (username, password) VALUES ('admin', '$2a$10$...');

