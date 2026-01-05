CREATE TABLE jakartaee.employee (
    storeId INTEGER NOT NULL,
    employeeId INTEGER NOT NULL,
    name VARCHAR(50) NOT NULL,
    PRIMARY KEY(storeId, employeeId)
);

CREATE TABLE jakartaee.register (
    id INTEGER NOT NULL,
    registTimestamp TIMESTAMP,
    storeId INTEGER NOT NULL,
    employeeId INTEGER NOT NULL,
    PRIMARY KEY(id)
);

CREATE SEQUENCE jakartaee.idseq
    START WITH 100
    INCREMENT BY 50
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;

CREATE TABLE jakartaee.streamfile (
    id INTEGER NOT NULL,
    filename VARCHAR(100),
    version DECIMAL(3, 1), 
    streamfile BYTEA NOT NULL,
    PRIMARY KEY(id),
    UNIQUE (filename, version)
);

BEGIN;
TRUNCATE TABLE jakartaee.employee;
INSERT INTO jakartaee.employee(storeId, employeeId, name) VALUES(1, 1, 'Steve');
INSERT INTO jakartaee.employee(storeId, employeeId, name) VALUES(1, 2, 'Mark');
INSERT INTO jakartaee.employee(storeId, employeeId, name) VALUES(2, 1, 'Watoson');
END;

BEGIN;
TRUNCATE TABLE jakartaee.register;
INSERT INTO jakartaee.register(id, registTimestamp, storeId, employeeId) VALUES(1, '2025-12-01 12:00:00', 1, 1);
INSERT INTO jakartaee.register(id, registTimestamp, storeId, employeeId) VALUES(2, '2025-12-02 12:00:00', 1, 1);
INSERT INTO jakartaee.register(id, registTimestamp, storeId, employeeId) VALUES(3, '2025-12-03 12:00:00', 1, 1);
INSERT INTO jakartaee.register(id, registTimestamp, storeId, employeeId) VALUES(4, '2025-12-04 12:00:00', 1, 1);
INSERT INTO jakartaee.register(id, registTimestamp, storeId, employeeId) VALUES(5, '2025-12-05 12:00:00', 1, 2);
INSERT INTO jakartaee.register(id, registTimestamp, storeId, employeeId) VALUES(6, '2025-12-06 12:00:00', 1, 2);
INSERT INTO jakartaee.register(id, registTimestamp, storeId, employeeId) VALUES(7, '2025-12-07 12:00:00', 1, 2);
INSERT INTO jakartaee.register(id, registTimestamp, storeId, employeeId) VALUES(8, '2025-12-08 12:00:00', 2, 1);
INSERT INTO jakartaee.register(id, registTimestamp, storeId, employeeId) VALUES(9, '2025-12-09 12:00:00', 2, 1);
INSERT INTO jakartaee.register(id, registTimestamp, storeId, employeeId) VALUES(10, '2025-12-10 12:00:00', 2, 1);
END;
