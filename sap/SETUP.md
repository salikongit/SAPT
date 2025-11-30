# Student Analytics Platform – Backend Setup

## Prerequisites
- Java 21+
- Maven 3.9+
- Node.js 20+ (only if you later work on the frontend)
- MySQL 8.x (or compatible)
- AWS account with access to S3 and SES (for the Lambda workflow)

## 1. Database
1. Create an empty schema named `student_tracker`.
2. Run `src/main/resources/schema.sql` manually (preferred) or rely on Hibernate auto DDL.
3. Update `src/main/resources/application.yaml` (or environment variables) with your DB URL, username and password.
4. Start MySQL.

## 2. Application secrets
Either edit `application.yaml` or set environment variables:

| Property | Env Variable | Notes |
|----------|--------------|-------|
| `jwt.secret` | `JWT_SECRET` | Base64-encoded 256-bit key. Generate using `openssl rand -base64 32`. |
| `jwt.expiration` | `JWT_EXPIRATION` | Milliseconds, default 1 day |
| `aws.region` | `AWS_REGION` | Region for S3/SES |
| `aws.s3.bucket` | `AWS_S3_BUCKET` | Bucket for storing generated reports |
| `aws.lambda.function-name` | `AWS_LAMBDA_FUNCTION` | Name of deployed Lambda |
| `aws.ses.from-email` | `AWS_SES_FROM` | Verified SES sender |
| `cors.allowed-origins` | `FRONTEND_URL` | URL of UI |

## 3. Build & Run
```bash
mvn clean package
java -jar target/sap-0.0.1-SNAPSHOT.jar
```

The API runs on `http://localhost:8080`.

## 4. Seeded Data
`DataInitializer` ensures:
- Five core subjects
- DAC course with the same five subjects
- Hard-coded admin (`admin@sap.com` / `Admin@123`)
- Hard-coded teacher (`teacher@sap.com` / `Teacher@123`)

## 5. Registering students
- Call `GET /api/courses` to fetch the available course ID.
- Call `POST /api/auth/register` with `StudentRegistrationRequest`.
- Use the returned credentials to log in at `POST /api/auth/login`.

## 6. Lambda Function
The reference implementation lives in `aws/lambda/report_handler.py`.
1. Package dependencies (if any) into a Lambda layer or zip.
2. Create IAM role with permissions: `s3:PutObject`, `s3:GetObject`, `ses:SendEmail`.
3. Deploy the handler (`report_handler.lambda_handler`) and configure environment variables (`AWS_REGION`, `SES_FROM_EMAIL`).

## 7. Postman Collection
- WIP – will be added after frontend work is complete.

