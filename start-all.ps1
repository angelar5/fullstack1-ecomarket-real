Write-Host "=====================================================" -ForegroundColor Cyan
Write-Host "  Iniciando Microservicios de EcoMarket (Local)      " -ForegroundColor Green
Write-Host "=====================================================" -ForegroundColor Cyan
Write-Host ""
Write-Host "Asegurate de tener XAMPP/MySQL corriendo en el puerto 3306 antes de continuar." -ForegroundColor Yellow
Write-Host "Presiona cualquier tecla para comenzar a levantar los servicios..."
$null = $Host.UI.RawUI.ReadKey('NoEcho,IncludeKeyDown')

# Lista de servicios. El gateway va primero, luego una pequeña pausa, y luego el resto.
$services = @(
    "gateway-service",
    "user-service",
    "auth-service",
    "inventory-service",
    "coupon-service",
    "order-service",
    "store-service",
    "shipping-service",
    "supplier-service",
    "billing-service",
    "review-service"
)

foreach ($service in $services) {
    Write-Host "-> Levantando $service..." -ForegroundColor Magenta
    
    # Abre una nueva ventana de PowerShell, le pone de titulo el nombre del servicio y ejecuta bootRun
    Start-Process powershell -ArgumentList "-NoExit", "-Command", "`$Host.UI.RawUI.WindowTitle = '$service'; .\gradlew :${service}:bootRun"
    
    # Pausa de 3 segundos entre cada servicio para no colapsar el procesador
    Start-Sleep -Seconds 3 
}

Write-Host ""
Write-Host "¡Completado!" -ForegroundColor Green
Write-Host "Se han abierto ventanas separadas para cada microservicio."
Write-Host "Para detenerlos, simplemente cierra sus respectivas ventanas." -ForegroundColor Yellow
Write-Host ""
