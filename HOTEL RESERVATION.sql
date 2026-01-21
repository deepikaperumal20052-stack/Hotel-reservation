CREATE DATABASE HOTEL;



USE HOTEL;


CREATE TABLE rooms (
    room_number INT PRIMARY KEY,
    room_type VARCHAR(50),
    price_per_night FLOAT,
    status VARCHAR(20)
);
INSERT INTO rooms VALUES(1,"premium",789.90,"booked");
INSERT INTO rooms VALUES(2,"basic",800,"booked");
INSERT INTO rooms VALUES(3,"basic",800,"available");

SELECT * FROM rooms;

    



