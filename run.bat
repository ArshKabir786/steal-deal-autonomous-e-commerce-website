@echo off
echo ===========================================
echo   Building Steal Deal E-Commerce App...
echo ===========================================

if not exist "out" mkdir out

echo Compiling Java sources...
javac -d out src\models\Product.java src\models\CartItem.java src\data\ProductRepository.java src\services\CartService.java src\views\HtmlTemplate.java src\StealDealServer.java

if %ERRORLEVEL% neq 0 (
    echo.
    echo [ERROR] Compilation failed! Please check the errors above.
    pause
    exit /b 1
)

echo.
echo Compilation successful!
echo Starting server...
echo.

REM Open the browser after a short delay to let the server start
start "" cmd /c "timeout /t 2 /nobreak >nul & start http://localhost:8080"

java -cp out StealDealServer
