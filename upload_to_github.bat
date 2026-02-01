@echo off
echo Uploading to GitHub...
git push -u origin master
if %errorlevel% neq 0 (
    echo.
    echo Upload failed. You may need to sign in.
    echo Try running this script again or check your internet connection.
) else (
    echo.
    echo Upload successful!
)
pause
