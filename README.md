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
