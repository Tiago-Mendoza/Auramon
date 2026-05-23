# AuraMon — compilar e rodar no terminal
$ErrorActionPreference = "Stop"
Set-Location $PSScriptRoot

if (-not (Test-Path bin)) { New-Item -ItemType Directory -Path bin | Out-Null }

Write-Host "Compilando AuraMon..." -ForegroundColor Cyan
$files = Get-ChildItem -Recurse -Path "src\com\auramon" -Filter "*.java"
& javac -encoding UTF-8 -d bin $files.FullName
if ($LASTEXITCODE -ne 0) {
    Write-Host "ERRO na compilacao. Teste: javac -version" -ForegroundColor Red
    exit 1
}

Write-Host ""
Write-Host "Iniciando jogo..." -ForegroundColor Green
Write-Host ""
java -Dfile.encoding=UTF-8 -cp bin com.auramon.Main
