$ErrorActionPreference = 'Stop'
Push-Location $PSScriptRoot
try {
    New-Item -ItemType Directory -Force build/classes | Out-Null
    $sources = Get-ChildItem src -Filter '*.java' -File
    javac -encoding UTF-8 -d build/classes $sources.FullName
    if ($LASTEXITCODE -ne 0) { throw 'Compilation failed' }
    jar cfe build/MyChemistry.jar MyChemistry -C build/classes . -C resources . -C . docs
    if ($LASTEXITCODE -ne 0) { throw 'Packaging failed' }
} finally { Pop-Location }
