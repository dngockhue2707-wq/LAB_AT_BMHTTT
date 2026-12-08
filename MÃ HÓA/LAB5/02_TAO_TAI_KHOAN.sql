
USE master;
GO

IF NOT EXISTS (
    SELECT 1 FROM sys.sql_logins
    WHERE name = N'lab5_user'
)
BEGIN
    CREATE LOGIN lab5_user
    WITH PASSWORD = 'LabUser@2026';
END
GO

USE LAB5_HamBam;
GO

IF NOT EXISTS (
    SELECT 1 FROM sys.database_principals
    WHERE name = N'lab5_user'
)
BEGIN
    CREATE USER lab5_user FOR LOGIN lab5_user;
END
GO

GRANT SELECT, INSERT
ON OBJECT::dbo.HashHistory TO lab5_user;

GRANT SELECT, INSERT
ON OBJECT::dbo.PasswordUsers TO lab5_user;

GRANT SELECT, INSERT
ON OBJECT::dbo.CertificateHistory TO lab5_user;
GO
