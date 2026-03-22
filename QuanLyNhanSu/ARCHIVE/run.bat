@echo off
chcp 65001 >nul
echo ================================================
echo   QUAN LY NHAN SU - QUAN LY CUA HANG v1.0
echo ================================================
echo.

REM Kiem tra Java da cai dat chua
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo [LOI] Chua cai dat Java!
    echo Vui long tai Java tu: https://www.java.com/download
    pause
    exit /b
)

REM Kiem tra file JAR ton tai
if not exist "QuanLyNhanSu-1.0.jar" (
    echo [LOI] Khong tim thay file QuanLyNhanSu-1.0.jar!
    echo Vui long build project truoc: Clean and Build trong NetBeans
    pause
    exit /b
)

REM Chay ung dung
echo Dang khoi dong ung dung...
echo.
java -jar QuanLyNhanSu-1.0.jar

REM Neu gap loi, giu cua so mo de xem thong bao
if %errorlevel% neq 0 (
    echo.
    echo [LOI] Khong the khoi dong ung dung!
    echo Kiem tra:
    echo   - Database SQL Server da chay chua?
    echo   - Database QLNS_CuaHang va QLNS da tao chua?
    echo   - Thu muc lib/ co day du thu vien chua?
    pause
)
