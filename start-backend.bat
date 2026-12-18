@echo off
set DB_PORT=5433
set DB_USERNAME=neuronest_user
set DB_PASSWORD=
cd /d "%~dp0backend"
echo Starting NeuroNest Spring Boot Backend on http://localhost:8080 ...
call mvnw.cmd spring-boot:run
