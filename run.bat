@echo off
chcp 65001 >nul
cd /d "%~dp0"

if not exist bin mkdir bin

echo Compilando AuraMon...
dir /s /b src\com\auramon\*.java > sources.txt
javac -encoding UTF-8 -d bin @sources.txt
if errorlevel 1 (
    del sources.txt 2>nul
    echo.
    echo ERRO na compilacao. Verifique se o JDK esta instalado: javac -version
    pause
    exit /b 1
)
del sources.txt 2>nul

echo.
echo Iniciando jogo...
echo.
java -Dfile.encoding=UTF-8 -cp bin com.auramon.Main

pause
