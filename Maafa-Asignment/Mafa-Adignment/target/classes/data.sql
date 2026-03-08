-- INSERT USERS
INSERT INTO users (name, phone, email, role) VALUES
('Ali Hassan','0779524117','ali12@gmail.com','Reporter'),
('Sara Mohamed','077854123','sara04@gmail.com','Coordinator'),
('Ishaq Simai','0777915461','sir.isaacpandu@gmail.com','Reporter'),
('Mohammed Aziz','0773837004','eddysimai@gmail.com','Coordinator');

-- INSERT INCIDENTS
INSERT INTO incident (title,type,location,datetime,status,user_id) VALUES
('Flood in Kijitonyama','Flood','Dar es Salaam',CURRENT_TIMESTAMP,'Active',1),
('Road Accident','Accident','Morogoro Road',CURRENT_TIMESTAMP,'Resolved',2),
('Flood in Kwerekwe','Flood','Mjini magharibi',CURRENT_TIMESTAMP,'Active',3),
('Road Accident','Accident','Mwera',CURRENT_TIMESTAMP,'Resolved',4);

-- INSERT RESPONSE TEAM
INSERT INTO response_team (team_name,contact,type) VALUES
('Fire Rescue Unit','114','Firefighters'),
('Medical Emergency Team','190','Medical');

-- INSERT RESOURCE
INSERT INTO resource (name,type,quantity,status) VALUES
('Water Pump','Equipment',5,'Available'),
('First Aid Kit','Medical',20,'Available');

-- INSERT SHELTER
INSERT INTO shelter (name,location,capacity) VALUES
('Nyerere Sec School','Kijichi',200),
('Lumumba Hospital','Mjini',150),
('Mkwerekwe School','Kwerekwe',200),
('Mwera Hospital','Mwera',150);

-- INSERT VICTIMS
INSERT INTO victim (name,gender,age,condition,incident_id,shelter_id) VALUES
('John Musa','Male',34,'Injured',1,1),
('Asha Juma','Female',28,'Stable',2,2),
('Ali Musa','Male',34,'Injured',3,3),
('Asha Khamis','Female',28,'Stable',4,4);

-- INSERT REPORT
INSERT INTO report (user_id,title,description) VALUES
(1,'Flood Situation Report','Flood level rising'),
(2,'Accident Report','Two vehicles involved'),
(3,'Kwerekwe Flood Report','Water rising rapidly'),
(4,'Mwera Accident','Emergency handled');

-- INSERT TEAM ASSIGNMENTS
INSERT INTO team_assignment (incident_id, team_id, assigned_time) VALUES
(1, 1, CURRENT_TIMESTAMP),
(2, 2, CURRENT_TIMESTAMP),
(3, 1, CURRENT_TIMESTAMP),
(4, 2, CURRENT_TIMESTAMP);

-- INSERT RESOURCE ALLOCATIONS
INSERT INTO resource_allocation (resource_id, incident_id, quantity_allocated) VALUES
(1, 1, 2),
(2, 2, 5),
(1, 3, 1),
(2, 4, 3);

-- INSERT AID DISTRIBUTION
INSERT INTO aid_distribution (victim_id, resource_id, shelter_id, quantity, date_given) VALUES
(1, 2, 1, 1, CURRENT_TIMESTAMP),
(2, 2, 2, 2, CURRENT_TIMESTAMP),
(3, 2, 3, 1, CURRENT_TIMESTAMP),
(4, 2, 4, 2, CURRENT_TIMESTAMP);
