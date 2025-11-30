"""
AWS Lambda handler that generates a simple PDF-like report, uploads it to S3
and emails the presigned URL to the student via Amazon SES.

The handler expects an event payload shaped like:
{
  "studentId": 12,
  "studentEmail": "john@example.com",
  "performance": {
     "studentName": "...",
     "rollNo": "...",
     "overallScore": 78.3,
     "attendancePercentage": 92.1,
     "averageMarks": 74.0,
     "subjectPerformances": [
         {"subjectName": "OOPJ", "marks": 80, "attendancePercentage": 95},
         ...
     ]
  },
  "s3Bucket": "student-reports-bucket"
}
"""

"""
import json
import os
import tempfile
from datetime import datetime
from pathlib import Path

import boto3

s3 = boto3.client("s3")
ses = boto3.client("ses")

REGION = os.getenv("AWS_REGION", "us-east-1")
FROM_EMAIL = os.getenv("SES_FROM_EMAIL", "cbarhate40@gmail.com")


def build_report_text(event: dict) -> str:
    perf = event["performance"]
    lines = [
        f"Student Performance Report",
        f"Generated: {datetime.utcnow():%Y-%m-%d %H:%M:%S} UTC",
        "-" * 60,
        f"Student: {perf['studentName']} ({perf['rollNo']})",
        f"Overall Score: {perf.get('overallScore', 0):.2f}",
        f"Average Marks: {perf.get('averageMarks', 0):.2f}",
        f"Attendance: {perf.get('attendancePercentage', 0):.2f}%",
        "",
        "Subject-wise performance:",
    ]
    for subject in perf.get("subjectPerformances", []):
        lines.append(
            f" - {subject['subjectName']}: "
            f"Marks={subject.get('marks', 0)}, "
            f"Attendance={subject.get('attendancePercentage', 0):.2f}%"
        )
    return "\n".join(lines)


def upload_report(bucket: str, key: str, body: bytes) -> str:
    s3.put_object(Bucket=bucket, Key=key, Body=body, ContentType="text/plain")
    return s3.generate_presigned_url(
        ClientMethod="get_object",
        Params={"Bucket": bucket, "Key": key},
        ExpiresIn=60 * 60 * 24,  # 24 hours
    )


def send_email(to_email: str, report_url: str, student_name: str):
    subject = "Your Performance Report"
    body = (
        f"Hello {student_name},\n\n"
        f"Your latest performance report is ready. "
        f"Download it securely using the link below (valid for 24 hours):\n\n"
        f"{report_url}\n\n"
        f"Regards,\nStudent Analytics Platform"
    )
    ses.send_email(
        Source=FROM_EMAIL,
        Destination={"ToAddresses": [to_email]},
        Message={
            "Subject": {"Data": subject, "Charset": "UTF-8"},
            "Body": {"Text": {"Data": body, "Charset": "UTF-8"}},
        },
    )
def lambda_handler(event, context):
    try:
        if isinstance(event, str):
            event = json.loads(event)

        bucket = event.get("s3Bucket") or os.getenv("AWS_S3_BUCKET", "student-reports-bucket")
        student_email = event.get("studentEmail")
        performance = event.get("performance")

        if not student_email or not performance:
            raise ValueError("Missing required fields: 'studentEmail' or 'performance'")

        report_text = build_report_text(event)
        key = f"reports/student-{event.get('studentId', 'unknown')}-{int(datetime.utcnow().timestamp())}.txt"

        presigned_url = upload_report(bucket, key, report_text.encode("utf-8"))
        send_email(student_email, presigned_url, performance.get("studentName", "Student"))

        return {"status": "SUCCESS", "pdfUrl": presigned_url}

    except Exception as exc:
        return {"status": "ERROR", "message": str(exc)}
"""

# import json
#
# def lambda_handler(event, context):
#     # TODO implement
#     return {
#         'statusCode': 200,
#         'body': json.dumps('Hello from Lambda!')
#     }
import json
import os
import tempfile
from datetime import datetime
from pathlib import Path
from reportlab.lib.pagesizes import A4
from reportlab.platypus import SimpleDocTemplate, Table, TableStyle, Paragraph, Spacer
from reportlab.lib.styles import getSampleStyleSheet
from reportlab.lib import colors
import boto3

s3 = boto3.client("s3")
ses = boto3.client("ses")

REGION = os.getenv("AWS_REGION", "us-east-1")
FROM_EMAIL = os.getenv("SES_FROM_EMAIL", "cbarhate40@gmail.com")


def build_report_text(event: dict) -> str:
    perf = event["performance"]
    lines = [
        f"Student Performance Report",
        f"Generated: {datetime.utcnow():%Y-%m-%d %H:%M:%S} UTC",
        "-" * 60,
        f"Student: {perf['studentName']} ({perf['rollNo']})",
        f"Overall Score: {perf.get('overallScore', 0):.2f}",
        f"Average Marks: {perf.get('averageMarks', 0):.2f}",
        f"Attendance: {perf.get('attendancePercentage', 0):.2f}%",
        "",
        "Subject-wise performance:",
    ]
    for subject in perf.get("subjectPerformances", []):
        lines.append(
            f" - {subject['subjectName']}: "
            f"Marks={subject.get('marks', 0)}, "
            f"Attendance={subject.get('attendancePercentage', 0):.2f}%"
        )
    return "\n".join(lines)

def upload_report(bucket: str, key: str, body: bytes) -> str:
    s3.put_object(Bucket=bucket, Key=key, Body=body, ContentType="text/plain")
    return s3.generate_presigned_url(
        ClientMethod="get_object",
        Params={"Bucket": bucket, "Key": key},
        ExpiresIn=60 * 60 * 24,  # 24 hours
    )


def send_email(to_email: str, report_url: str, student_name: str):
    subject = "Your Performance Report"
    body = (
        f"Hello {student_name},\n\n"
        f"Your latest performance report is ready. "
        f"Download it securely using the link below (valid for 24 hours):\n\n"
        f"{report_url}\n\n"
        f"Regards,\nStudent Analytics Platform"
    )
    ses.send_email(
        Source=FROM_EMAIL,
        Destination={"ToAddresses": [to_email]},
        Message={
            "Subject": {"Data": subject, "Charset": "UTF-8"},
            "Body": {"Text": {"Data": body, "Charset": "UTF-8"}},
        },
    )
def lambda_handler(event, context):
    try:
        if isinstance(event, str):
            event = json.loads(event)

        bucket = event.get("s3Bucket") or os.getenv("AWS_S3_BUCKET", "student-reports-bucket")
        student_email = event.get("studentEmail")
        performance = event.get("performance")

        if not student_email or not performance:
            raise ValueError("Missing required fields: 'studentEmail' or 'performance'")

        report_text = build_report_text(event)
        key = f"reports/student-{event.get('studentId', 'unknown')}-{int(datetime.utcnow().timestamp())}.txt"

        presigned_url = upload_report(bucket, key, report_text.encode("utf-8"))
        send_email(student_email, presigned_url, performance.get("studentName", "Student"))

        return {"status": "SUCCESS", "pdfUrl": presigned_url}

    except Exception as exc:
        return {"status": "ERROR", "message": str(exc)}







