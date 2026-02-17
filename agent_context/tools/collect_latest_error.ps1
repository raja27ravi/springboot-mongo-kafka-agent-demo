\
param(
  [string]$LogIn = "..\logs\app.log",
  [string]$Out = "agent_context\logs\latest_error.log"
)

$ErrorActionPreference = "Stop"

$dir = Split-Path $Out
if (-not (Test-Path $dir)) { New-Item -ItemType Directory -Force -Path $dir | Out-Null }

Get-Content $LogIn -Tail 250 | Set-Content $Out
Write-Host "Wrote $Out from $LogIn"
