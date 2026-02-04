@echo off
echo Suppression de la base de donnees...
echo.

set MYSQL="C:\xampp\mysql\bin\mysql.exe"

REM Supprime la base 'ticketing_tour_operator'
mysql -u root -e "DELETE FROM Chemin_Vehicule; DELETE FROM Vehicule_pris;" 

echo.
echo Base supprimee !
pause