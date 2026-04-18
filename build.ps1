$ErrorActionPreference = "Stop"

$projectRoot = Split-Path -Parent $MyInvocation.MyCommand.Path
$javaFxLib = "C:\javafx\javafx-sdk-25.0.1\lib"
$outputDir = Join-Path $projectRoot "out"

if (-not (Test-Path $javaFxLib)) {
    throw "JavaFX SDK not found at $javaFxLib"
}

if (-not (Test-Path $outputDir)) {
    New-Item -ItemType Directory -Path $outputDir | Out-Null
}

$sources = Get-ChildItem -Path (Join-Path $projectRoot "src") -Filter *.java -Recurse | ForEach-Object { $_.FullName }

javac --module-path $javaFxLib --add-modules javafx.controls -d $outputDir $sources

Write-Host "Build completed successfully."
