@echo off
set DESTINO=%USERPROFILE%\.saludUy

if not exist "%DESTINO%" mkdir "%DESTINO%"
copy /Y "%~dp0config-saludUy\*.properties" "%DESTINO%\"

echo.
echo Configuracion copiada a %DESTINO%
pause