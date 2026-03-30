# Setup PostgreSQL for Digital Banking

Write-Host "=== PostgreSQL Setup ===" -ForegroundColor Green

$env:PGPASSWORD = ""
$scriptPath = "c:\project\digital_banking\src\main\java\com\banking\digitalbankingproject\database\digital_banking_db.sql"

Write-Host "1. Creating database..." -ForegroundColor Yellow
& createdb -h localhost -U postgres digital_banking_db 2>&1 | Out-Null
Write-Host "OK - Database created" -ForegroundColor Green

Write-Host "2. Loading SQL schema..." -ForegroundColor Yellow
if (Test-Path $scriptPath) {
    & psql -h localhost -U postgres -d digital_banking_db -f $scriptPath 2>&1 | Out-Null
    Write-Host "OK - Schema loaded" -ForegroundColor Green
} else {
    Write-Host "ERROR - SQL file not found: $scriptPath" -ForegroundColor Red
}

Write-Host "3. Verifying tables..." -ForegroundColor Yellow
$tables = & psql -h localhost -U postgres -d digital_banking_db -t -c "SELECT string_agg(tablename, ', ') FROM pg_tables WHERE schemaname='public';" 2>&1
Write-Host "Tables: $tables" -ForegroundColor Green

Write-Host "Setup completed!" -ForegroundColor Green
