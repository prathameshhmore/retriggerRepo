# Batch File Re-Trigger & Status Management System

A Spring Boot-based REST application that processes input text files, handles record retries, and generates separate output files based on processing status.

## Features
- REST API to trigger batch file processing.
- Reads records from pipe-separated TXT files.
- Handles SUCCESS and FAILED records.
- Configurable retry mechanism using `batch.max.retry`.
- Generates success, failure, and skipped output files.
- Generates a unique correlation ID for each execution.
- Tracks total records, processing counts, and execution time.
- Supports MySQL/JPA-based batch record persistence (if enabled).

## Input File Format

```text
recordId|status|retryCount
101|SUCCESS|0
102|FAILED|1
103|FAILED|3
```

## API Endpoint

**POST** `/batch/process`

Example request:

```json
{
  "inputPath": "D:/batch/input.txt",
  "successPath": "D:/batch/success.txt",
  "failurePath": "D:/batch/failure.txt",
  "skippedPath": "D:/batch/skipped.txt"
}
```

## Tech Stack
- Java
- Spring Boot
- Spring Data JPA / Hibernate
- MySQL
- REST API
- Maven

## How to Run

```bash
mvn clean install
mvn spring-boot:run
```

## Output

The application generates:
- `success.txt` – Successfully processed records.
- `failure.txt` – Records that failed processing.
- `skipped.txt` – Records skipped based on retry rules.

## Author
Prathamesh M
Java Backend Developer
