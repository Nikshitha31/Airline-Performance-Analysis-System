-- Run this whole file once in MySQL. Running it again resets the data.
CREATE DATABASE IF NOT EXISTS airline_db;
USE airline_db;

DROP TABLE IF EXISTS flights;

CREATE TABLE flights (
    flight_no     VARCHAR(10) PRIMARY KEY,
    airline       VARCHAR(50) NOT NULL,
    source        VARCHAR(30) NOT NULL,
    destination   VARCHAR(30) NOT NULL,
    price         DOUBLE NOT NULL,
    delay_minutes INT NOT NULL
);

-- Sample data (made-up airlines and numbers)
INSERT INTO flights VALUES
('SJ101', 'SkyJet',    'Delhi',     'Mumbai',    5200, 5),
('SJ102', 'SkyJet',    'Mumbai',    'Bangalore', 4100, 25),
('SJ103', 'SkyJet',    'Delhi',     'Chennai',   6000, 0),
('SJ104', 'SkyJet',    'Bangalore', 'Delhi',     5700, 10),
('BW201', 'BlueWings', 'Delhi',     'Mumbai',    4500, 40),
('BW202', 'BlueWings', 'Mumbai',    'Bangalore', 3600, 20),
('BW203', 'BlueWings', 'Delhi',     'Chennai',   5100, 10),
('BW204', 'BlueWings', 'Bangalore', 'Delhi',     4800, 35),
('AI301', 'AeroIndus', 'Delhi',     'Mumbai',    6100, 0),
('AI302', 'AeroIndus', 'Mumbai',    'Bangalore', 4900, 5),
('AI303', 'AeroIndus', 'Delhi',     'Chennai',   6800, 12),
('AI304', 'AeroIndus', 'Bangalore', 'Delhi',     6400, 8),
('CA401', 'CloudAir',  'Delhi',     'Mumbai',    4800, 18),
('CA402', 'CloudAir',  'Mumbai',    'Bangalore', 3900, 0),
('CA403', 'CloudAir',  'Delhi',     'Chennai',   5500, 30),
('CA404', 'CloudAir',  'Bangalore', 'Delhi',     5000, 7);
