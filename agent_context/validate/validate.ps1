param(
  [string]$BaseUrl = "http://localhost:8080"
)

$ErrorActionPreference = "Stop"

Write-Host "1) Health..."
Invoke-RestMethod "$BaseUrl/actuator/health" | ConvertTo-Json -Depth 5 | Write-Host

Write-Host "2) Create order..."
$body = @{
  customerId = "C-100"
  items = @(@{ sku="SKU-1"; qty=2 })
} | ConvertTo-Json -Depth 5

$create = Invoke-RestMethod -Method Post -Uri "$BaseUrl/api/orders" -ContentType "application/json" -Body $body
Write-Host ($create | ConvertTo-Json -Depth 10)

$orderId = $create.id
Write-Host "Order ID: $orderId"

Write-Host "3) Get order..."
Invoke-RestMethod "$BaseUrl/api/orders/$orderId" | ConvertTo-Json -Depth 10 | Write-Host

Write-Host "4) Update order..."
$patch = @{ status="CONFIRMED" } | ConvertTo-Json
Invoke-RestMethod -Method Put -Uri "$BaseUrl/api/orders/$orderId" -ContentType "application/json" -Body $patch | ConvertTo-Json -Depth 10 | Write-Host

Write-Host "5) List orders..."
Invoke-RestMethod "$BaseUrl/api/orders" | ConvertTo-Json -Depth 10 | Write-Host

Write-Host "OK ✅"
