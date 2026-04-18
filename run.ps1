$ErrorActionPreference = "Stop"

$projectRoot = Split-Path -Parent $MyInvocation.MyCommand.Path
$javaFxLib = "C:\javafx\javafx-sdk-25.0.1\lib"
$outputDir = Join-Path $projectRoot "out"

if (-not (Test-Path $javaFxLib)) {
    throw "JavaFX SDK not found at $javaFxLib"
}

if (-not (Test-Path (Join-Path $outputDir "Main.class"))) {
    & (Join-Path $projectRoot "build.ps1")
}

java --module-path $javaFxLib --add-modules javafx.controls -cp $outputDir Main
