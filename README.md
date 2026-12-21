<p align="center">
  <img src="assets/banner.png" alt="Castiel Healthcare" width="100%">
</p>

<p align="center">
  <img src="assets/logo.png" alt="Castiel Healthcare logo" width="120">
</p>

<h1 align="center">Castiel Healthcare</h1>

<p align="center">
  Healthcare integration lab — HL7 v2 · FHIR · Mirth concepts
</p>

<p align="center">
  <img alt="Status" src="https://img.shields.io/badge/status-in%20development-teal">
  <img alt="Java" src="https://img.shields.io/badge/Java-Spring%20Boot-007396">
  <img alt="HL7" src="https://img.shields.io/badge/HL7-v2-0f766e">
  <img alt="FHIR" src="https://img.shields.io/badge/FHIR-REST%20JSON-e11d48">
</p>

## About

Castiel Healthcare is a study project about healthcare systems integration. The goal is to simulate how hospital systems exchange patient, order and result data safely: the right data, for the right patient, delivered once, with meaning preserved and receipt confirmed.

> This project uses fictional data only. It is not a production hospital system and must not be used with real patient data.

## What it will simulate

- **HIS** — patient admission, transfer and discharge with HL7 ADT messages
- **LIS** — laboratory orders and results with HL7 ORM and ORU messages
- **RIS/PACS concepts** — imaging workflow and reports, without a real PACS
- **Integration hub** — message audit, ACK responses, queues, retries and safe reprocessing
- **FHIR API** — Patient, ServiceRequest, Observation and DiagnosticReport as JSON resources
- **Dashboard** — patient timeline and integration message status

## Planned flow

```text
HIS simulator
  │ ADT^A01  patient admission
  ▼
Integration hub ── patient + message audit + ACK
  │
  │ ORM^O01  lab order
  ▼
LIS simulator
  │ ORU^R01  lab result
  ▼
Integration hub ── validation + result + ACK
  │
  ├── Simulated medical record timeline
  └── FHIR API: Patient / ServiceRequest / Observation
```

## Reliability goals

- Idempotency by HL7 message control ID
- Patient and order validation before saving results
- ACK for success and error cases
- Retry with limits and an error queue for investigation
- Safe reprocessing without duplicating data
- Full audit trail for every message

## Planned stack

- Java + Spring Boot
- PostgreSQL
- Redis or a PostgreSQL-backed job queue
- React + TypeScript dashboard
- Docker Compose
- JUnit tests for HL7 parsing, idempotency and the main flow


## Dashboard demo

**Live demo:** https://niicolaas.github.io/castiel-healthcare/frontend/

![Castiel Healthcare integration dashboard](assets/dashboard.png)

The hosted dashboard runs in offline demo mode with fictional data only, so it can be explored without a public backend. The Spring Boot backend is not publicly hosted and runs locally (see "How to run" below); when it is running locally, the dashboard can call its endpoints, and the backend `CorsConfig` allows the local development frontend, a locally served static page, this GitHub Pages demo, and pages opened from the local file system.

## Roadmap

- [ ] Project foundation and database model
- [ ] HL7 ADT^A01 admission flow
- [ ] ORM^O01 lab order flow
- [ ] ORU^R01 result flow
- [ ] ACK, audit, idempotency and reprocessing
- [ ] FHIR endpoints
- [ ] Dashboard with patient timeline and message status
- [ ] Error scenarios: duplicate message and wrong patient result
- [ ] Demo script and architecture documentation

## Author

Built by [Nicolas Gabriel](https://github.com/niicolaas) as a hands-on study project in healthcare interoperability.

## Implemented

- **Patient API** — create and retrieve patients. Creating a patient returns `201 Created`; a duplicate `externalId` returns `409 Conflict`.
- **ExamOrder (HL7 ORM)** — create an exam order for a patient. It returns `201 Created`, a duplicate `externalOrderId` returns `409 Conflict`, and an `ORM^O01` message is recorded in the integration log.
- **ExamResult (HL7 ORU)** — post a result for an exam order. An `ORU^R01` message is recorded and the order status becomes `RESULTED`.
- **IntegrationLog (ACK AA)** — ORM and ORU exchanges are stored in the integration log with acknowledgement `AA` (Application Accept), so each message can be audited and traced.
- **FHIR Patient** — patient data is exposed as a FHIR `Patient` resource in JSON.
- **RabbitMQ messaging** — after an exam result (ORU) is saved and logged with ACK `AA`, the API publishes an `exam.result.received` event to the `castiel.events` topic exchange. The durable `exam.results` queue is consumed by a `@RabbitListener`, so downstream processing does not block the HTTP request. Duplicate results are still rejected with `409 Conflict` by the unique `externalResultId` (idempotency).

## Integration flow

1. Create a patient with the Patient API.
2. Create an exam order for that patient; the order is logged as an HL7 `ORM^O01` message with ACK `AA`.
3. Post the exam result for the order; the result is logged as an HL7 `ORU^R01` message with ACK `AA` and the order becomes `RESULTED`.
4. The result event is published to RabbitMQ (`castiel.events` → `exam.results`) and consumed asynchronously.
5. Check `GET /integration-logs` to audit the ORM/ORU messages and their acknowledgements.
6. Retrieve the patient as a FHIR `Patient` resource.

## Endpoints

| Method | Endpoint | Description |
| --- | --- | --- |
| `POST` | `/patients` | Create a patient — `201 Created`; duplicate `externalId` returns `409 Conflict` |
| `GET` | `/patients/{id}` | Retrieve a patient by ID |
| `POST` | `/patients/{patientId}/orders` | Create an exam order (HL7 ORM) — `201 Created`; duplicate `externalOrderId` returns `409 Conflict` |
| `GET` | `/orders/{id}` | Retrieve an exam order by ID |
| `POST` | `/orders/{orderId}/results` | Post an exam result (HL7 ORU); the order becomes `RESULTED` |
| `GET` | `/integration-logs` | List integration log entries, including ORM/ORU messages and ACK `AA` |
| `GET` | `/fhir/Patient/{id}` | Retrieve a patient as a FHIR `Patient` resource |

## How to run

Start PostgreSQL and RabbitMQ with Docker Compose from the repository root (RabbitMQ management UI at http://localhost:15672):

```bash
docker compose up -d
```

Then run the backend (Windows):

```powershell
cd backend
.\mvnw.cmd spring-boot:run
```

The backend runs locally (Spring Boot default: `http://localhost:8080`), and the endpoints above are relative to that base URL.

## Disclaimer

This is a study project. It uses fictional data only, is not a production hospital system, and must not be used with real patient data or for clinical care.
