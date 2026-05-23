# Task Management REST API

Collaborative task tracker with real-time updates, inspired by Trello. Built with Spring Boot, WebSocket, and Testcontainers.

## Features

- **Project Boards** — Organize work into boards
- **Tasks** — Create, assign, and track tasks with priority and status
- **Comments** — Thread-based discussion on individual tasks
- **Real-time Updates** — WebSocket-based live notifications
- **Pagination** — Efficient querying with Spring Data
- **Testcontainers** — Integration tests with containerized MySQL

## Tech Stack

- Java 17 | Spring Boot 3.2 | WebSocket
- MySQL | Spring Data JPA
- Testcontainers | JUnit 5
- Docker Compose

## Getting Started

```bash
docker-compose up
```

API: `http://localhost:8082`
