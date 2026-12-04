# Compiles every Java program under src with JDK 21 compatibility.
# JavaFX is not used anywhere in this project.
$ErrorActionPreference = "Stop"

$root = $PSScriptRoot
$src = Join-Path $root "src"
$build = Join-Path $root "build"

if (Test-Path $build) {
    Remove-Item -Recurse -Force $build
}
New-Item -ItemType Directory -Force -Path $build | Out-Null

$files = @(Get-ChildItem -Path $src -Recurse -Filter *.java |
    Select-Object -ExpandProperty FullName)

if ($files.Count -eq 0) {
    throw "No .java files found under $src"
}

Write-Host "Compiling $($files.Count) Java files with --release 21..."
& javac --release 21 -d $build $files
if ($LASTEXITCODE -ne 0) {
    throw "Compilation failed (exit code $LASTEXITCODE)."
}

Write-Host "Compilation successful. Classes are in: $build"
