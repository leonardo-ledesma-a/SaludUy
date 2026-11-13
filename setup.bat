@echo off
set DESTINO=%USERPROFILE%\.saludUy
set IMAGENES=%USERPROFILE%\saludUyImg

if not exist "%DESTINO%" mkdir "%DESTINO%"
copy /Y "%~dp0config-saludUy\*.properties" "%DESTINO%\"

if not exist "%IMAGENES%" mkdir "%IMAGENES%"
xcopy /Y /E /I "%~dp0src\img\*" "%IMAGENES%\"

echo.
echo Configuracion copiada a %DESTINO%
echo Imagenes copiadas a %IMAGENES%
pause