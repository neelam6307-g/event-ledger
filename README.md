# Event Ledger

## Overview

This project implements an Event Ledger system using two Spring Boot microservices:

1. Event Gateway Service
2. Account Service

The Event Gateway receives transaction events, validates them, stores them, and forwards transactions to the Account Service.

The Account Service maintains account balances and provides account-related APIs.

## Technologies Used

* Java 17
* Spring Boot 3.5.x
* Spring Data JPA
* H2 Database
* OpenFeign
* Resilience4j Circuit Breaker
* Maven

## Architecture

Client → Event Gateway → Account Service

Both services run independently and use separate H2 databases.

## Features Implemented

* Idempotency using eventId
* Out-of-order event handling
* Balance calculation (Credit - Debit)
* Input validation
* Separate databases for each service
* REST communication using OpenFeign
* Circuit Breaker using Resilience4j
* Trace ID propagation using X-Trace-Id header
* Health check endpoints
* Account details API
* Structured logging

## APIs

### Event Gateway Service

* POST /events
* GET /events/{id}
* GET /events?account={accountId}
* GET /health

### Account Service

* POST /accounts/{accountId}/transactions
* GET /accounts/{accountId}/balance
* GET /accounts/{accountId}
* GET /health

## Running the Application

### Start Account Service

Run the Account Service application.

The service starts on:

http://localhost:8081

### Start Event Gateway

Run the Event Gateway application.

The service starts on:

http://localhost:8080

## Health Checks

Gateway:

GET http://localhost:8080/health

Account Service:

GET http://localhost:8081/health

## Testing

The following scenarios were tested:

* Event creation
* Duplicate event handling (Idempotency)
* Out-of-order event processing
* Balance calculation
* Request validation
* Trace ID propagation
* Circuit Breaker behavior
* Graceful degradation when Account Service is unavailable

## Resiliency

A Circuit Breaker is implemented in the Event Gateway using Resilience4j.

When the Account Service is unavailable:

* POST /events returns 503 Service Unavailable
* Existing event queries continue to work from the Gateway database

## Distributed Tracing

The Gateway generates and propagates an X-Trace-Id header.

The same trace ID is logged in both services, making requests traceable across the system.

## Database

Each microservice uses its own H2 in-memory database.

No database or in-memory state is shared between services.
