CREATE USER IF NOT EXISTS 'tth'@'%' IDENTIFIED BY 'dbpwd';
GRANT ALL PRIVILEGES ON test_db.* TO 'tth'@'%';
FLUSH PRIVILEGES; --reload/restart user