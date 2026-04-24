@echo off
cd /d "%~dp0"

if exist out rmdir /s /q out
mkdir out

javac -d out src\com\tallerstate\Main.java src\com\tallerstate\http\OrderHandler.java src\com\tallerstate\http\FrontendHandler.java src\com\tallerstate\model\OrderContext.java src\com\tallerstate\service\OrderService.java src\com\tallerstate\state\OrderState.java src\com\tallerstate\state\NewOrderState.java src\com\tallerstate\state\PaidOrderState.java src\com\tallerstate\state\PreparingOrderState.java src\com\tallerstate\state\ShippingOrderState.java src\com\tallerstate\state\DeliveredOrderState.java src\com\tallerstate\state\CancelledOrderState.java src\com\tallerstate\util\JsonUtil.java

if errorlevel 1 (
    echo Error al compilar.
    exit /b 1
)

java -cp out com.tallerstate.Main
