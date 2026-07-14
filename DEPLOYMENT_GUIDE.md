# UniERP Azure Deployment Guide

## 1. Azure App Service environment variables
Set these in **App Service > Settings > Environment variables**:

- `DB_URL` — Azure SQL JDBC URL, for example `jdbc:sqlserver://SERVER.database.windows.net:1433;database=DATABASE;encrypt=true;trustServerCertificate=false;hostNameInCertificate=*.database.windows.net;loginTimeout=30;`
- `DB_USERNAME` — Azure SQL username
- `DB_PASSWORD` — Azure SQL password
- `CORS_ALLOWED_ORIGINS` — `https://brave-stone-0d138c700.7.azurestaticapps.net`
- `APP_ADMIN_NAME` — initial administrator name
- `APP_ADMIN_EMAIL` — initial administrator email
- `APP_ADMIN_PASSWORD` — strong initial administrator password
- `SESSION_COOKIE_SECURE` — `true`

Restart the App Service after saving the values.

## 2. Database
The backend uses Hibernate `ddl-auto=update`, so the required Azure SQL tables are created automatically. `database/schema.sql` is provided for manual creation and uses Microsoft SQL Server syntax.

## 3. GitHub deployment
Push the corrected project to the `main` branch. The included workflows deploy:

- `frontend/` to Azure Static Web Apps
- the Spring Boot JAR to Azure App Service

## 4. Verification
Open these endpoints after deployment:

- Backend/database health: `/api/health`
- Students: `/api/students`
- Courses: `/api/courses`
- Exams: `/api/exams`
- Attendance: `/api/attendance`

Register through `register.html`, sign in through `login.html`, then open `dashboard.html`.

## Security note
Rotate any database password previously shown in screenshots. Never commit Azure credentials, database passwords, `.env` files, publish profiles, or generated `.azure` authentication files.
