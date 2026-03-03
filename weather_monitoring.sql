-- ================================
-- Weather Monitoring System
-- Database & Tables
-- ================================

-- Create database
CREATE DATABASE IF NOT EXISTS weather_monitoring;
USE weather_monitoring;

-- ================================
-- Table: users
-- ================================
CREATE TABLE users (
    id_user INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    full_name VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- ================================
-- Table: weather
-- ================================
CREATE TABLE weather (
    id_weather INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50),
    description VARCHAR(50)
);

-- ================================
-- Table: sensor_data
-- ================================
CREATE TABLE sensor_data (
    id_data INT AUTO_INCREMENT PRIMARY KEY,
    temp_value FLOAT,
    humidity_value FLOAT,
    pressure_value FLOAT,
    wind_value FLOAT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    id_user INT,
    id_weather INT,

    CONSTRAINT fk_sensor_weather
        FOREIGN KEY (id_weather)
        REFERENCES weather(id_weather)
);

-- ================================
-- Dữ liệu mẫu: users
-- ================================
INSERT INTO users (username, password, full_name) VALUES
('admin', 'admin123', 'Administrator'),
('user1', 'user123', 'User One'),
('test', 'test123', 'Test User');

-- ================================
-- Dữ liệu mẫu: weather
-- ================================
INSERT INTO weather (name, description) VALUES
('Sunny', 'Clear skies'),
('Cloudy', 'Overcast'),
('Rainy', 'Precipitation'),
('Stormy', 'Thunderstorms'),
('Windy', 'Strong winds'),
('Foggy', 'Low visibility'),
('Snowy', 'Snow falling');

-- ================================
-- Dữ liệu mẫu: sensor_data (10 bản ghi)
-- ================================
INSERT INTO sensor_data (temp_value, humidity_value, pressure_value, wind_value, id_user, id_weather) VALUES
(28.5, 65, 1013.2, 12.3, 1, 1),
(22.0, 80, 1008.5, 5.0, 1, 3),
(18.2, 75, 1015.0, 18.5, 2, 5),
(32.1, 45, 1005.8, 8.2, 2, 1),
(15.0, 92, 1018.0, 3.0, 1, 6),
(26.8, 58, 1010.3, 15.0, 3, 2),
(10.5, 70, 1020.5, 22.0, 3, 7),
(30.0, 55, 1007.0, 10.0, 2, 4),
(24.3, 68, 1012.1, 7.5, 1, 1),
(19.5, 78, 1016.4, 14.0, 2, 3);
