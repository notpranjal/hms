Param(
  [Parameter(Mandatory=$true)] [string]$ConnectionString
)

# Example ConnectionString:
#   "mongodb+srv://user:pass@cluster0.abcde.mongodb.net/hospital_management?retryWrites=true&w=majority"

Write-Host "Seeding MongoDB Atlas..." -ForegroundColor Cyan

$scriptPath = Join-Path $PSScriptRoot "seed_atlas.js"

if (!(Test-Path $scriptPath)) {
  Write-Error "seed_atlas.js not found at $scriptPath"
  exit 1
}

& mongosh $ConnectionString --file $scriptPath

if ($LASTEXITCODE -ne 0) {
  Write-Error "Seeding failed with exit code $LASTEXITCODE"
  exit $LASTEXITCODE
}

Write-Host "Seeding complete." -ForegroundColor Green




