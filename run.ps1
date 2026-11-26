$machinePath = [System.Environment]::GetEnvironmentVariable('Path', 'Machine')
$userPath = [System.Environment]::GetEnvironmentVariable('Path', 'User')
$env:Path = $machinePath + ';' + $userPath

Set-Location $PSScriptRoot

if (-not (Test-Path "build/classes")) {
    New-Item -ItemType Directory -Path "build/classes" | Out-Null
}

javac -d build/classes src/*.java

if ($LASTEXITCODE -ne 0) {
    Write-Host "Compilation failed."
    exit $LASTEXITCODE
}

Start-Process -FilePath "javaw.exe" -ArgumentList "-cp", "build/classes", "StreamFlix" -WorkingDirectory $PSScriptRoot
Write-Host "StreamFlix GUI started."