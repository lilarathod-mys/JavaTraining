# Compiles (if needed) and runs every demo. Sample input is supplied to the
# programs that use Scanner. NoMainStaticBlockDemo is skipped because it is
# intentionally an example that fails at run time.
$ErrorActionPreference = "Stop"

$root = $PSScriptRoot
$src = Join-Path $root "src"
$build = Join-Path $root "build"

if (-not (Test-Path (Join-Path $build "com\bri8\topic1\intro\Welcome.class"))) {
    & (Join-Path $root "compile-all.ps1")
}

$sampleInput = @{
    "DisplayTime"                    = "500`n"
    "TestBooleanOperators"           = "12`n"
    "ArrayInputDemo"                 = "1.5 2.5 3.5 4.5 5.5`n"
    "MatrixInputDemo"                = "1 2 3 4 5 6 7 8 9 10 11 12`n"
    "PassTwoDimensionalArrayDemo"    = "1 2 3 4 5 6 7 8 9 10 11 12`n"
}

$files = Get-ChildItem -Path $src -Recurse -Filter *.java |
    Sort-Object FullName

$count = 0
foreach ($file in $files) {
    $simpleName = $file.BaseName
    if ($simpleName -eq "NoMainStaticBlockDemo") {
        continue
    }

    # Example: ...\src\com\bri8\topic1\intro\Welcome.java
    #          -> com.bri8.topic1.intro.Welcome
    $relativeDir = $file.Directory.FullName.Substring($src.Length + 1) -replace '\\', '.'
    $className = "$relativeDir.$simpleName"

    Write-Host ""
    Write-Host "===== $className =====" -ForegroundColor Cyan

    if ($sampleInput.ContainsKey($simpleName)) {
        $sampleInput[$simpleName] | & java -cp $build $className
    } else {
        & java -cp $build $className
    }
    $count++
}

Write-Host ""
Write-Host "Finished running $count programs." -ForegroundColor Green
