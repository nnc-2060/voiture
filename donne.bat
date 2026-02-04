@echo off
echo Importation de base.sql dans MariaDB/WAMP...
echo.

REM Chemin MariaDB dans WAMP (modifiez si nécessaire)
set MYSQL="C:\xampp\mysql\bin\mysql.exe"

REM Utilisateur MariaDB (root par défaut dans WAMP)
mysql -u root < ".\sql.sql"

echo.
echo Base importee avec succes !
echo Acces via : http://localhost/phpmyadmin
pause