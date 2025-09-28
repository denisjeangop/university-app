@echo off
echo Starting Zipkin Server...
docker-compose -f docker-compose-zipkin.yml up -d

echo.
echo Zipkin Dashboard will be available at: http://localhost:9411
echo.
echo Waiting for Zipkin to start...
timeout /t 10 /nobreak

echo.
echo ========================================
echo  ZIPKIN TRACING SERVER STARTED!
echo ========================================
echo  Dashboard: http://localhost:9411
echo  API Endpoint: http://localhost:9411/api/v2/spans  
echo ========================================
echo.
pause